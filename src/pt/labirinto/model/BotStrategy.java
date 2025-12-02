package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;

/**
 * Interface que define a estratégia de comportamento de um jogador bot.
 * Implementações desta interface definem como o bot toma decisões no jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public interface BotStrategy {
    
    /**
     * Decide qual direção o bot deve tomar a partir da sala atual.
     * 
     * @param bot o jogador bot
     * @param currentRoom a sala atual do bot
     * @param availableRooms as salas disponíveis para movimento
     * @param labyrinth o labirinto completo
     * @return a sala escolhida para movimento, ou null se não houver movimento
     */
    Room chooseNextRoom(BotPlayer bot, Room currentRoom, ArrayListCustom<Room> availableRooms, Labyrinth labyrinth);
    
    /**
     * Decide se o bot deve coletar um item.
     * 
     * @param bot o jogador bot
     * @param item o item disponível
     * @param currentRoom a sala atual
     * @return true se o bot deve coletar o item
     */
    boolean shouldCollectItem(BotPlayer bot, Item item, Room currentRoom);
    
    /**
     * Decide se o bot deve usar um item.
     * 
     * @param bot o jogador bot
     * @param item o item a ser usado
     * @param currentRoom a sala atual
     * @return true se o bot deve usar o item
     */
    boolean shouldUseItem(BotPlayer bot, Item item, Room currentRoom);
    
    /**
     * Decide se o bot deve tentar resolver um puzzle.
     * 
     * @param bot o jogador bot
     * @param puzzle o puzzle disponível
     * @param currentRoom a sala atual
     * @return a resposta do bot para o puzzle, ou null se não tentar resolver
     */
    String attemptPuzzle(BotPlayer bot, Puzzle puzzle, Room currentRoom);
    
    /**
     * Decide se o bot deve ativar uma alavanca.
     * 
     * @param bot o jogador bot
     * @param lever a alavanca disponível
     * @param currentRoom a sala atual
     * @return true se o bot deve ativar a alavanca
     */
    boolean shouldActivateLever(BotPlayer bot, Lever lever, Room currentRoom);
}

