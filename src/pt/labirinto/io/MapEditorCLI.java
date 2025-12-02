package pt.labirinto.io;

import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Ferramenta CLI completa para edição de mapas de labirintos.
 * Permite criar salas, corredores, definir eventos, entradas e sala central,
 * e salvar o mapa em formato JSON.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class MapEditorCLI {
    
    private Labyrinth labyrinth;
    private BufferedReader reader;
    private MapIO mapIO;
    private int nextRoomId;
    private int nextCorridorId;
    private int nextEventId;
    
    /**
     * Constrói o editor CLI.
     */
    public MapEditorCLI() {
        this.labyrinth = new Labyrinth();
        this.reader = new BufferedReader(new InputStreamReader(System.in));
        this.mapIO = new MapIO();
        this.nextRoomId = 1;
        this.nextCorridorId = 1;
        this.nextEventId = 1;
    }
    
    /**
     * Inicia o editor CLI.
     */
    public void start() {
        System.out.println("=== Editor de Mapas - Labirinto da Glória ===\n");
        
        // Definir nome e descrição do labirinto
        System.out.print("Nome do labirinto: ");
        String name = readLine();
        labyrinth.setName(name);
        
        System.out.print("Descrição do labirinto: ");
        String description = readLine();
        labyrinth.setDescription(description);
        
        boolean running = true;
        while (running) {
            showMenu();
            String choice = readLine().trim().toLowerCase();
            
            switch (choice) {
                case "1":
                    createRoom();
                    break;
                case "2":
                    createCorridor();
                    break;
                case "3":
                    addEventToCorridor();
                    break;
                case "4":
                    setEntrance();
                    break;
                case "5":
                    setExit();
                    break;
                case "6":
                    setCenter();
                    break;
                case "7":
                    listRooms();
                    break;
                case "8":
                    listCorridors();
                    break;
                case "9":
                    saveMap();
                    break;
                case "10":
                    loadMap();
                    break;
                case "0":
                case "sair":
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        System.out.println("\nAdeus!");
    }
    
    /**
     * Mostra o menu principal.
     */
    private void showMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Criar sala");
        System.out.println("2. Criar corredor");
        System.out.println("3. Adicionar evento a corredor");
        System.out.println("4. Definir sala de entrada");
        System.out.println("5. Definir sala de saída");
        System.out.println("6. Definir sala central");
        System.out.println("7. Listar salas");
        System.out.println("8. Listar corredores");
        System.out.println("9. Salvar mapa");
        System.out.println("10. Carregar mapa");
        System.out.println("0. Sair");
        System.out.print("\nEscolha uma opção: ");
    }
    
    /**
     * Cria uma nova sala.
     */
    private void createRoom() {
        System.out.println("\n--- Criar Sala ---");
        
        System.out.print("Nome da sala: ");
        String name = readLine();
        
        System.out.print("Descrição: ");
        String description = readLine();
        
        System.out.println("Tipo da sala:");
        System.out.println("1. ENTRY (Entrada)");
        System.out.println("2. NORMAL (Normal)");
        System.out.println("3. LEVER (Alavanca)");
        System.out.println("4. PUZZLE (Puzzle)");
        System.out.println("5. CENTER (Centro)");
        System.out.print("Escolha (1-5): ");
        
        RoomType type = RoomType.NORMAL;
        String typeChoice = readLine().trim();
        switch (typeChoice) {
            case "1": type = RoomType.ENTRY; break;
            case "2": type = RoomType.NORMAL; break;
            case "3": type = RoomType.LEVER; break;
            case "4": type = RoomType.PUZZLE; break;
            case "5": type = RoomType.CENTER; break;
        }
        
        Room room = new Room(nextRoomId++, name, description, type);
        
        System.out.print("Sala trancada? (s/n): ");
        if (readLine().trim().toLowerCase().equals("s")) {
            room.setLocked(true);
            System.out.print("Chave necessária: ");
            room.setLockKey(readLine());
        }
        
        // Adicionar puzzle se tipo for PUZZLE
        if (type == RoomType.PUZZLE) {
            System.out.print("Adicionar puzzle? (s/n): ");
            if (readLine().trim().toLowerCase().equals("s")) {
                Puzzle puzzle = createPuzzle();
                room.setPuzzle(puzzle);
            }
        }
        
        // Adicionar alavanca se tipo for LEVER
        if (type == RoomType.LEVER) {
            System.out.print("Adicionar alavanca? (s/n): ");
            if (readLine().trim().toLowerCase().equals("s")) {
                Lever lever = createLever();
                room.setLever(lever);
            }
        }
        
        labyrinth.addRoom(room);
        System.out.println("Sala criada com ID: " + room.getId());
    }
    
    /**
     * Cria um puzzle.
     */
    private Puzzle createPuzzle() {
        System.out.print("Nome do puzzle: ");
        String name = readLine();
        
        System.out.print("Descrição: ");
        String description = readLine();
        
        System.out.print("Pergunta: ");
        String question = readLine();
        
        System.out.print("Solução: ");
        String solution = readLine();
        
        System.out.print("Pontos de recompensa: ");
        int rewardPoints = Integer.parseInt(readLine().trim());
        
        System.out.print("Dica: ");
        String hint = readLine();
        
        Puzzle puzzle = new Puzzle(nextEventId++, name, description);
        puzzle.setQuestion(question);
        puzzle.setSolution(solution);
        puzzle.setRewardPoints(rewardPoints);
        puzzle.setHint(hint);
        
        return puzzle;
    }
    
    /**
     * Cria uma alavanca.
     */
    private Lever createLever() {
        System.out.print("Nome da alavanca: ");
        String name = readLine();
        
        System.out.print("Descrição: ");
        String description = readLine();
        
        System.out.print("Efeito de ativação: ");
        String activationEffect = readLine();
        
        System.out.print("Efeito de desativação: ");
        String deactivationEffect = readLine();
        
        Lever lever = new Lever(nextEventId++, name, description);
        lever.setActivationEffect(activationEffect);
        lever.setDeactivationEffect(deactivationEffect);
        
        return lever;
    }
    
    /**
     * Cria um novo corredor.
     */
    private void createCorridor() {
        System.out.println("\n--- Criar Corredor ---");
        
        listRooms();
        
        System.out.print("ID da sala de origem: ");
        int fromId = Integer.parseInt(readLine().trim());
        Room fromRoom = labyrinth.findRoomById(fromId);
        
        if (fromRoom == null) {
            System.out.println("Sala de origem não encontrada!");
            return;
        }
        
        System.out.print("ID da sala de destino: ");
        int toId = Integer.parseInt(readLine().trim());
        Room toRoom = labyrinth.findRoomById(toId);
        
        if (toRoom == null) {
            System.out.println("Sala de destino não encontrada!");
            return;
        }
        
        System.out.print("Direção (norte, sul, este, oeste, etc.): ");
        String direction = readLine();
        
        System.out.print("Bidirecional? (s/n): ");
        boolean bidirectional = readLine().trim().toLowerCase().equals("s");
        
        System.out.print("Peso (padrão: 1): ");
        String weightStr = readLine().trim();
        int weight = weightStr.isEmpty() ? 1 : Integer.parseInt(weightStr);
        
        Corridor corridor = new Corridor(nextCorridorId++, fromRoom, toRoom, direction);
        corridor.setBidirectional(bidirectional);
        corridor.setWeight(weight);
        
        labyrinth.addCorridor(corridor);
        System.out.println("Corredor criado com ID: " + corridor.getId());
    }
    
    /**
     * Adiciona um evento a um corredor.
     */
    private void addEventToCorridor() {
        System.out.println("\n--- Adicionar Evento a Corredor ---");
        
        listCorridors();
        
        System.out.print("ID do corredor: ");
        int corridorId = Integer.parseInt(readLine().trim());
        Corridor corridor = labyrinth.findCorridorById(corridorId);
        
        if (corridor == null) {
            System.out.println("Corredor não encontrado!");
            return;
        }
        
        System.out.println("Tipo de evento:");
        System.out.println("1. EXTRA_TURN");
        System.out.println("2. SWAP_PLAYER");
        System.out.println("3. RETREAT");
        System.out.println("4. SKIP_TURNS");
        System.out.println("5. GLOBAL_SHUFFLE");
        System.out.println("6. TELEPORT");
        System.out.println("7. BLOCK_PLAYER");
        System.out.println("8. BONUS_POINTS");
        System.out.println("9. PENALTY_POINTS");
        System.out.println("10. HEALTH_MODIFIER");
        System.out.println("11. CUSTOM");
        System.out.print("Escolha (1-11): ");
        
        EventType type = EventType.CUSTOM;
        String typeChoice = readLine().trim();
        switch (typeChoice) {
            case "1": type = EventType.EXTRA_TURN; break;
            case "2": type = EventType.SWAP_PLAYER; break;
            case "3": type = EventType.RETREAT; break;
            case "4": type = EventType.SKIP_TURNS; break;
            case "5": type = EventType.GLOBAL_SHUFFLE; break;
            case "6": type = EventType.TELEPORT; break;
            case "7": type = EventType.BLOCK_PLAYER; break;
            case "8": type = EventType.BONUS_POINTS; break;
            case "9": type = EventType.PENALTY_POINTS; break;
            case "10": type = EventType.HEALTH_MODIFIER; break;
            case "11": type = EventType.CUSTOM; break;
        }
        
        System.out.print("Nome do evento: ");
        String name = readLine();
        
        System.out.print("Descrição: ");
        String description = readLine();
        
        System.out.print("Máximo de disparos (-1 para ilimitado): ");
        int maxTriggers = Integer.parseInt(readLine().trim());
        
        Event event = new Event(nextEventId++, type, name);
        event.setDescription(description);
        event.setMaxTriggers(maxTriggers);
        
        corridor.addEvent(event);
        System.out.println("Evento adicionado ao corredor!");
    }
    
    /**
     * Define a sala de entrada.
     */
    private void setEntrance() {
        listRooms();
        System.out.print("ID da sala de entrada: ");
        int id = Integer.parseInt(readLine().trim());
        Room room = labyrinth.findRoomById(id);
        
        if (room != null) {
            labyrinth.setEntrance(room);
            room.setType(RoomType.ENTRY);
            System.out.println("Sala de entrada definida!");
        } else {
            System.out.println("Sala não encontrada!");
        }
    }
    
    /**
     * Define a sala de saída.
     */
    private void setExit() {
        listRooms();
        System.out.print("ID da sala de saída: ");
        int id = Integer.parseInt(readLine().trim());
        Room room = labyrinth.findRoomById(id);
        
        if (room != null) {
            labyrinth.setExit(room);
            System.out.println("Sala de saída definida!");
        } else {
            System.out.println("Sala não encontrada!");
        }
    }
    
    /**
     * Define a sala central.
     */
    private void setCenter() {
        listRooms();
        System.out.print("ID da sala central: ");
        int id = Integer.parseInt(readLine().trim());
        Room room = labyrinth.findRoomById(id);
        
        if (room != null) {
            room.setType(RoomType.CENTER);
            System.out.println("Sala central definida!");
        } else {
            System.out.println("Sala não encontrada!");
        }
    }
    
    /**
     * Lista todas as salas.
     */
    private void listRooms() {
        System.out.println("\n--- Salas ---");
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        if (rooms.isEmpty()) {
            System.out.println("Nenhuma sala criada.");
        } else {
            for (int i = 0; i < rooms.size(); i++) {
                Room room = rooms.get(i);
                System.out.println("ID: " + room.getId() + " | Nome: " + room.getName() + 
                                 " | Tipo: " + room.getType());
            }
        }
    }
    
    /**
     * Lista todos os corredores.
     */
    private void listCorridors() {
        System.out.println("\n--- Corredores ---");
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        if (corridors.isEmpty()) {
            System.out.println("Nenhum corredor criado.");
        } else {
            for (int i = 0; i < corridors.size(); i++) {
                Corridor corridor = corridors.get(i);
                System.out.println("ID: " + corridor.getId() + 
                                 " | De: " + corridor.getFromRoom().getId() + 
                                 " | Para: " + corridor.getToRoom().getId() +
                                 " | Direção: " + corridor.getDirection());
            }
        }
    }
    
    /**
     * Salva o mapa.
     */
    private void saveMap() {
        System.out.print("\nCaminho do ficheiro para salvar: ");
        String filePath = readLine();
        
        if (mapIO.saveLabyrinth(labyrinth, filePath)) {
            System.out.println("Mapa salvo com sucesso!");
        } else {
            System.out.println("Erro ao salvar mapa!");
        }
    }
    
    /**
     * Carrega um mapa.
     */
    private void loadMap() {
        System.out.print("\nCaminho do ficheiro para carregar: ");
        String filePath = readLine();
        
        try {
            labyrinth = mapIO.loadLabyrinth(filePath);
            System.out.println("Mapa carregado com sucesso!");
            
            // Atualizar IDs
            updateNextIds();
        } catch (MapIO.MapLoadException e) {
            System.out.println("Erro ao carregar mapa: " + e.getMessage());
        }
    }
    
    /**
     * Atualiza os próximos IDs baseado no labirinto carregado.
     */
    private void updateNextIds() {
        int maxRoomId = 0;
        int maxCorridorId = 0;
        int maxEventId = 0;
        
        ArrayListCustom<Room> rooms = labyrinth.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            maxRoomId = Math.max(maxRoomId, rooms.get(i).getId());
        }
        
        ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
        for (int i = 0; i < corridors.size(); i++) {
            Corridor corridor = corridors.get(i);
            maxCorridorId = Math.max(maxCorridorId, corridor.getId());
            
            ArrayListCustom<Event> events = corridor.getEvents();
            for (int j = 0; j < events.size(); j++) {
                maxEventId = Math.max(maxEventId, events.get(j).getId());
            }
        }
        
        nextRoomId = maxRoomId + 1;
        nextCorridorId = maxCorridorId + 1;
        nextEventId = maxEventId + 1;
    }
    
    /**
     * Lê uma linha do console.
     */
    private String readLine() {
        try {
            return reader.readLine();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Método principal para executar o editor.
     * 
     * @param args argumentos da linha de comando
     */
    public static void main(String[] args) {
        MapEditorCLI editor = new MapEditorCLI();
        editor.start();
    }
}

