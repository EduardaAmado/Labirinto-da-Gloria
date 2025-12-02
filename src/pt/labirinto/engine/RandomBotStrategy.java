package pt.labirinto.engine;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;

/**
 * Estratégia de bot aleatória.
 * O bot toma decisões completamente aleatórias.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class RandomBotStrategy implements BotStrategy {
    
    /**
     * Escolhe uma sala aleatória das disponíveis.
     */
    @Override
    public Room chooseNextRoom(BotPlayer bot, Room currentRoom, ArrayListCustom<Room> availableRooms, Labyrinth labyrinth) {
        if (availableRooms == null || availableRooms.isEmpty()) {
            return null;
        }
        
        int randomIndex = (int) (Math.random() * availableRooms.size());
        return availableRooms.get(randomIndex);
    }
    
    /**
     * Decide aleatoriamente se deve coletar um item (50% de chance).
     */
    @Override
    public boolean shouldCollectItem(BotPlayer bot, Item item, Room currentRoom) {
        return Math.random() < 0.5;
    }
    
    /**
     * Decide aleatoriamente se deve usar um item (30% de chance).
     */
    @Override
    public boolean shouldUseItem(BotPlayer bot, Item item, Room currentRoom) {
        return Math.random() < 0.3;
    }
    
    /**
     * Tenta resolver o puzzle com uma resposta aleatória (20% de chance de tentar).
     */
    @Override
    public String attemptPuzzle(BotPlayer bot, Puzzle puzzle, Room currentRoom) {
        if (Math.random() < 0.2) {
            // Retorna uma resposta aleatória (geralmente incorreta)
            return "resposta_aleatoria_" + (int)(Math.random() * 1000);
        }
        return null;
    }
    
    /**
     * Decide aleatoriamente se deve ativar uma alavanca (40% de chance).
     */
    @Override
    public boolean shouldActivateLever(BotPlayer bot, Lever lever, Room currentRoom) {
        return Math.random() < 0.4;
    }
}

