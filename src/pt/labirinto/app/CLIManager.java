package pt.labirinto.app;

import pt.labirinto.engine.GameEngine;
import pt.labirinto.engine.TurnProcessor;
import pt.labirinto.io.GameStatistics;
import pt.labirinto.io.ReportWriter;
import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Gerenciador de interface via terminal (CLI).
 * Mostra o estado do jogo, permite interações e exibe logs de eventos.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class CLIManager {
    
    private GameEngine gameEngine;
    private TurnProcessor turnProcessor;
    private BufferedReader reader;
    private ArrayListCustom<String> eventLogs;
    private GameStatistics statistics;
    private ReportWriter reportWriter;
    
    /**
     * Constrói um gerenciador CLI.
     * 
     * @param gameEngine o motor do jogo
     */
    public CLIManager(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.turnProcessor = new TurnProcessor(gameEngine);
        this.reader = new BufferedReader(new InputStreamReader(System.in));
        this.eventLogs = new ArrayListCustom<>();
        this.statistics = new GameStatistics();
        this.reportWriter = new ReportWriter();
        
        // Registrar jogadores nas estatísticas
        ArrayListCustom<Player> players = gameEngine.getPlayers();
        for (int i = 0; i < players.size(); i++) {
            statistics.registerPlayer(players.get(i));
        }
    }
    
    /**
     * Inicia o loop principal do jogo manual.
     */
    public void startManualGame() {
        clearScreen();
        System.out.println("=== LABIRINTO DA GLÓRIA - MODO MANUAL ===\n");
        
        while (gameEngine.isRunning() && gameEngine.getGameState() == pt.labirinto.engine.GameState.PLAYING) {
            Player currentPlayer = gameEngine.getCurrentPlayer();
            if (currentPlayer == null) {
                break;
            }
            
            // Verificar se é bot
            if (currentPlayer instanceof BotPlayer) {
                processBotTurn((BotPlayer) currentPlayer);
            } else {
                processHumanTurn(currentPlayer);
            }
            
            // Verificar vitória
            if (gameEngine.getWinner() != null) {
                showVictoryScreen();
                break;
            }
        }
    }
    
    /**
     * Inicia o loop principal do jogo automático (apenas bots).
     */
    public void startAutomaticGame() {
        clearScreen();
        System.out.println("=== LABIRINTO DA GLÓRIA - MODO AUTOMÁTICO ===\n");
        System.out.println("Os bots jogarão automaticamente. Acompanhe a partida!\n");
        waitForEnter();
        
        while (gameEngine.isRunning() && gameEngine.getGameState() == pt.labirinto.engine.GameState.PLAYING) {
            Player currentPlayer = gameEngine.getCurrentPlayer();
            if (currentPlayer == null) {
                break;
            }
            
            // Todos são bots no modo automático
            if (currentPlayer instanceof BotPlayer) {
                processBotTurn((BotPlayer) currentPlayer);
            }
            
            // Verificar vitória
            if (gameEngine.getWinner() != null) {
                showVictoryScreen();
                break;
            }
        }
    }
    
    /**
     * Processa o turno de um jogador humano.
     */
    private void processHumanTurn(Player player) {
        clearScreen();
        showGameHeader();
        showCurrentState(player);
        showEventLogs();
        showHistory(player);
        
        System.out.println("\n=== AÇÕES DISPONÍVEIS ===");
        System.out.println("1. Mover para outra sala");
        System.out.println("2. Resolver puzzle (se disponível)");
        System.out.println("3. Ativar alavanca (se disponível)");
        System.out.println("4. Ver inventário");
        System.out.println("5. Pular turno");
        System.out.print("\nEscolha uma ação: ");
        
        String choice = readLine().trim();
        
        switch (choice) {
            case "1":
                handleMovement(player);
                break;
            case "2":
                handlePuzzle(player);
                break;
            case "3":
                handleLever(player);
                break;
            case "4":
                showInventory(player);
                waitForEnter();
                break;
            case "5":
                addEventLog(player.getName() + " pulou o turno.");
                break;
            default:
                System.out.println("Opção inválida!");
                waitForEnter();
                return;
        }
        
        // Processar turno no engine
        String turnResult = gameEngine.processNextTurn();
        if (turnResult != null && !turnResult.isEmpty()) {
            addEventLog(turnResult);
        }
    }
    
    /**
     * Processa o turno de um bot.
     */
    private void processBotTurn(BotPlayer bot) {
        clearScreen();
        showGameHeader();
        showCurrentState(bot);
        showEventLogs();
        
        System.out.println("\n=== TURNO DO BOT: " + bot.getName() + " ===");
        System.out.println("Processando decisão do bot...\n");
        
        Room currentRoom = bot.getCurrentRoom();
        if (currentRoom != null) {
            ArrayListCustom<Room> adjacent = gameEngine.getAdjacentRooms(currentRoom);
            
            if (!adjacent.isEmpty()) {
                Room chosenRoom = bot.getStrategy().chooseNextRoom(bot, currentRoom, adjacent, gameEngine.getLabyrinth());
                if (chosenRoom != null) {
                    // Rastrear eventos antes do movimento
                    Corridor corridor = gameEngine.findCorridor(currentRoom, chosenRoom);
                    if (corridor != null && corridor.hasEvents()) {
                        ArrayListCustom<Event> events = corridor.getEvents();
                        for (int j = 0; j < events.size(); j++) {
                            Event event = events.get(j);
                            if (event.canTrigger()) {
                                statistics.recordEvent(bot, event);
                            }
                        }
                    }
                    
                    String result = gameEngine.movePlayer(bot, chosenRoom);
                    addEventLog(result);
                    
                    // Processar puzzle se houver
                    if (chosenRoom.hasPuzzle() && !chosenRoom.getPuzzle().isSolved()) {
                        Puzzle puzzle = chosenRoom.getPuzzle();
                        String answer = bot.getStrategy().attemptPuzzle(bot, puzzle, chosenRoom);
                        if (answer != null) {
                            boolean correct = puzzle.checkSolution(answer);
                            String puzzleResult = gameEngine.solvePuzzle(bot, puzzle, answer);
                            addEventLog(puzzleResult);
                            statistics.recordPuzzleAttempt(bot, puzzle, correct);
                        }
                    }
                    
                    // Processar alavanca se houver
                    if (chosenRoom.hasLever()) {
                        Lever lever = chosenRoom.getLever();
                        if (bot.getStrategy().shouldActivateLever(bot, lever, chosenRoom)) {
                            String leverResult = gameEngine.activateLever(bot, lever);
                            addEventLog(leverResult);
                        }
                    }
                }
            }
        }
        
        // Processar turno no engine
        statistics.recordTurn();
        String turnResult = gameEngine.processNextTurn();
        if (turnResult != null && !turnResult.isEmpty()) {
            addEventLog(turnResult);
        }
        
        System.out.println("Bot " + bot.getName() + " completou seu turno.");
        waitForEnter();
    }
    
    /**
     * Gerencia a movimentação do jogador.
     */
    private void handleMovement(Player player) {
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom == null) {
            System.out.println("Erro: jogador não está em nenhuma sala.");
            waitForEnter();
            return;
        }
        
        ArrayListCustom<Room> adjacent = gameEngine.getAdjacentRooms(currentRoom);
        
        if (adjacent.isEmpty()) {
            System.out.println("Não há salas adjacentes disponíveis.");
            waitForEnter();
            return;
        }
        
        System.out.println("\n=== SALAS DISPONÍVEIS ===");
        for (int i = 0; i < adjacent.size(); i++) {
            Room room = adjacent.get(i);
            System.out.println((i + 1) + ". " + room.getName() + " (ID: " + room.getId() + ")");
            System.out.println("   " + room.getDescription());
            if (room.isLocked()) {
                System.out.println("   [TRANCADA - Chave necessária: " + room.getLockKey() + "]");
            }
        }
        
        System.out.print("\nEscolha uma sala (número) ou 0 para cancelar: ");
        String choice = readLine().trim();
        
        try {
            int index = Integer.parseInt(choice);
            if (index == 0) {
                return;
            }
            if (index > 0 && index <= adjacent.size()) {
                Room targetRoom = adjacent.get(index - 1);
                
                // Rastrear eventos antes do movimento
                if (currentRoom != null) {
                    Corridor corridor = gameEngine.findCorridor(currentRoom, targetRoom);
                    if (corridor != null && corridor.hasEvents()) {
                        ArrayListCustom<Event> events = corridor.getEvents();
                        for (int j = 0; j < events.size(); j++) {
                            Event event = events.get(j);
                            if (event.canTrigger()) {
                                statistics.recordEvent(player, event);
                            }
                        }
                    }
                }
                
                String result = gameEngine.movePlayer(player, targetRoom);
                addEventLog(result);
                
                // Verificar vitória
                if (gameEngine.checkVictory(player)) {
                    gameEngine.getWinner();
                }
                
                // Atualizar estatísticas de turnos bloqueados/extras
                GameStatistics.PlayerStats stats = statistics.getPlayerStats(player.getName());
                if (stats != null) {
                    stats.addTurnsBlocked(player.getTurnsBlocked());
                    stats.addExtraTurns(player.getExtraTurns());
                }
            } else {
                System.out.println("Número inválido!");
                waitForEnter();
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida!");
            waitForEnter();
        }
    }
    
    /**
     * Gerencia a resolução de puzzles.
     */
    private void handlePuzzle(Player player) {
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom == null || !currentRoom.hasPuzzle()) {
            System.out.println("Não há puzzle disponível nesta sala.");
            waitForEnter();
            return;
        }
        
        Puzzle puzzle = currentRoom.getPuzzle();
        if (puzzle.isSolved()) {
            System.out.println("Este puzzle já foi resolvido!");
            waitForEnter();
            return;
        }
        
        System.out.println("\n=== PUZZLE ===");
        System.out.println("Nome: " + puzzle.getName());
        System.out.println("Descrição: " + puzzle.getDescription());
        System.out.println("\nPergunta: " + puzzle.getQuestion());
        
        if (puzzle.getHint() != null && !puzzle.getHint().isEmpty()) {
            System.out.print("\nDeseja ver a dica? (s/n): ");
            if (readLine().trim().toLowerCase().equals("s")) {
                System.out.println("Dica: " + puzzle.getHint());
            }
        }
        
        System.out.print("\nSua resposta: ");
        String answer = readLine().trim();
        
        boolean correct = puzzle.checkSolution(answer);
        String result = gameEngine.solvePuzzle(player, puzzle, answer);
        addEventLog(result);
        
        // Registrar tentativa de puzzle
        statistics.recordPuzzleAttempt(player, puzzle, correct);
        
        waitForEnter();
    }
    
    /**
     * Gerencia a ativação de alavancas.
     */
    private void handleLever(Player player) {
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom == null || !currentRoom.hasLever()) {
            System.out.println("Não há alavanca disponível nesta sala.");
            waitForEnter();
            return;
        }
        
        Lever lever = currentRoom.getLever();
        
        System.out.println("\n=== ALAVANCA ===");
        System.out.println("Nome: " + lever.getName());
        System.out.println("Descrição: " + lever.getDescription());
        System.out.println("Estado: " + (lever.isActivated() ? "Ativada" : "Desativada"));
        
        if (lever.getActivationEffect() != null) {
            System.out.println("Efeito de ativação: " + lever.getActivationEffect());
        }
        
        System.out.print("\nDeseja ativar/desativar a alavanca? (s/n): ");
        String choice = readLine().trim().toLowerCase();
        
        if (choice.equals("s")) {
            String result = gameEngine.activateLever(player, lever);
            addEventLog(result);
        }
        
        waitForEnter();
    }
    
    /**
     * Mostra o estado atual do jogo.
     */
    private void showCurrentState(Player player) {
        System.out.println("=== ESTADO ATUAL ===");
        System.out.println(turnProcessor.showCurrentState(player));
    }
    
    /**
     * Mostra o cabeçalho do jogo.
     */
    private void showGameHeader() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           LABIRINTO DA GLÓRIA - PARTIDA EM ANDAMENTO     ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        // Mostrar informações dos jogadores
        ArrayListCustom<Player> players = gameEngine.getPlayers();
        System.out.println("JOGADORES:");
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            String marker = (p == gameEngine.getCurrentPlayer()) ? ">>> " : "    ";
            System.out.println(marker + p.getName() + " - Pontos: " + p.getScore() + 
                             " | Sala: " + (p.getCurrentRoom() != null ? p.getCurrentRoom().getId() : "N/A"));
        }
        System.out.println();
    }
    
    /**
     * Mostra os logs de eventos.
     */
    private void showEventLogs() {
        if (eventLogs.isEmpty()) {
            return;
        }
        
        System.out.println("=== LOGS DE EVENTOS (últimos 5) ===");
        int start = Math.max(0, eventLogs.size() - 5);
        for (int i = start; i < eventLogs.size(); i++) {
            System.out.println("• " + eventLogs.get(i));
        }
        System.out.println();
    }
    
    /**
     * Mostra o histórico parcial do jogador.
     */
    private void showHistory(Player player) {
        ArrayListCustom<String> history = player.getGameHistory();
        if (history.isEmpty()) {
            return;
        }
        
        System.out.println("=== SEU HISTÓRICO (últimas 3 ações) ===");
        int start = Math.max(0, history.size() - 3);
        for (int i = start; i < history.size(); i++) {
            System.out.println("  - " + history.get(i));
        }
        System.out.println();
    }
    
    /**
     * Mostra o inventário do jogador.
     */
    private void showInventory(Player player) {
        System.out.println("\n=== INVENTÁRIO DE " + player.getName().toUpperCase() + " ===");
        ArrayListCustom<Item> inventory = player.getInventory();
        
        if (inventory.isEmpty()) {
            System.out.println("Inventário vazio.");
        } else {
            for (int i = 0; i < inventory.size(); i++) {
                Item item = inventory.get(i);
                System.out.println((i + 1) + ". " + item.getName());
                System.out.println("   " + item.getDescription());
                System.out.println("   Tipo: " + item.getType());
            }
        }
    }
    
    /**
     * Mostra a tela de vitória.
     */
    private void showVictoryScreen() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║                    🏆 VITÓRIA! 🏆                       ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        Player winner = gameEngine.getWinner();
        if (winner != null) {
            System.out.println("Parabéns, " + winner.getName() + "!");
            System.out.println("Você foi o primeiro a chegar à sala central!\n");
            System.out.println("Pontuação final: " + winner.getScore());
            System.out.println("Tempo de jogo: " + (gameEngine.getGameDuration() / 1000) + " segundos\n");
        }
        
        // Mostrar classificação
        showRanking();
        
        // Gerar relatório
        System.out.print("\nDeseja gerar um relatório do jogo? (s/n): ");
        String choice = readLine().trim().toLowerCase();
        if (choice.equals("s")) {
            System.out.print("Caminho do ficheiro de relatório (ex: reports/game_report.json): ");
            String reportPath = readLine().trim();
            if (reportPath.isEmpty()) {
                reportPath = "reports/game_report_" + System.currentTimeMillis() + ".json";
            }
            
            // Criar diretório se não existir
            int lastSlash = reportPath.lastIndexOf('/');
            if (lastSlash > 0) {
                String dirPath = reportPath.substring(0, lastSlash);
                pt.labirinto.io.FileManager fileManager = new pt.labirinto.io.FileManager();
                fileManager.createDirectory(dirPath);
            }
            
            if (reportWriter.writeCompleteGameReport(gameEngine, statistics, reportPath)) {
                System.out.println("Relatório gerado com sucesso: " + reportPath);
            } else {
                System.out.println("Erro ao gerar relatório.");
            }
        }
        
        System.out.println("\nPressione ENTER para voltar ao menu principal...");
        waitForEnter();
    }
    
    /**
     * Mostra a classificação dos jogadores.
     */
    private void showRanking() {
        System.out.println("=== CLASSIFICAÇÃO FINAL ===");
        ArrayListCustom<Player> players = gameEngine.getPlayers();
        
        // Ordenar por pontuação (bubble sort simples)
        for (int i = 0; i < players.size() - 1; i++) {
            for (int j = 0; j < players.size() - i - 1; j++) {
                if (players.get(j).getScore() < players.get(j + 1).getScore()) {
                    Player temp = players.get(j);
                    players.set(j, players.get(j + 1));
                    players.set(j + 1, temp);
                }
            }
        }
        
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " - " + p.getScore() + " pontos");
        }
    }
    
    /**
     * Adiciona um log de evento.
     */
    private void addEventLog(String message) {
        if (message != null && !message.trim().isEmpty()) {
            eventLogs.add(message);
            // Limitar a 50 logs
            if (eventLogs.size() > 50) {
                eventLogs.remove(0);
            }
        }
    }
    
    /**
     * Limpa a tela (simula).
     */
    private void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    /**
     * Lê uma linha do console.
     */
    private String readLine() {
        try {
            return reader.readLine();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Aguarda o usuário pressionar ENTER.
     */
    private void waitForEnter() {
        System.out.print("\nPressione ENTER para continuar...");
        readLine();
    }
}

