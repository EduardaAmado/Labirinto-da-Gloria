package pt.labirinto.util;

/**
 * Classe utilitária para validação de dados.
 * Fornece métodos estáticos para validar diferentes tipos de dados
 * utilizados no jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Validator {
    
    /**
     * Valida se uma string não é nula ou vazia.
     * 
     * @param str a string a ser validada
     * @return true se a string é válida
     */
    public static boolean isValidString(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    /**
     * Valida se um ID é válido (maior que zero).
     * 
     * @param id o ID a ser validado
     * @return true se o ID é válido
     */
    public static boolean isValidId(int id) {
        return id > 0;
    }
    
    /**
     * Valida se um valor de saúde é válido (entre 0 e o máximo).
     * 
     * @param health o valor de saúde
     * @param maxHealth o valor máximo de saúde
     * @return true se o valor de saúde é válido
     */
    public static boolean isValidHealth(int health, int maxHealth) {
        return health >= 0 && health <= maxHealth;
    }
    
    /**
     * Valida se uma direção é válida.
     * 
     * @param direction a direção a ser validada
     * @return true se a direção é válida
     */
    public static boolean isValidDirection(String direction) {
        if (!isValidString(direction)) {
            return false;
        }
        
        String dir = direction.toLowerCase().trim();
        return dir.equals(Constants.DIRECTION_NORTH) ||
               dir.equals(Constants.DIRECTION_SOUTH) ||
               dir.equals(Constants.DIRECTION_EAST) ||
               dir.equals(Constants.DIRECTION_WEST) ||
               dir.equals(Constants.DIRECTION_UP) ||
               dir.equals(Constants.DIRECTION_DOWN);
    }
    
    /**
     * Valida se um nome de sala é válido.
     * 
     * @param name o nome da sala
     * @return true se o nome é válido
     */
    public static boolean isValidRoomName(String name) {
        if (!isValidString(name)) {
            return false;
        }
        return name.length() <= Constants.MAX_ROOM_NAME_LENGTH;
    }
    
    /**
     * Valida se um nome de item é válido.
     * 
     * @param name o nome do item
     * @return true se o nome é válido
     */
    public static boolean isValidItemName(String name) {
        if (!isValidString(name)) {
            return false;
        }
        return name.length() <= Constants.MAX_ITEM_NAME_LENGTH;
    }
    
    /**
     * Construtor privado para prevenir instanciação.
     */
    private Validator() {
        throw new AssertionError("Esta classe não deve ser instanciada.");
    }
}

