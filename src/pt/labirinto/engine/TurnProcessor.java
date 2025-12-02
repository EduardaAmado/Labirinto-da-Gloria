package pt.labirinto.engine;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;

/**
 * Processa turnos individuais do jogo.
 * Mostra o estado atual e gerencia a execução de ações por turno.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class TurnProcessor {
    
    private GameEngine gameEngine;
    
    /**
     * Constrói um processador de turnos.
     * 
     * @param gameEngine o motor do jogo
     */
    public TurnProcessor(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
    
    /**
     * Processa o turno de um jogador.
     * 
     * @param player o jogador cujo turno será processado
     * @return mensagem descrevendo o que aconteceu no turno
     */
    public String processTurn(Player player) {
        if (player == null) {
            return "Erro: jogador inválido";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("=== Turno de ").append(player.getName()).append(" ===\n");
        
        // Verificar se o jogador está bloqueado
        if (player.isBlocked()) {
            player.decrementTurnsBlocked();
            result.append(player.getName()).append(" está bloqueado e perde este turno.\n");
            result.append("Turnos bloqueados restantes: ").append(player.getTurnsBlocked()).append("\n");
            return result.toString();
        }
        
        // Mostrar estado atual
        result.append(showCurrentState(player));
        
        // Processar efeitos ativos
        processActiveEffects(player, result);
        
        return result.toString();
    }
    
    /**
     * Mostra o estado atual do jogador.
     * 
     * @param player o jogador
     * @return string com o estado atual
     */
    public String showCurrentState(Player player) {
        StringBuilder state = new StringBuilder();
        
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom != null) {
            state.append("\nSala Atual: ").append(currentRoom.getName()).append(" (ID: ").append(currentRoom.getId()).append(")\n");
            state.append("Descrição: ").append(currentRoom.getDescription()).append("\n");
            state.append("Tipo: ").append(currentRoom.getType()).append("\n");
            
            // Mostrar salas adjacentes
            ArrayListCustom<Room> adjacent = gameEngine.getAdjacentRooms(currentRoom);
            if (!adjacent.isEmpty()) {
                state.append("Salas adjacentes: ");
                for (int i = 0; i < adjacent.size(); i++) {
                    Room adj = adjacent.get(i);
                    state.append(adj.getName()).append(" (ID: ").append(adj.getId()).append(")");
                    if (i < adjacent.size() - 1) {
                        state.append(", ");
                    }
                }
                state.append("\n");
            }
            
            // Mostrar itens na sala
            ArrayListCustom<Item> items = currentRoom.getItems();
            if (!items.isEmpty()) {
                state.append("Itens na sala: ");
                for (int i = 0; i < items.size(); i++) {
                    state.append(items.get(i).getName());
                    if (i < items.size() - 1) {
                        state.append(", ");
                    }
                }
                state.append("\n");
            }
            
            // Mostrar puzzle se existir
            if (currentRoom.hasPuzzle() && !currentRoom.getPuzzle().isSolved()) {
                state.append("Puzzle disponível: ").append(currentRoom.getPuzzle().getName()).append("\n");
            }
            
            // Mostrar alavanca se existir
            if (currentRoom.hasLever()) {
                Lever lever = currentRoom.getLever();
                state.append("Alavanca disponível: ").append(lever.getName());
                state.append(" (").append(lever.isActivated() ? "Ativada" : "Desativada").append(")\n");
            }
        }
        
        state.append("\nPontuação: ").append(player.getScore()).append("\n");
        state.append("Saúde: ").append(player.getHealth()).append("/").append(player.getMaxHealth()).append("\n");
        state.append("Turnos extras: ").append(player.getExtraTurns()).append("\n");
        
        // Mostrar inventário
        ArrayListCustom<Item> inventory = player.getInventory();
        if (!inventory.isEmpty()) {
            state.append("Inventário: ");
            for (int i = 0; i < inventory.size(); i++) {
                state.append(inventory.get(i).getName());
                if (i < inventory.size() - 1) {
                    state.append(", ");
                }
            }
            state.append("\n");
        }
        
        return state.toString();
    }
    
    /**
     * Processa efeitos ativos do jogador.
     */
    private void processActiveEffects(Player player, StringBuilder result) {
        // Processar turnos extras
        if (player.getExtraTurns() > 0) {
            result.append("Você tem ").append(player.getExtraTurns()).append(" turno(s) extra(s) disponível(is).\n");
        }
        
        // Outros efeitos podem ser processados aqui
    }
    
    /**
     * Processa a movimentação de um jogador.
     * 
     * @param player o jogador
     * @param targetRoom a sala de destino
     * @return mensagem descrevendo o resultado do movimento
     */
    public String processMovement(Player player, Room targetRoom) {
        if (player == null || targetRoom == null) {
            return "Movimento inválido";
        }
        
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom == null) {
            return "Jogador não está em nenhuma sala";
        }
        
        // Verificar se o movimento é válido
        ArrayListCustom<Room> adjacent = gameEngine.getAdjacentRooms(currentRoom);
        if (!adjacent.contains(targetRoom)) {
            return "Sala não é adjacente à sala atual";
        }
        
        // Encontrar o corredor
        Corridor corridor = gameEngine.findCorridor(currentRoom, targetRoom);
        if (corridor == null) {
            return "Corredor não encontrado";
        }
        
        if (corridor.isBlocked()) {
            return "Corredor está bloqueado: " + corridor.getBlockReason();
        }
        
        // Verificar se a sala de destino está trancada
        if (targetRoom.isLocked()) {
            // Verificar se o jogador tem a chave
            String lockKey = targetRoom.getLockKey();
            if (lockKey != null && !hasKey(player, lockKey)) {
                return "Sala está trancada. Chave necessária: " + lockKey;
            }
        }
        
        // Executar eventos do corredor
        StringBuilder eventResults = new StringBuilder();
        ArrayListCustom<Event> events = corridor.getEvents();
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            if (event.canTrigger()) {
                String eventResult = gameEngine.executeEvent(event, player);
                if (eventResult != null && !eventResult.isEmpty()) {
                    eventResults.append(eventResult).append("\n");
                }
            }
        }
        
        // Mover o jogador
        player.setCurrentRoom(targetRoom);
        player.addVisitedRoom(targetRoom);
        targetRoom.setVisited(true);
        
        // Adicionar ao histórico
        player.addHistoryEntry("Moveu-se para " + targetRoom.getName() + " (ID: " + targetRoom.getId() + ")");
        
        StringBuilder result = new StringBuilder();
        result.append(player.getName()).append(" moveu-se para ").append(targetRoom.getName()).append(".\n");
        if (eventResults.length() > 0) {
            result.append(eventResults.toString());
        }
        
        // Processar sala especial
        String roomResult = processSpecialRoom(player, targetRoom);
        if (roomResult != null && !roomResult.isEmpty()) {
            result.append(roomResult).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * Processa salas especiais (puzzle, alavanca, centro).
     */
    private String processSpecialRoom(Player player, Room room) {
        StringBuilder result = new StringBuilder();
        
        switch (room.getType()) {
            case PUZZLE:
                if (room.hasPuzzle() && !room.getPuzzle().isSolved()) {
                    Puzzle puzzle = room.getPuzzle();
                    result.append("Você encontrou um puzzle: ").append(puzzle.getName()).append("\n");
                    result.append("Pergunta: ").append(puzzle.getQuestion()).append("\n");
                }
                break;
                
            case LEVER:
                if (room.hasLever()) {
                    Lever lever = room.getLever();
                    result.append("Você encontrou uma alavanca: ").append(lever.getName()).append("\n");
                    result.append("Descrição: ").append(lever.getDescription()).append("\n");
                }
                break;
                
            case CENTER:
                result.append("Você chegou à sala central do labirinto!\n");
        // Verificar vitória será feito no GameEngine
                break;
                
            default:
                break;
        }
        
        return result.toString();
    }
    
    /**
     * Verifica se o jogador tem uma chave específica.
     */
    private boolean hasKey(Player player, String keyName) {
        ArrayListCustom<Item> inventory = player.getInventory();
        for (int i = 0; i < inventory.size(); i++) {
            Item item = inventory.get(i);
            if (item.getType() == Item.ItemType.KEY && item.getName().equalsIgnoreCase(keyName)) {
                return true;
            }
        }
        return false;
    }
}

