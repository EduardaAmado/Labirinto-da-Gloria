package pt.labirinto.engine;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.Graph;

/**
 * Motor principal do jogo.
 * Gerencia o estado do jogo, a lógica principal e a interação
 * entre os diferentes componentes do sistema.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class GameEngine {
    
    private Labyrinth labyrinth;
    private ArrayListCustom<Player> players;
    private ArrayListCustom<Player> turnOrder;
    private int currentTurnIndex;
    private GameState gameState;
    private GameRules gameRules;
    private TurnProcessor turnProcessor;
    private Graph roomGraph;
    private Player winner;
    private boolean running;
    private long gameStartTime;
    
    /**
     * Constrói um motor de jogo vazio.
     */
    public GameEngine() {
        this.players = new ArrayListCustom<>();
        this.turnOrder = new ArrayListCustom<>();
        this.currentTurnIndex = 0;
        this.gameState = GameState.MENU;
        this.gameRules = new GameRules();
        this.running = false;
        this.turnProcessor = new TurnProcessor(this);
    }
    
    /**
     * Inicializa uma partida com jogadores humanos e bots.
     * 
     * @param labyrinth o labirinto do jogo
     * @param humanPlayers lista de jogadores humanos
     * @param botPlayers lista de jogadores bots
     */
    public void initializeGame(Labyrinth labyrinth, ArrayListCustom<Player> humanPlayers, ArrayListCustom<BotPlayer> botPlayers) {
        this.labyrinth = labyrinth;
        this.players.clear();
        this.turnOrder.clear();
        this.currentTurnIndex = 0;
        this.winner = null;
        
        // Adicionar jogadores humanos
        if (humanPlayers != null) {
            for (int i = 0; i < humanPlayers.size(); i++) {
                Player player = humanPlayers.get(i);
                players.add(player);
                turnOrder.add(player);
            }
        }
        
        // Adicionar jogadores bots
        if (botPlayers != null) {
            for (int i = 0; i < botPlayers.size(); i++) {
                BotPlayer bot = botPlayers.get(i);
                players.add(bot);
                turnOrder.add(bot);
            }
        }
        
        // Construir grafo do labirinto
        buildRoomGraph();
        
        // Posicionar todos os jogadores na entrada
        Room entrance = labyrinth.getEntrance();
        if (entrance != null) {
            for (int i = 0; i < players.size(); i++) {
                Player player = players.get(i);
                player.setCurrentRoom(entrance);
                player.addVisitedRoom(entrance);
                entrance.setVisited(true);
            }
        }
        
        // Gerar ordem aleatória dos turnos
        shuffleTurnOrder();
        
        this.running = true;
        this.gameState = GameState.PLAYING;
        this.gameStartTime = System.currentTimeMillis();
    }
    
    /**
     * Constrói o grafo de salas do labirinto.
     */
    private void buildRoomGraph() {
        this.roomGraph = new Graph();
        
        // Adicionar todas as salas ao grafo
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            roomGraph.addRoom(rooms.get(i));
        }
        
        // Adicionar corredores ao grafo
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            Room from = corridor.getFromRoom();
            Room to = corridor.getToRoom();
            
            if (from != null && to != null) {
                roomGraph.addCorridor(from.getId(), to.getId(), corridor.getWeight());
                
                if (corridor.isBidirectional()) {
                    roomGraph.addCorridor(to.getId(), from.getId(), corridor.getWeight());
                }
            }
        }
    }
    
    /**
     * Embaralha a ordem dos turnos aleatoriamente.
     */
    private void shuffleTurnOrder() {
        // Algoritmo de Fisher-Yates simplificado
        for (int i = turnOrder.size() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Player temp = turnOrder.get(i);
            turnOrder.set(i, turnOrder.get(j));
            turnOrder.set(j, temp);
        }
    }
    
    /**
     * Processa o próximo turno.
     * 
     * @return mensagem descrevendo o que aconteceu no turno
     */
    public String processNextTurn() {
        if (!running || gameState != GameState.PLAYING) {
            return "Jogo não está em execução.";
        }
        
        if (turnOrder.isEmpty()) {
            return "Nenhum jogador no jogo.";
        }
        
        Player currentPlayer = turnOrder.get(currentTurnIndex);
        String result = turnProcessor.processTurn(currentPlayer);
        
        // Verificar vitória
        if (checkVictory(currentPlayer)) {
            winner = currentPlayer;
            gameState = GameState.VICTORY;
            running = false;
            result += "\n" + currentPlayer.getName() + " venceu o jogo!\n";
            return result;
        }
        
        // Avançar para o próximo turno
        advanceTurn();
        
        return result;
    }
    
    /**
     * Avança para o próximo turno, considerando turnos extras e bloqueios.
     */
    private void advanceTurn() {
        Player currentPlayer = turnOrder.get(currentTurnIndex);
        
        // Verificar se o jogador tem turnos extras
        if (currentPlayer.getExtraTurns() > 0 && currentPlayer.useExtraTurn()) {
            // Jogador joga novamente
            return;
        }
        
        // Avançar para o próximo jogador
        currentTurnIndex = (currentTurnIndex + 1) % turnOrder.size();
        
        // Pular jogadores bloqueados
        int attempts = 0;
        while (attempts < turnOrder.size()) {
            Player nextPlayer = turnOrder.get(currentTurnIndex);
            if (!nextPlayer.isBlocked()) {
                break;
            }
            // Decrementar turnos bloqueados
            nextPlayer.decrementTurnsBlocked();
            currentTurnIndex = (currentTurnIndex + 1) % turnOrder.size();
            attempts++;
        }
    }
    
    /**
     * Move um jogador para uma sala adjacente.
     * 
     * @param player o jogador
     * @param targetRoom a sala de destino
     * @return mensagem descrevendo o resultado
     */
    public String movePlayer(Player player, Room targetRoom) {
        if (player == null || targetRoom == null) {
            return "Movimento inválido";
        }
        
        return turnProcessor.processMovement(player, targetRoom);
    }
    
    /**
     * Executa um evento e aplica seus efeitos.
     * 
     * @param event o evento a executar
     * @param player o jogador afetado
     * @return mensagem descrevendo o resultado
     */
    public String executeEvent(Event event, Player player) {
        if (event == null || player == null) {
            return null;
        }
        
        if (!event.canTrigger()) {
            return null;
        }
        
        event.trigger();
        StringBuilder result = new StringBuilder();
        result.append("Evento ativado: ").append(event.getName()).append(" - ").append(event.getDescription()).append("\n");
        
        switch (event.getType()) {
            case EXTRA_TURN:
                int extraTurns = getIntParameter(event, "turns", 1);
                player.addExtraTurns(extraTurns);
                result.append(player.getName()).append(" recebeu ").append(extraTurns).append(" turno(s) extra(s).\n");
                break;
                
            case SKIP_TURNS:
                int skipTurns = getIntParameter(event, "turns", 1);
                player.setTurnsBlocked(skipTurns);
                result.append(player.getName()).append(" perdeu ").append(skipTurns).append(" turno(s).\n");
                break;
                
            case RETREAT:
                // Mover jogador para a sala anterior
                ArrayListCustom<Room> visited = player.getVisitedRooms();
                if (visited.size() > 1) {
                    Room previousRoom = visited.get(visited.size() - 2);
                    player.setCurrentRoom(previousRoom);
                    result.append(player.getName()).append(" foi forçado a recuar para ").append(previousRoom.getName()).append(".\n");
                }
                break;
                
            case BONUS_POINTS:
                int bonusPoints = getIntParameter(event, "points", 0);
                player.addScore(bonusPoints);
                result.append(player.getName()).append(" recebeu ").append(bonusPoints).append(" pontos.\n");
                break;
                
            case PENALTY_POINTS:
                int penaltyPoints = getIntParameter(event, "points", 0);
                player.addScore(-penaltyPoints);
                result.append(player.getName()).append(" perdeu ").append(penaltyPoints).append(" pontos.\n");
                break;
                
            case HEALTH_MODIFIER:
                int healthChange = getIntParameter(event, "health", 0);
                player.setHealth(player.getHealth() + healthChange);
                result.append(player.getName()).append(" teve sua saúde modificada em ").append(healthChange).append(".\n");
                break;
                
            case BLOCK_PLAYER:
                int blockTurns = getIntParameter(event, "turns", 1);
                player.setTurnsBlocked(blockTurns);
                result.append(player.getName()).append(" foi bloqueado por ").append(blockTurns).append(" turno(s).\n");
                break;
                
            case TELEPORT:
                // Teleportar para sala aleatória
                ArrayListCustom<Room> allRooms = labyrinth.getRooms();
                if (!allRooms.isEmpty()) {
                    int randomIndex = (int) (Math.random() * allRooms.size());
                    Room randomRoom = allRooms.get(randomIndex);
                    player.setCurrentRoom(randomRoom);
                    player.addVisitedRoom(randomRoom);
                    result.append(player.getName()).append(" foi teleportado para ").append(randomRoom.getName()).append(".\n");
                }
                break;
                
            case SWAP_PLAYER:
                // Trocar posição com outro jogador aleatório
                if (players.size() > 1) {
                    Player otherPlayer = null;
                    int attempts = 0;
                    while (otherPlayer == null || otherPlayer == player) {
                        int randomIndex = (int) (Math.random() * players.size());
                        otherPlayer = players.get(randomIndex);
                        attempts++;
                        if (attempts > 10) break;
                    }
                    
                    if (otherPlayer != null && otherPlayer != player) {
                        Room tempRoom = player.getCurrentRoom();
                        player.setCurrentRoom(otherPlayer.getCurrentRoom());
                        otherPlayer.setCurrentRoom(tempRoom);
                        result.append(player.getName()).append(" trocou de posição com ").append(otherPlayer.getName()).append(".\n");
                    }
                }
                break;
                
            case GLOBAL_SHUFFLE:
                // Embaralhar posições de todos os jogadores
                ArrayListCustom<Room> playerRooms = new ArrayListCustom<>();
                for (int i = 0; i < players.size(); i++) {
                    playerRooms.add(players.get(i).getCurrentRoom());
                }
                
                // Embaralhar
                for (int i = playerRooms.size() - 1; i > 0; i--) {
                    int j = (int) (Math.random() * (i + 1));
                    Room temp = playerRooms.get(i);
                    playerRooms.set(i, playerRooms.get(j));
                    playerRooms.set(j, temp);
                }
                
                // Aplicar novas posições
                for (int i = 0; i < players.size(); i++) {
                    players.get(i).setCurrentRoom(playerRooms.get(i));
                }
                result.append("Todas as posições foram embaralhadas!\n");
                break;
                
            default:
                result.append("Evento customizado executado.\n");
                break;
        }
        
        player.addHistoryEntry("Evento: " + event.getName());
        return result.toString();
    }
    
    /**
     * Obtém um parâmetro inteiro de um evento.
     */
    private int getIntParameter(Event event, String key, int defaultValue) {
        Object value = event.getParameter(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }
    
    /**
     * Processa uma sala especial (puzzle, alavanca).
     * 
     * @param player o jogador
     * @param room a sala
     * @return mensagem descrevendo o resultado
     */
    public String processSpecialRoom(Player player, Room room) {
        if (player == null || room == null) {
            return null;
        }
        
        StringBuilder result = new StringBuilder();
        
        // Processar puzzle
        if (room.hasPuzzle() && !room.getPuzzle().isSolved()) {
            Puzzle puzzle = room.getPuzzle();
            result.append("Puzzle encontrado: ").append(puzzle.getName()).append("\n");
            result.append("Pergunta: ").append(puzzle.getQuestion()).append("\n");
        }
        
        // Processar alavanca
        if (room.hasLever()) {
            Lever lever = room.getLever();
            result.append("Alavanca encontrada: ").append(lever.getName()).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * Resolve um puzzle.
     * 
     * @param player o jogador
     * @param puzzle o puzzle
     * @param answer a resposta
     * @return mensagem descrevendo o resultado
     */
    public String solvePuzzle(Player player, Puzzle puzzle, String answer) {
        if (player == null || puzzle == null) {
            return "Puzzle inválido";
        }
        
        if (puzzle.isSolved()) {
            return "Puzzle já foi resolvido";
        }
        
        if (puzzle.checkSolution(answer)) {
            player.addScore(puzzle.getRewardPoints());
            player.addHistoryEntry("Resolveu puzzle: " + puzzle.getName() + " (+" + puzzle.getRewardPoints() + " pontos)");
            return "Resposta correta! Você ganhou " + puzzle.getRewardPoints() + " pontos.";
        } else {
            return "Resposta incorreta. Tente novamente.";
        }
    }
    
    /**
     * Ativa uma alavanca.
     * 
     * @param player o jogador
     * @param lever a alavanca
     * @return mensagem descrevendo o resultado
     */
    public String activateLever(Player player, Lever lever) {
        if (player == null || lever == null) {
            return "Alavanca inválida";
        }
        
        // Verificar se precisa de item
        if (lever.getRequiredItemId() >= 0) {
            boolean hasItem = false;
            ArrayListCustom<Item> inventory = player.getInventory();
            for (int i = 0; i < inventory.size(); i++) {
                if (inventory.get(i).getId() == lever.getRequiredItemId()) {
                    hasItem = true;
                    break;
                }
            }
            
            if (!hasItem) {
                return "Item necessário para ativar a alavanca não encontrado";
            }
        }
        
        boolean wasActivated = lever.isActivated();
        lever.toggle();
        
        String effect = lever.isActivated() ? lever.getActivationEffect() : lever.getDeactivationEffect();
        player.addHistoryEntry("Ativou alavanca: " + lever.getName());
        
        // Aplicar efeito global (ex: desbloquear corredores)
        applyLeverEffect(lever, lever.isActivated());
        
        return "Alavanca " + (lever.isActivated() ? "ativada" : "desativada") + ": " + effect;
    }
    
    /**
     * Aplica o efeito de uma alavanca no labirinto.
     */
    private void applyLeverEffect(Lever lever, boolean activated) {
        // Implementação simplificada - pode ser expandida
        // Por exemplo, desbloquear corredores específicos
        String effect = activated ? lever.getActivationEffect() : lever.getDeactivationEffect();
        
        // Se o efeito menciona "abrir portas" ou "desbloquear", podemos desbloquear corredores
        if (effect != null && effect.toLowerCase().contains("abrir")) {
            // Desbloquear todos os corredores bloqueados
            ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
            for (int i = 0; i < corridors.size(); i++) {
                Corridor corridor = corridors.get(i);
                if (corridor.isBlocked()) {
                    corridor.setBlocked(false);
                }
            }
        }
    }
    
    /**
     * Verifica se um jogador venceu (chegou ao centro).
     * 
     * @param player o jogador
     * @return true se o jogador venceu
     */
    public boolean checkVictory(Player player) {
        if (player == null || labyrinth == null) {
            return false;
        }
        
        Room currentRoom = player.getCurrentRoom();
        Room center = null;
        
        // Encontrar sala central
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            if (room.getType() == RoomType.CENTER) {
                center = room;
                break;
            }
        }
        
        return center != null && currentRoom == center;
    }
    
    /**
     * Retorna as salas adjacentes a uma sala.
     * 
     * @param room a sala
     * @return lista de salas adjacentes
     */
    public ArrayListCustom<Room> getAdjacentRooms(Room room) {
        ArrayListCustom<Room> adjacent = new ArrayListCustom<>();
        
        if (room == null || roomGraph == null) {
            return adjacent;
        }
        
        return roomGraph.getAdjacentRooms(room.getId());
    }
    
    /**
     * Encontra um corredor entre duas salas.
     * 
     * @param from sala de origem
     * @param to sala de destino
     * @return o corredor, ou null se não encontrado
     */
    public Corridor findCorridor(Room from, Room to) {
        if (from == null || to == null) {
            return null;
        }
        
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            if ((corridor.getFromRoom().getId() == from.getId() && corridor.getToRoom().getId() == to.getId()) ||
                (corridor.isBidirectional() && corridor.getFromRoom().getId() == to.getId() && corridor.getToRoom().getId() == from.getId())) {
                return corridor;
            }
        }
        
        return null;
    }
    
    // Getters e Setters
    
    public Labyrinth getLabyrinth() {
        return labyrinth;
    }
    
    public ArrayListCustom<Player> getPlayers() {
        return players;
    }
    
    public Player getCurrentPlayer() {
        if (turnOrder.isEmpty() || currentTurnIndex >= turnOrder.size()) {
            return null;
        }
        return turnOrder.get(currentTurnIndex);
    }
    
    public GameState getGameState() {
        return gameState;
    }
    
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }
    
    public boolean isRunning() {
        return running;
    }
    
    public void stop() {
        this.running = false;
        this.gameState = GameState.EXIT;
    }
    
    public Player getWinner() {
        return winner;
    }
    
    public long getGameStartTime() {
        return gameStartTime;
    }
    
    public long getGameDuration() {
        return System.currentTimeMillis() - gameStartTime;
    }
}
