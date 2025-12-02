package pt.labirinto.structures;

import pt.labirinto.model.Room;

/**
 * Representação especializada do labirinto como grafo.
 * Esta classe usa GraphCustom internamente para representar o labirinto,
 * onde os nós (nodes) são salas (rooms) e as arestas (edges) são corredores (corridors).
 * 
 * Esta é uma camada de abstração sobre GraphCustom que facilita
 * o uso específico para o domínio do labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Graph {
    
    private GraphCustom<Room> graph;
    private HashMapCustom<Integer, Integer> roomIdToIndex;
    private HashMapCustom<Integer, Integer> indexToRoomId;
    private int nextIndex;
    
    /**
     * Constrói um grafo vazio para representar o labirinto.
     */
    public Graph() {
        this.graph = new GraphCustom<>();
        this.roomIdToIndex = new HashMapCustom<>();
        this.indexToRoomId = new HashMapCustom<>();
        this.nextIndex = 0;
    }
    
    /**
     * Adiciona uma sala (room) ao grafo do labirinto.
     * Complexidade: O(1) amortizado
     * 
     * @param room a sala a ser adicionada
     * @return o índice interno do vértice criado
     */
    public int addRoom(Room room) {
        int index = graph.addVertex(room);
        int roomId = room.getId();
        roomIdToIndex.put(roomId, index);
        indexToRoomId.put(index, roomId);
        nextIndex++;
        return index;
    }
    
    /**
     * Adiciona um corredor (edge) conectando duas salas.
     * Complexidade: O(1) amortizado
     * 
     * @param fromRoomId o ID da sala de origem
     * @param toRoomId o ID da sala de destino
     * @param weight o peso do corredor (pode representar distância, dificuldade, etc.)
     * @return true se o corredor foi adicionado com sucesso
     */
    public boolean addCorridor(int fromRoomId, int toRoomId, int weight) {
        Integer fromIndex = roomIdToIndex.get(fromRoomId);
        Integer toIndex = roomIdToIndex.get(toRoomId);
        
        if (fromIndex == null || toIndex == null) {
            return false;
        }
        
        graph.addEdge(fromIndex, toIndex, weight);
        return true;
    }
    
    /**
     * Adiciona um corredor não ponderado conectando duas salas.
     * Complexidade: O(1) amortizado
     * 
     * @param fromRoomId o ID da sala de origem
     * @param toRoomId o ID da sala de destino
     * @return true se o corredor foi adicionado com sucesso
     */
    public boolean addCorridor(int fromRoomId, int toRoomId) {
        return addCorridor(fromRoomId, toRoomId, 1);
    }
    
    /**
     * Remove um corredor entre duas salas.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param fromRoomId o ID da sala de origem
     * @param toRoomId o ID da sala de destino
     * @return true se o corredor foi removido
     */
    public boolean removeCorridor(int fromRoomId, int toRoomId) {
        Integer fromIndex = roomIdToIndex.get(fromRoomId);
        Integer toIndex = roomIdToIndex.get(toRoomId);
        
        if (fromIndex == null || toIndex == null) {
            return false;
        }
        
        return graph.removeEdge(fromIndex, toIndex);
    }
    
    /**
     * Retorna a sala associada a um ID.
     * Complexidade: O(1) amortizado
     * 
     * @param roomId o ID da sala
     * @return a sala, ou null se não encontrada
     */
    public Room getRoom(int roomId) {
        Integer index = roomIdToIndex.get(roomId);
        if (index == null) {
            return null;
        }
        return graph.getVertexData(index);
    }
    
    /**
     * Retorna as salas adjacentes (conectadas por corredores) a uma sala.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param roomId o ID da sala
     * @return uma lista com as salas adjacentes
     */
    public ArrayListCustom<Room> getAdjacentRooms(int roomId) {
        ArrayListCustom<Room> adjacentRooms = new ArrayListCustom<>();
        Integer index = roomIdToIndex.get(roomId);
        
        if (index == null) {
            return adjacentRooms;
        }
        
        ArrayListCustom<Integer> adjacentIndices = graph.getAdjacentVertices(index);
        for (int i = 0; i < adjacentIndices.size(); i++) {
            int adjIndex = adjacentIndices.get(i);
            Integer adjRoomId = indexToRoomId.get(adjIndex);
            if (adjRoomId != null) {
                Room room = graph.getVertexData(adjIndex);
                if (room != null) {
                    adjacentRooms.add(room);
                }
            }
        }
        
        return adjacentRooms;
    }
    
    /**
     * Verifica se existe um corredor entre duas salas.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param fromRoomId o ID da sala de origem
     * @param toRoomId o ID da sala de destino
     * @return true se existe um corredor entre as salas
     */
    public boolean hasCorridor(int fromRoomId, int toRoomId) {
        Integer fromIndex = roomIdToIndex.get(fromRoomId);
        Integer toIndex = roomIdToIndex.get(toRoomId);
        
        if (fromIndex == null || toIndex == null) {
            return false;
        }
        
        return graph.hasEdge(fromIndex, toIndex);
    }
    
    /**
     * Retorna o peso de um corredor entre duas salas.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param fromRoomId o ID da sala de origem
     * @param toRoomId o ID da sala de destino
     * @return o peso do corredor, ou -1 se não existe
     */
    public int getCorridorWeight(int fromRoomId, int toRoomId) {
        Integer fromIndex = roomIdToIndex.get(fromRoomId);
        Integer toIndex = roomIdToIndex.get(toRoomId);
        
        if (fromIndex == null || toIndex == null) {
            return -1;
        }
        
        return graph.getEdgeWeight(fromIndex, toIndex);
    }
    
    /**
     * Retorna o número de salas no labirinto.
     * Complexidade: O(1)
     * 
     * @return o número de salas
     */
    public int getRoomCount() {
        return graph.getVertexCount();
    }
    
    /**
     * Retorna o número de corredores no labirinto.
     * Complexidade: O(1)
     * 
     * @return o número de corredores
     */
    public int getCorridorCount() {
        return graph.getEdgeCount();
    }
    
    /**
     * Retorna o grau (número de corredores) de uma sala.
     * Complexidade: O(1)
     * 
     * @param roomId o ID da sala
     * @return o grau da sala, ou -1 se a sala não existe
     */
    public int getRoomDegree(int roomId) {
        Integer index = roomIdToIndex.get(roomId);
        if (index == null) {
            return -1;
        }
        return graph.getDegree(index);
    }
    
    /**
     * Retorna todas as salas do labirinto.
     * Complexidade: O(V) onde V é o número de vértices
     * 
     * @return uma lista com todas as salas
     */
    public ArrayListCustom<Room> getAllRooms() {
        ArrayListCustom<Room> rooms = new ArrayListCustom<>();
        int vertexCount = graph.getVertexCount();
        
        for (int i = 0; i < vertexCount; i++) {
            Room room = graph.getVertexData(i);
            if (room != null) {
                rooms.add(room);
            }
        }
        
        return rooms;
    }
    
    /**
     * Remove todas as salas e corredores do labirinto.
     * Complexidade: O(V + E) onde V é o número de vértices e E o número de arestas
     */
    public void clear() {
        graph.clear();
        roomIdToIndex.clear();
        indexToRoomId.clear();
        nextIndex = 0;
    }
    
    /**
     * Retorna o grafo interno (para uso avançado).
     * 
     * @return o grafo interno
     */
    public GraphCustom<Room> getInternalGraph() {
        return graph;
    }
}

