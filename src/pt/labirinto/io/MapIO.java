package pt.labirinto.io;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;
import pt.labirinto.structures.Graph;

/**
 * Gerencia a leitura e escrita de mapas de labirintos em formato JSON.
 * Responsável por carregar labirintos de ficheiros JSON, validar a estrutura
 * e construir o grafo do labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class MapIO {
    
    private FileManager fileManager;
    private ArrayListCustom<String> validationErrors;
    
    /**
     * Constrói um gerenciador de I/O de mapas.
     */
    public MapIO() {
        this.fileManager = new FileManager();
        this.validationErrors = new ArrayListCustom<>();
    }
    
    /**
     * Carrega um labirinto de um ficheiro JSON.
     * 
     * @param filePath o caminho do ficheiro JSON
     * @return o labirinto carregado, ou null se houver erro
     * @throws MapLoadException se houver erro ao carregar ou validar o mapa
     */
    public Labyrinth loadLabyrinth(String filePath) throws MapLoadException {
        validationErrors.clear();
        
        if (!fileManager.fileExists(filePath)) {
            throw new MapLoadException("Ficheiro não encontrado: " + filePath);
        }
        
        String jsonContent = fileManager.readFile(filePath);
        if (jsonContent == null || jsonContent.trim().isEmpty()) {
            throw new MapLoadException("Ficheiro vazio ou erro ao ler: " + filePath);
        }
        
        JSONParser parser = new JSONParser(jsonContent);
        HashMapCustom<String, Object> mapData = parser.parseObject();
        
        if (mapData.isEmpty()) {
            throw new MapLoadException("JSON inválido ou vazio");
        }
        
        Labyrinth labyrinth = new Labyrinth();
        
        // Carregar informações básicas
        String name = getString(mapData, "name", "");
        String description = getString(mapData, "description", "");
        labyrinth.setName(name);
        labyrinth.setDescription(description);
        
        // Carregar salas
        Object roomsObj = mapData.get("rooms");
        if (roomsObj == null) {
            validationErrors.add("Campo 'rooms' não encontrado");
        } else if (roomsObj instanceof ArrayListCustom) {
            @SuppressWarnings("unchecked")
            ArrayListCustom<Object> roomsArray = (ArrayListCustom<Object>) roomsObj;
            loadRooms(labyrinth, roomsArray);
        }
        
        // Carregar corredores
        Object corridorsObj = mapData.get("corridors");
        if (corridorsObj == null) {
            validationErrors.add("Campo 'corridors' não encontrado");
        } else if (corridorsObj instanceof ArrayListCustom) {
            @SuppressWarnings("unchecked")
            ArrayListCustom<Object> corridorsArray = (ArrayListCustom<Object>) corridorsObj;
            loadCorridors(labyrinth, corridorsArray);
        }
        
        // Definir entrada e saída
        int entranceId = getInt(mapData, "entrance", -1);
        int exitId = getInt(mapData, "exit", -1);
        int centerId = getInt(mapData, "center", -1);
        
        if (entranceId >= 0) {
            Room entrance = labyrinth.findRoomById(entranceId);
            if (entrance != null) {
                labyrinth.setEntrance(entrance);
                entrance.setType(RoomType.ENTRY);
            } else {
                validationErrors.add("Sala de entrada (ID: " + entranceId + ") não encontrada");
            }
        }
        
        if (exitId >= 0) {
            Room exit = labyrinth.findRoomById(exitId);
            if (exit != null) {
                labyrinth.setExit(exit);
            } else {
                validationErrors.add("Sala de saída (ID: " + exitId + ") não encontrada");
            }
        }
        
        if (centerId >= 0) {
            Room center = labyrinth.findRoomById(centerId);
            if (center != null) {
                center.setType(RoomType.CENTER);
            } else {
                validationErrors.add("Sala central (ID: " + centerId + ") não encontrada");
            }
        }
        
        // Validar o labirinto completo
        validateLabyrinth(labyrinth);
        
        if (!validationErrors.isEmpty()) {
            StringBuilder errorMsg = new StringBuilder("Erros de validação:\n");
            for (int i = 0; i < validationErrors.size(); i++) {
                errorMsg.append("  - ").append(validationErrors.get(i)).append("\n");
            }
            throw new MapLoadException(errorMsg.toString());
        }
        
        return labyrinth;
    }
    
    /**
     * Carrega as salas do JSON.
     */
    @SuppressWarnings("unchecked")
    private void loadRooms(Labyrinth labyrinth, ArrayListCustom<Object> roomsArray) {
        HashMapCustom<Integer, Room> roomMap = new HashMapCustom<>();
        
        for (int i = 0; i < roomsArray.size(); i++) {
            Object roomObj = roomsArray.get(i);
            if (roomObj instanceof HashMapCustom) {
                HashMapCustom<String, Object> roomData = (HashMapCustom<String, Object>) roomObj;
                
                int id = getInt(roomData, "id", -1);
                if (id < 0) {
                    validationErrors.add("Sala sem ID válido na posição " + i);
                    continue;
                }
                
                if (roomMap.containsKey(id)) {
                    validationErrors.add("Sala duplicada com ID: " + id);
                    continue;
                }
                
                String name = getString(roomData, "name", "Sala " + id);
                String description = getString(roomData, "description", "");
                String typeStr = getString(roomData, "type", "NORMAL");
                
                RoomType type = parseRoomType(typeStr);
                Room room = new Room(id, name, description, type);
                
                // Carregar propriedades adicionais
                boolean locked = getBoolean(roomData, "locked", false);
                room.setLocked(locked);
                if (locked) {
                    String lockKey = getString(roomData, "lockKey", null);
                    room.setLockKey(lockKey);
                }
                
                // Carregar puzzle se existir
                Object puzzleObj = roomData.get("puzzle");
                if (puzzleObj instanceof HashMapCustom) {
                    Puzzle puzzle = loadPuzzle((HashMapCustom<String, Object>) puzzleObj);
                    room.setPuzzle(puzzle);
                }
                
                // Carregar alavanca se existir
                Object leverObj = roomData.get("lever");
                if (leverObj instanceof HashMapCustom) {
                    Lever lever = loadLever((HashMapCustom<String, Object>) leverObj);
                    room.setLever(lever);
                }
                
                roomMap.put(id, room);
                labyrinth.addRoom(room);
            }
        }
    }
    
    /**
     * Carrega os corredores do JSON.
     */
    @SuppressWarnings("unchecked")
    private void loadCorridors(Labyrinth labyrinth, ArrayListCustom<Object> corridorsArray) {
        HashMapCustom<Integer, Corridor> corridorMap = new HashMapCustom<>();
        
        for (int i = 0; i < corridorsArray.size(); i++) {
            Object corridorObj = corridorsArray.get(i);
            if (corridorObj instanceof HashMapCustom) {
                HashMapCustom<String, Object> corridorData = (HashMapCustom<String, Object>) corridorObj;
                
                int id = getInt(corridorData, "id", -1);
                if (id < 0) {
                    validationErrors.add("Corredor sem ID válido na posição " + i);
                    continue;
                }
                
                if (corridorMap.containsKey(id)) {
                    validationErrors.add("Corredor duplicado com ID: " + id);
                    continue;
                }
                
                int fromId = getInt(corridorData, "from", -1);
                int toId = getInt(corridorData, "to", -1);
                String direction = getString(corridorData, "direction", "");
                boolean bidirectional = getBoolean(corridorData, "bidirectional", true);
                int weight = getInt(corridorData, "weight", 1);
                
                Room fromRoom = labyrinth.findRoomById(fromId);
                Room toRoom = labyrinth.findRoomById(toId);
                
                if (fromRoom == null) {
                    validationErrors.add("Corredor " + id + ": sala de origem (ID: " + fromId + ") não encontrada");
                    continue;
                }
                
                if (toRoom == null) {
                    validationErrors.add("Corredor " + id + ": sala de destino (ID: " + toId + ") não encontrada");
                    continue;
                }
                
                Corridor corridor = new Corridor(id, fromRoom, toRoom, direction);
                corridor.setBidirectional(bidirectional);
                corridor.setWeight(weight);
                
                // Carregar eventos
                Object eventsObj = corridorData.get("events");
                if (eventsObj instanceof ArrayListCustom) {
                    loadEvents(corridor, (ArrayListCustom<Object>) eventsObj);
                }
                
                corridorMap.put(id, corridor);
                labyrinth.addCorridor(corridor);
            }
        }
    }
    
    /**
     * Carrega eventos de um corredor.
     */
    @SuppressWarnings("unchecked")
    private void loadEvents(Corridor corridor, ArrayListCustom<Object> eventsArray) {
        for (int i = 0; i < eventsArray.size(); i++) {
            Object eventObj = eventsArray.get(i);
            if (eventObj instanceof HashMapCustom) {
                HashMapCustom<String, Object> eventData = (HashMapCustom<String, Object>) eventObj;
                
                int id = getInt(eventData, "id", i);
                String typeStr = getString(eventData, "type", "CUSTOM");
                String name = getString(eventData, "name", "Evento " + id);
                
                EventType type = parseEventType(typeStr);
                Event event = new Event(id, type, name);
                
                String description = getString(eventData, "description", "");
                event.setDescription(description);
                
                int maxTriggers = getInt(eventData, "maxTriggers", -1);
                event.setMaxTriggers(maxTriggers);
                
                // Carregar parâmetros
                Object paramsObj = eventData.get("parameters");
                if (paramsObj instanceof HashMapCustom) {
                    HashMapCustom<String, Object> params = (HashMapCustom<String, Object>) paramsObj;
                    // Copiar parâmetros
                    // Implementação simplificada
                }
                
                corridor.addEvent(event);
            }
        }
    }
    
    /**
     * Carrega um puzzle do JSON.
     */
    private Puzzle loadPuzzle(HashMapCustom<String, Object> puzzleData) {
        int id = getInt(puzzleData, "id", 0);
        String name = getString(puzzleData, "name", "");
        String description = getString(puzzleData, "description", "");
        String question = getString(puzzleData, "question", "");
        String solution = getString(puzzleData, "solution", "");
        int rewardPoints = getInt(puzzleData, "rewardPoints", 0);
        String hint = getString(puzzleData, "hint", "");
        
        Puzzle puzzle = new Puzzle(id, name, description);
        puzzle.setQuestion(question);
        puzzle.setSolution(solution);
        puzzle.setRewardPoints(rewardPoints);
        puzzle.setHint(hint);
        
        return puzzle;
    }
    
    /**
     * Carrega uma alavanca do JSON.
     */
    private Lever loadLever(HashMapCustom<String, Object> leverData) {
        int id = getInt(leverData, "id", 0);
        String name = getString(leverData, "name", "");
        String description = getString(leverData, "description", "");
        boolean activated = getBoolean(leverData, "activated", false);
        String activationEffect = getString(leverData, "activationEffect", "");
        String deactivationEffect = getString(leverData, "deactivationEffect", "");
        int requiredItemId = getInt(leverData, "requiredItemId", -1);
        
        Lever lever = new Lever(id, name, description);
        lever.setActivated(activated);
        lever.setActivationEffect(activationEffect);
        lever.setDeactivationEffect(deactivationEffect);
        lever.setRequiredItemId(requiredItemId);
        
        return lever;
    }
    
    /**
     * Valida o labirinto completo.
     */
    private void validateLabyrinth(Labyrinth labyrinth) {
        // Validar que existe pelo menos uma sala
        if (labyrinth.getRoomCount() == 0) {
            validationErrors.add("Labirinto não possui salas");
        }
        
        // Validar que existe entrada
        if (labyrinth.getEntrance() == null) {
            validationErrors.add("Labirinto não possui sala de entrada definida");
        }
        
        // Validar que existe saída
        if (labyrinth.getExit() == null) {
            validationErrors.add("Labirinto não possui sala de saída definida");
        }
        
        // Validar que todas as salas referenciadas em corredores existem
        // (já validado durante o carregamento)
        
        // Validar que não há IDs duplicados
        // (já validado durante o carregamento)
    }
    
    /**
     * Salva um labirinto em um ficheiro JSON.
     * 
     * @param labyrinth o labirinto a ser salvo
     * @param filePath o caminho do ficheiro
     * @return true se o salvamento foi bem-sucedido
     */
    public boolean saveLabyrinth(Labyrinth labyrinth, String filePath) {
        if (labyrinth == null) {
            return false;
        }
        
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"name\": \"").append(escapeJSON(labyrinth.getName())).append("\",\n");
        json.append("  \"description\": \"").append(escapeJSON(labyrinth.getDescription())).append("\",\n");
        
        if (labyrinth.getEntrance() != null) {
            json.append("  \"entrance\": ").append(labyrinth.getEntrance().getId()).append(",\n");
        }
        if (labyrinth.getExit() != null) {
            json.append("  \"exit\": ").append(labyrinth.getExit().getId()).append(",\n");
        }
        
        // Salvar salas
        json.append("  \"rooms\": [\n");
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            json.append("    ").append(roomToJSON(room));
            if (i < rooms.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("  ],\n");
        
        // Salvar corredores
        json.append("  \"corridors\": [\n");
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            json.append("    ").append(corridorToJSON(corridor));
            if (i < corridors.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("  ]\n");
        json.append("}\n");
        
        return fileManager.writeFile(filePath, json.toString());
    }
    
    /**
     * Converte uma sala para JSON.
     */
    private String roomToJSON(Room room) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("      \"id\": ").append(room.getId()).append(",\n");
        json.append("      \"name\": \"").append(escapeJSON(room.getName())).append("\",\n");
        json.append("      \"description\": \"").append(escapeJSON(room.getDescription())).append("\",\n");
        json.append("      \"type\": \"").append(room.getType().name()).append("\",\n");
        json.append("      \"locked\": ").append(room.isLocked()).append("\n");
        
        if (room.hasPuzzle()) {
            json.append(",\n      \"puzzle\": ").append(puzzleToJSON(room.getPuzzle()));
        }
        if (room.hasLever()) {
            json.append(",\n      \"lever\": ").append(leverToJSON(room.getLever()));
        }
        
        json.append("\n    }");
        return json.toString();
    }
    
    /**
     * Converte um corredor para JSON.
     */
    private String corridorToJSON(Corridor corridor) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("      \"id\": ").append(corridor.getId()).append(",\n");
        json.append("      \"from\": ").append(corridor.getFromRoom().getId()).append(",\n");
        json.append("      \"to\": ").append(corridor.getToRoom().getId()).append(",\n");
        json.append("      \"direction\": \"").append(escapeJSON(corridor.getDirection())).append("\",\n");
        json.append("      \"bidirectional\": ").append(corridor.isBidirectional()).append(",\n");
        json.append("      \"weight\": ").append(corridor.getWeight());
        
        if (corridor.hasEvents()) {
            json.append(",\n      \"events\": [\n");
            ArrayListCustom<Event> events = corridor.getEvents();
            for (int i = 0; i < events.size(); i++) {
                json.append("        ").append(eventToJSON(events.get(i)));
                if (i < events.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
            json.append("      ]");
        }
        
        json.append("\n    }");
        return json.toString();
    }
    
    /**
     * Converte um evento para JSON.
     */
    private String eventToJSON(Event event) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("          \"id\": ").append(event.getId()).append(",\n");
        json.append("          \"type\": \"").append(event.getType().name()).append("\",\n");
        json.append("          \"name\": \"").append(escapeJSON(event.getName())).append("\",\n");
        json.append("          \"description\": \"").append(escapeJSON(event.getDescription())).append("\",\n");
        json.append("          \"maxTriggers\": ").append(event.getMaxTriggers()).append("\n");
        json.append("        }");
        return json.toString();
    }
    
    /**
     * Converte um puzzle para JSON.
     */
    private String puzzleToJSON(Puzzle puzzle) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("        \"id\": ").append(puzzle.getId()).append(",\n");
        json.append("        \"name\": \"").append(escapeJSON(puzzle.getName())).append("\",\n");
        json.append("        \"description\": \"").append(escapeJSON(puzzle.getDescription())).append("\",\n");
        json.append("        \"question\": \"").append(escapeJSON(puzzle.getQuestion())).append("\",\n");
        json.append("        \"solution\": \"").append(escapeJSON(puzzle.getSolution())).append("\",\n");
        json.append("        \"rewardPoints\": ").append(puzzle.getRewardPoints()).append(",\n");
        json.append("        \"hint\": \"").append(escapeJSON(puzzle.getHint())).append("\"\n");
        json.append("      }");
        return json.toString();
    }
    
    /**
     * Converte uma alavanca para JSON.
     */
    private String leverToJSON(Lever lever) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("        \"id\": ").append(lever.getId()).append(",\n");
        json.append("        \"name\": \"").append(escapeJSON(lever.getName())).append("\",\n");
        json.append("        \"description\": \"").append(escapeJSON(lever.getDescription())).append("\",\n");
        json.append("        \"activated\": ").append(lever.isActivated()).append(",\n");
        json.append("        \"activationEffect\": \"").append(escapeJSON(lever.getActivationEffect())).append("\",\n");
        json.append("        \"deactivationEffect\": \"").append(escapeJSON(lever.getDeactivationEffect())).append("\",\n");
        json.append("        \"requiredItemId\": ").append(lever.getRequiredItemId()).append("\n");
        json.append("      }");
        return json.toString();
    }
    
    /**
     * Escapa caracteres especiais em JSON.
     */
    private String escapeJSON(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
    
    /**
     * Retorna os erros de validação.
     * 
     * @return lista de erros de validação
     */
    public ArrayListCustom<String> getValidationErrors() {
        return validationErrors;
    }
    
    // Métodos auxiliares para parsing
    private String getString(HashMapCustom<String, Object> map, String key, String defaultValue) {
        Object value = map.get(key);
        return value != null ? value.toString() : defaultValue;
    }
    
    private int getInt(HashMapCustom<String, Object> map, String key, int defaultValue) {
        Object value = map.get(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }
    
    private boolean getBoolean(HashMapCustom<String, Object> map, String key, boolean defaultValue) {
        Object value = map.get(key);
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        return defaultValue;
    }
    
    private RoomType parseRoomType(String typeStr) {
        try {
            return RoomType.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return RoomType.NORMAL;
        }
    }
    
    private EventType parseEventType(String typeStr) {
        try {
            return EventType.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return EventType.CUSTOM;
        }
    }
    
    /**
     * Exceção lançada quando há erro ao carregar um mapa.
     */
    public static class MapLoadException extends Exception {
        public MapLoadException(String message) {
            super(message);
        }
    }
}
