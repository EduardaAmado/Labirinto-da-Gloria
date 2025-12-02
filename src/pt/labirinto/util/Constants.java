package pt.labirinto.util;

/**
 * Classe que contém constantes utilizadas em todo o jogo.
 * Centraliza valores que são usados em múltiplas partes do código.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Constants {
    
    /**
     * Direções possíveis no labirinto.
     */
    public static final String DIRECTION_NORTH = "norte";
    public static final String DIRECTION_SOUTH = "sul";
    public static final String DIRECTION_EAST = "este";
    public static final String DIRECTION_WEST = "oeste";
    public static final String DIRECTION_UP = "cima";
    public static final String DIRECTION_DOWN = "baixo";
    
    /**
     * Comandos do jogo.
     */
    public static final String CMD_MOVE = "mover";
    public static final String CMD_LOOK = "olhar";
    public static final String CMD_TAKE = "pegar";
    public static final String CMD_USE = "usar";
    public static final String CMD_INVENTORY = "inventario";
    public static final String CMD_QUIT = "sair";
    public static final String CMD_HELP = "ajuda";
    
    /**
     * Caminhos de recursos.
     */
    public static final String RESOURCES_PATH = "resources/";
    public static final String MAPS_PATH = RESOURCES_PATH + "maps/";
    public static final String PUZZLES_PATH = RESOURCES_PATH + "puzzles/";
    
    /**
     * Valores padrão do jogo.
     */
    public static final int DEFAULT_PLAYER_HEALTH = 100;
    public static final int DEFAULT_PLAYER_MAX_HEALTH = 100;
    public static final int DEFAULT_PLAYER_SCORE = 0;
    
    /**
     * Limites do jogo.
     */
    public static final int MAX_INVENTORY_SIZE = 20;
    public static final int MAX_ROOM_NAME_LENGTH = 50;
    public static final int MAX_ITEM_NAME_LENGTH = 30;
    
    /**
     * Mensagens do jogo.
     */
    public static final String MSG_WELCOME = "Bem-vindo ao Labirinto da Glória!";
    public static final String MSG_GAME_OVER = "Game Over!";
    public static final String MSG_VICTORY = "Parabéns! Você encontrou a saída!";
    public static final String MSG_INVALID_COMMAND = "Comando inválido. Digite 'ajuda' para ver os comandos disponíveis.";
    
    /**
     * Construtor privado para prevenir instanciação.
     */
    private Constants() {
        throw new AssertionError("Esta classe não deve ser instanciada.");
    }
}

