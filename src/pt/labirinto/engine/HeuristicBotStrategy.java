package pt.labirinto.engine;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.QueueCustom;
import pt.labirinto.structures.HashMapCustom;
import pt.labirinto.structures.Graph;

/**
 * Estratégia de bot heurística que usa BFS para encontrar o caminho mais curto até o centro.
 * O bot sempre tenta se aproximar da sala central do labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class HeuristicBotStrategy implements BotStrategy {
    
    /**
     * Escolhe a sala que está mais próxima do centro usando BFS.
     */
    @Override
    public Room chooseNextRoom(BotPlayer bot, Room currentRoom, ArrayListCustom<Room> availableRooms, Labyrinth labyrinth) {
        if (availableRooms == null || availableRooms.isEmpty() || currentRoom == null) {
            return null;
        }
        
        Room center = findCenterRoom(labyrinth);
        if (center == null) {
            // Se não há centro, escolhe aleatoriamente
            int randomIndex = (int) (Math.random() * availableRooms.size());
            return availableRooms.get(randomIndex);
        }
        
        // Encontrar o caminho mais curto até o centro usando BFS
        HashMapCustom<Integer, Integer> distances = bfsDistances(labyrinth, currentRoom);
        int centerId = center.getId();
        Integer centerDistance = distances.get(centerId);
        
        if (centerDistance == null) {
            // Centro não alcançável, escolhe aleatoriamente
            int randomIndex = (int) (Math.random() * availableRooms.size());
            return availableRooms.get(randomIndex);
        }
        
        // Escolher a sala disponível que está mais próxima do centro
        Room bestRoom = null;
        int bestDistance = Integer.MAX_VALUE;
        
        for (int i = 0; i < availableRooms.size(); i++) {
            Room room = availableRooms.get(i);
            Integer distance = distances.get(room.getId());
            if (distance != null && distance < bestDistance) {
                bestDistance = distance;
                bestRoom = room;
            }
        }
        
        // Se não encontrou melhor, escolhe a primeira disponível
        return bestRoom != null ? bestRoom : availableRooms.get(0);
    }
    
    /**
     * Calcula distâncias de uma sala até todas as outras usando BFS.
     */
    private HashMapCustom<Integer, Integer> bfsDistances(Labyrinth labyrinth, Room start) {
        HashMapCustom<Integer, Integer> distances = new HashMapCustom<>();
        QueueCustom<Room> queue = new QueueCustom<>();
        HashMapCustom<Integer, Boolean> visited = new HashMapCustom<>();
        
        queue.enqueue(start);
        distances.put(start.getId(), 0);
        visited.put(start.getId(), true);
        
        while (!queue.isEmpty()) {
            Room current = queue.dequeue();
            int currentDist = distances.get(current.getId());
            
            // Obter salas adjacentes
            ArrayListCustom<Room> adjacent = getAdjacentRooms(labyrinth, current);
            
            for (int i = 0; i < adjacent.size(); i++) {
                Room neighbor = adjacent.get(i);
                Integer neighborId = neighbor.getId();
                
                if (!visited.containsKey(neighborId) || !visited.get(neighborId)) {
                    visited.put(neighborId, true);
                    distances.put(neighborId, currentDist + 1);
                    queue.enqueue(neighbor);
                }
            }
        }
        
        return distances;
    }
    
    /**
     * Obtém as salas adjacentes a uma sala através dos corredores.
     */
    private ArrayListCustom<Room> getAdjacentRooms(Labyrinth labyrinth, Room room) {
        ArrayListCustom<Room> adjacent = new ArrayListCustom<>();
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            if (corridor.isBlocked()) {
                continue;
            }
            
            if (corridor.getFromRoom().getId() == room.getId()) {
                adjacent.add(corridor.getToRoom());
            } else if (corridor.isBidirectional() && corridor.getToRoom().getId() == room.getId()) {
                adjacent.add(corridor.getFromRoom());
            }
        }
        
        return adjacent;
    }
    
    /**
     * Encontra a sala central do labirinto.
     */
    private Room findCenterRoom(Labyrinth labyrinth) {
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            if (room.getType() == RoomType.CENTER) {
                return room;
            }
        }
        return null;
    }
    
    /**
     * Sempre coleta itens (podem ser úteis).
     */
    @Override
    public boolean shouldCollectItem(BotPlayer bot, Item item, Room currentRoom) {
        return true;
    }
    
    /**
     * Usa itens se necessário (ex: chaves para abrir portas).
     */
    @Override
    public boolean shouldUseItem(BotPlayer bot, Item item, Room currentRoom) {
        // Se a sala está trancada e o item é uma chave, usa
        if (currentRoom.isLocked() && item.getType() == Item.ItemType.KEY) {
            return true;
        }
        return false;
    }
    
    /**
     * Tenta resolver puzzles (pode dar pontos).
     */
    @Override
    public String attemptPuzzle(BotPlayer bot, Puzzle puzzle, Room currentRoom) {
        // Estratégia simples: tenta algumas respostas comuns
        // Em uma implementação real, poderia ter um banco de respostas
        if (puzzle != null && puzzle.getQuestion() != null) {
            String question = puzzle.getQuestion().toLowerCase();
            if (question.contains("capital")) {
                return "Lisboa";
            } else if (question.contains("soma") || question.contains("+")) {
                // Tentar extrair números e somar
                return "42"; // Resposta genérica
            }
        }
        return null; // Não tenta se não souber
    }
    
    /**
     * Ativa alavancas (podem abrir caminhos).
     */
    @Override
    public boolean shouldActivateLever(BotPlayer bot, Lever lever, Room currentRoom) {
        return true; // Sempre ativa alavancas
    }
}

