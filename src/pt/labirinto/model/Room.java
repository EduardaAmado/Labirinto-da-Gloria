package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Representa uma sala no labirinto.
 * Uma sala pode conter itens, puzzles, alavancas e conexões com outras salas.
 * Uma sala pode ter diferentes tipos: entrada, normal, alavanca, puzzle ou centro.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Room {
    
    private int id;
    private String name;
    private String description;
    private RoomType type;
    private ArrayListCustom<Item> items;
    private HashMapCustom<String, Object> properties;
    private boolean visited;
    private boolean locked;
    private String lockKey;
    private Puzzle puzzle; // Puzzle associado (se tipo for PUZZLE)
    private Lever lever; // Alavanca associada (se tipo for LEVER)
    
    /**
     * Constrói uma sala vazia.
     */
    public Room() {
        this.items = new ArrayListCustom<>();
        this.properties = new HashMapCustom<>();
        this.visited = false;
        this.locked = false;
        this.type = RoomType.NORMAL;
        this.puzzle = null;
        this.lever = null;
    }
    
    /**
     * Constrói uma sala com ID, nome e descrição.
     * 
     * @param id o identificador único da sala
     * @param name o nome da sala
     * @param description a descrição da sala
     */
    public Room(int id, String name, String description) {
        this();
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    /**
     * Constrói uma sala com ID, nome, descrição e tipo.
     * 
     * @param id o identificador único da sala
     * @param name o nome da sala
     * @param description a descrição da sala
     * @param type o tipo da sala
     */
    public Room(int id, String name, String description, RoomType type) {
        this(id, name, description);
        this.type = type;
    }
    
    /**
     * Retorna o ID da sala.
     * 
     * @return o ID da sala
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID da sala.
     * 
     * @param id o ID da sala
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna o nome da sala.
     * 
     * @return o nome da sala
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome da sala.
     * 
     * @param name o nome da sala
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição da sala.
     * 
     * @return a descrição da sala
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição da sala.
     * 
     * @param description a descrição da sala
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna a lista de itens na sala.
     * 
     * @return a lista de itens
     */
    public ArrayListCustom<Item> getItems() {
        return items;
    }
    
    /**
     * Retorna as propriedades da sala.
     * 
     * @return as propriedades da sala
     */
    public HashMapCustom<String, Object> getProperties() {
        return properties;
    }
    
    /**
     * Verifica se a sala foi visitada.
     * 
     * @return true se a sala foi visitada
     */
    public boolean isVisited() {
        return visited;
    }
    
    /**
     * Define se a sala foi visitada.
     * 
     * @param visited true se a sala foi visitada
     */
    public void setVisited(boolean visited) {
        this.visited = visited;
    }
    
    /**
     * Verifica se a sala está trancada.
     * 
     * @return true se a sala está trancada
     */
    public boolean isLocked() {
        return locked;
    }
    
    /**
     * Define se a sala está trancada.
     * 
     * @param locked true se a sala está trancada
     */
    public void setLocked(boolean locked) {
        this.locked = locked;
    }
    
    /**
     * Retorna a chave necessária para desbloquear a sala.
     * 
     * @return a chave necessária
     */
    public String getLockKey() {
        return lockKey;
    }
    
    /**
     * Define a chave necessária para desbloquear a sala.
     * 
     * @param lockKey a chave necessária
     */
    public void setLockKey(String lockKey) {
        this.lockKey = lockKey;
    }
    
    /**
     * Retorna o tipo da sala.
     * 
     * @return o tipo da sala
     */
    public RoomType getType() {
        return type;
    }
    
    /**
     * Define o tipo da sala.
     * 
     * @param type o tipo da sala
     */
    public void setType(RoomType type) {
        this.type = type;
    }
    
    /**
     * Retorna o puzzle associado à sala.
     * 
     * @return o puzzle, ou null se não houver
     */
    public Puzzle getPuzzle() {
        return puzzle;
    }
    
    /**
     * Define o puzzle associado à sala.
     * 
     * @param puzzle o puzzle a ser associado
     */
    public void setPuzzle(Puzzle puzzle) {
        this.puzzle = puzzle;
        if (puzzle != null && this.type != RoomType.PUZZLE) {
            this.type = RoomType.PUZZLE;
        }
    }
    
    /**
     * Retorna a alavanca associada à sala.
     * 
     * @return a alavanca, ou null se não houver
     */
    public Lever getLever() {
        return lever;
    }
    
    /**
     * Define a alavanca associada à sala.
     * 
     * @param lever a alavanca a ser associada
     */
    public void setLever(Lever lever) {
        this.lever = lever;
        if (lever != null && this.type != RoomType.LEVER) {
            this.type = RoomType.LEVER;
        }
    }
    
    /**
     * Verifica se a sala tem um puzzle.
     * 
     * @return true se a sala tem um puzzle
     */
    public boolean hasPuzzle() {
        return puzzle != null;
    }
    
    /**
     * Verifica se a sala tem uma alavanca.
     * 
     * @return true se a sala tem uma alavanca
     */
    public boolean hasLever() {
        return lever != null;
    }
}

