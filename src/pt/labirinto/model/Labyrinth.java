package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.GraphCustom;

/**
 * Representa o labirinto principal do jogo.
 * O labirinto é composto por salas (rooms) e corredores (corridors)
 * que conectam essas salas.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Labyrinth {
    
    private String name;
    private String description;
    private ArrayListCustom<Room> rooms;
    private ArrayListCustom<Corridor> corridors;
    private GraphCustom<Room> roomGraph;
    private Room entrance;
    private Room exit;
    
    /**
     * Constrói um labirinto vazio.
     */
    public Labyrinth() {
        this.rooms = new ArrayListCustom<>();
        this.corridors = new ArrayListCustom<>();
        this.roomGraph = new GraphCustom<>();
    }
    
    /**
     * Constrói um labirinto com nome e descrição.
     * 
     * @param name o nome do labirinto
     * @param description a descrição do labirinto
     */
    public Labyrinth(String name, String description) {
        this();
        this.name = name;
        this.description = description;
    }
    
    /**
     * Retorna o nome do labirinto.
     * 
     * @return o nome do labirinto
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome do labirinto.
     * 
     * @param name o nome do labirinto
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição do labirinto.
     * 
     * @return a descrição do labirinto
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição do labirinto.
     * 
     * @param description a descrição do labirinto
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna a lista de salas do labirinto.
     * 
     * @return a lista de salas
     */
    public ArrayListCustom<Room> getRooms() {
        return rooms;
    }
    
    /**
     * Retorna a lista de corredores do labirinto.
     * 
     * @return a lista de corredores
     */
    public ArrayListCustom<Corridor> getCorridors() {
        return corridors;
    }
    
    /**
     * Retorna o grafo de salas do labirinto.
     * 
     * @return o grafo de salas
     */
    public GraphCustom<Room> getRoomGraph() {
        return roomGraph;
    }
    
    /**
     * Retorna a sala de entrada do labirinto.
     * 
     * @return a sala de entrada
     */
    public Room getEntrance() {
        return entrance;
    }
    
    /**
     * Define a sala de entrada do labirinto.
     * 
     * @param entrance a sala de entrada
     */
    public void setEntrance(Room entrance) {
        this.entrance = entrance;
    }
    
    /**
     * Retorna a sala de saída do labirinto.
     * 
     * @return a sala de saída
     */
    public Room getExit() {
        return exit;
    }
    
    /**
     * Define a sala de saída do labirinto.
     * 
     * @param exit a sala de saída
     */
    public void setExit(Room exit) {
        this.exit = exit;
    }
    
    /**
     * Adiciona uma sala ao labirinto.
     * 
     * @param room a sala a ser adicionada
     */
    public void addRoom(Room room) {
        if (room != null && !rooms.contains(room)) {
            rooms.add(room);
            roomGraph.addVertex(room);
        }
    }
    
    /**
     * Adiciona um corredor ao labirinto.
     * 
     * @param corridor o corredor a ser adicionado
     */
    public void addCorridor(Corridor corridor) {
        if (corridor != null && !corridors.contains(corridor)) {
            corridors.add(corridor);
            Room fromRoom = corridor.getFromRoom();
            Room toRoom = corridor.getToRoom();
            
            if (fromRoom != null && toRoom != null) {
                int fromIndex = findRoomIndex(fromRoom);
                int toIndex = findRoomIndex(toRoom);
                
                if (fromIndex >= 0 && toIndex >= 0) {
                    roomGraph.addEdge(fromIndex, toIndex, corridor.getWeight());
                }
            }
        }
    }
    
    /**
     * Encontra o índice de uma sala no grafo.
     * 
     * @param room a sala a procurar
     * @return o índice da sala, ou -1 se não encontrada
     */
    private int findRoomIndex(Room room) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i) == room) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Busca uma sala pelo ID.
     * 
     * @param roomId o ID da sala
     * @return a sala encontrada, ou null se não encontrada
     */
    public Room findRoomById(int roomId) {
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            if (room != null && room.getId() == roomId) {
                return room;
            }
        }
        return null;
    }
    
    /**
     * Busca um corredor pelo ID.
     * 
     * @param corridorId o ID do corredor
     * @return o corredor encontrado, ou null se não encontrado
     */
    public Corridor findCorridorById(int corridorId) {
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            if (corridor != null && corridor.getId() == corridorId) {
                return corridor;
            }
        }
        return null;
    }
    
    /**
     * Retorna o número de salas no labirinto.
     * 
     * @return o número de salas
     */
    public int getRoomCount() {
        return rooms.size();
    }
    
    /**
     * Retorna o número de corredores no labirinto.
     * 
     * @return o número de corredores
     */
    public int getCorridorCount() {
        return corridors.size();
    }
}

