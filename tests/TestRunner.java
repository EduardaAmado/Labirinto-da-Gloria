package tests;

import pt.labirinto.engine.GameEngine;
import pt.labirinto.engine.RandomBotStrategy;
import pt.labirinto.engine.HeuristicBotStrategy;
import pt.labirinto.io.MapIO;
import pt.labirinto.io.PuzzleBankIO;
import pt.labirinto.model.*;
import pt.labirinto.structures.*;

/**
 * Executor de testes automáticos para o Labirinto da Glória.
 * Executa testes de carregamento, validação, estruturas de dados,
 * simulação de jogo e funcionalidades específicas.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class TestRunner {
    
    private int testsPassed;
    private int testsFailed;
    
    /**
     * Constrói um executor de testes.
     */
    public TestRunner() {
        this.testsPassed = 0;
        this.testsFailed = 0;
    }
    
    /**
     * Executa todos os testes.
     */
    public void runAllTests() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║         EXECUTANDO TESTES AUTOMÁTICOS                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        // Testes de estruturas de dados
        System.out.println("=== TESTES DE ESTRUTURAS DE DADOS ===");
        testArrayListCustom();
        testLinkedListCustom();
        testHashMapCustom();
        testQueueCustom();
        testStackCustom();
        testGraphCustom();
        System.out.println();
        
        // Testes de carregamento de mapas
        System.out.println("=== TESTES DE CARREGAMENTO DE MAPAS ===");
        testMapLoading();
        testMapValidation();
        System.out.println();
        
        // Testes de modelos
        System.out.println("=== TESTES DE MODELOS ===");
        testRoom();
        testCorridor();
        testPlayer();
        testPuzzle();
        testLever();
        testEvent();
        System.out.println();
        
        // Testes de funcionalidades do jogo
        System.out.println("=== TESTES DE FUNCIONALIDADES DO JOGO ===");
        testPuzzleResolution();
        testLeverActivation();
        testEventExecution();
        testVictoryCondition();
        System.out.println();
        
        // Teste de simulação completa
        System.out.println("=== TESTE DE SIMULAÇÃO COMPLETA ===");
        testCompleteGameSimulation();
        System.out.println();
        
        // Resumo
        printSummary();
    }
    
    /**
     * Testa ArrayListCustom.
     */
    private void testArrayListCustom() {
        try {
            ArrayListCustom<String> list = new ArrayListCustom<>();
            
            // Teste add e size
            list.add("item1");
            list.add("item2");
            list.add("item3");
            if (list.size() != 3) throw new RuntimeException("Tamanho incorreto");
            
            // Teste get
            if (!list.get(0).equals("item1")) throw new RuntimeException("Get incorreto");
            if (!list.get(1).equals("item2")) throw new RuntimeException("Get incorreto");
            
            // Teste remove
            String removed = list.remove(1);
            if (!removed.equals("item2")) throw new RuntimeException("Remove incorreto");
            if (list.size() != 2) throw new RuntimeException("Tamanho após remove incorreto");
            
            // Teste contains
            if (!list.contains("item1")) throw new RuntimeException("Contains incorreto");
            if (list.contains("item2")) throw new RuntimeException("Contains incorreto");
            
            // Teste indexOf
            if (list.indexOf("item3") != 1) throw new RuntimeException("IndexOf incorreto");
            
            // Teste clear
            list.clear();
            if (!list.isEmpty()) throw new RuntimeException("Clear não funcionou");
            
            printPass("ArrayListCustom");
        } catch (Exception e) {
            printFail("ArrayListCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa LinkedListCustom.
     */
    private void testLinkedListCustom() {
        try {
            LinkedListCustom<Integer> list = new LinkedListCustom<>();
            
            // Teste add
            list.add(10);
            list.add(20);
            list.add(30);
            if (list.size() != 3) throw new RuntimeException("Tamanho incorreto");
            
            // Teste get
            if (list.get(0) != 10) throw new RuntimeException("Get incorreto");
            if (list.get(2) != 30) throw new RuntimeException("Get incorreto");
            
            // Teste add em índice específico
            list.add(1, 15);
            if (list.get(1) != 15) throw new RuntimeException("Add em índice incorreto");
            if (list.size() != 4) throw new RuntimeException("Tamanho após add incorreto");
            
            // Teste remove
            Integer removed = list.remove(1);
            if (removed != 15) throw new RuntimeException("Remove incorreto");
            
            // Teste set
            list.set(0, 100);
            if (list.get(0) != 100) throw new RuntimeException("Set incorreto");
            
            printPass("LinkedListCustom");
        } catch (Exception e) {
            printFail("LinkedListCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa HashMapCustom.
     */
    private void testHashMapCustom() {
        try {
            HashMapCustom<String, Integer> map = new HashMapCustom<>();
            
            // Teste put e get
            map.put("chave1", 100);
            map.put("chave2", 200);
            if (map.get("chave1") == null || map.get("chave1") != 100) throw new RuntimeException("Get incorreto");
            if (map.get("chave2") == null || map.get("chave2") != 200) throw new RuntimeException("Get incorreto");
            
            // Teste size
            if (map.size() != 2) throw new RuntimeException("Tamanho incorreto");
            
            // Teste containsKey
            if (!map.containsKey("chave1")) throw new RuntimeException("ContainsKey incorreto");
            if (map.containsKey("chave3")) throw new RuntimeException("ContainsKey incorreto");
            
            // Teste remove
            Integer removed = map.remove("chave1");
            if (removed == null || removed != 100) throw new RuntimeException("Remove incorreto");
            if (map.size() != 1) throw new RuntimeException("Tamanho após remove incorreto");
            
            // Teste clear
            map.clear();
            if (!map.isEmpty()) throw new RuntimeException("Clear não funcionou");
            
            printPass("HashMapCustom");
        } catch (Exception e) {
            printFail("HashMapCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa QueueCustom.
     */
    private void testQueueCustom() {
        try {
            QueueCustom<String> queue = new QueueCustom<>();
            
            // Teste enqueue
            queue.enqueue("primeiro");
            queue.enqueue("segundo");
            queue.enqueue("terceiro");
            if (queue.size() != 3) throw new RuntimeException("Tamanho incorreto");
            
            // Teste peek
            if (!queue.peek().equals("primeiro")) throw new RuntimeException("Peek incorreto");
            
            // Teste dequeue
            String first = queue.dequeue();
            if (!first.equals("primeiro")) throw new RuntimeException("Dequeue incorreto");
            if (queue.size() != 2) throw new RuntimeException("Tamanho após dequeue incorreto");
            if (!queue.peek().equals("segundo")) throw new RuntimeException("Peek após dequeue incorreto");
            
            // Teste clear
            queue.clear();
            if (!queue.isEmpty()) throw new RuntimeException("Clear não funcionou");
            
            printPass("QueueCustom");
        } catch (Exception e) {
            printFail("QueueCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa StackCustom.
     */
    private void testStackCustom() {
        try {
            StackCustom<Integer> stack = new StackCustom<>();
            
            // Teste push
            stack.push(10);
            stack.push(20);
            stack.push(30);
            if (stack.size() != 3) throw new RuntimeException("Tamanho incorreto");
            
            // Teste peek
            if (stack.peek() != 30) throw new RuntimeException("Peek incorreto");
            
            // Teste pop
            Integer top = stack.pop();
            if (top != 30) throw new RuntimeException("Pop incorreto");
            if (stack.size() != 2) throw new RuntimeException("Tamanho após pop incorreto");
            if (stack.peek() != 20) throw new RuntimeException("Peek após pop incorreto");
            
            // Teste clear
            stack.clear();
            if (!stack.isEmpty()) throw new RuntimeException("Clear não funcionou");
            
            printPass("StackCustom");
        } catch (Exception e) {
            printFail("StackCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa GraphCustom.
     */
    private void testGraphCustom() {
        try {
            GraphCustom<String> graph = new GraphCustom<>();
            
            // Adicionar vértices
            int v1 = graph.addVertex("A");
            int v2 = graph.addVertex("B");
            int v3 = graph.addVertex("C");
            
            if (graph.getVertexCount() != 3) throw new RuntimeException("Número de vértices incorreto");
            
            // Adicionar arestas
            graph.addEdge(v1, v2, 1);
            graph.addEdge(v2, v3, 2);
            
            if (graph.getEdgeCount() != 2) throw new RuntimeException("Número de arestas incorreto");
            if (!graph.hasEdge(v1, v2)) throw new RuntimeException("Aresta não encontrada");
            if (!graph.hasEdge(v2, v1)) throw new RuntimeException("Aresta bidirecional não encontrada");
            
            // Teste getAdjacentVertices
            ArrayListCustom<Integer> adjacent = graph.getAdjacentVertices(v1);
            if (adjacent.size() != 1) throw new RuntimeException("Vértices adjacentes incorretos");
            if (adjacent.get(0) != v2) throw new RuntimeException("Vértice adjacente incorreto");
            
            // Teste getDegree
            if (graph.getDegree(v1) != 1) throw new RuntimeException("Grau incorreto");
            if (graph.getDegree(v2) != 2) throw new RuntimeException("Grau incorreto");
            
            printPass("GraphCustom");
        } catch (Exception e) {
            printFail("GraphCustom: " + e.getMessage());
        }
    }
    
    /**
     * Testa carregamento de mapas.
     */
    private void testMapLoading() {
        try {
            MapIO mapIO = new MapIO();
            
            // Tentar carregar mapa de exemplo
            Labyrinth labyrinth = mapIO.loadLabyrinth("resources/maps/example_map_1.json");
            
            if (labyrinth == null) throw new RuntimeException("Mapa não foi carregado");
            if (labyrinth.getName() == null) throw new RuntimeException("Nome do mapa não foi carregado");
            if (labyrinth.getRoomCount() <= 0) throw new RuntimeException("Nenhuma sala foi carregada");
            if (labyrinth.getEntrance() == null) throw new RuntimeException("Entrada não foi definida");
            if (labyrinth.getExit() == null) throw new RuntimeException("Saída não foi definida");
            
            printPass("Carregamento de Mapas");
        } catch (Exception e) {
            printFail("Carregamento de Mapas: " + e.getMessage());
        }
    }
    
    /**
     * Testa validação de mapas.
     */
    private void testMapValidation() {
        try {
            MapIO mapIO = new MapIO();
            
            // Carregar mapa válido
            Labyrinth labyrinth = mapIO.loadLabyrinth("resources/maps/example_map_1.json");
            
            // Verificar que todas as salas têm IDs válidos
            ArrayListCustom<Room> rooms = labyrinth.getRooms();
            HashMapCustom<Integer, Boolean> ids = new HashMapCustom<>();
            for (int i = 0; i < rooms.size(); i++) {
                Room room = rooms.get(i);
                if (room.getId() <= 0) throw new RuntimeException("ID de sala inválido");
                if (ids.containsKey(room.getId())) throw new RuntimeException("ID duplicado: " + room.getId());
                ids.put(room.getId(), true);
            }
            
            // Verificar que todos os corredores referenciam salas válidas
            ArrayListCustom<Corridor> corridors = labyrinth.getCorridors();
            for (int i = 0; i < corridors.size(); i++) {
                Corridor corridor = corridors.get(i);
                if (corridor.getFromRoom() == null) throw new RuntimeException("Sala de origem nula");
                if (corridor.getToRoom() == null) throw new RuntimeException("Sala de destino nula");
                if (!rooms.contains(corridor.getFromRoom())) throw new RuntimeException("Sala de origem não existe");
                if (!rooms.contains(corridor.getToRoom())) throw new RuntimeException("Sala de destino não existe");
            }
            
            printPass("Validação de Mapas");
        } catch (Exception e) {
            printFail("Validação de Mapas: " + e.getMessage());
        }
    }
    
    /**
     * Testa Room.
     */
    private void testRoom() {
        try {
            Room room = new Room(1, "Sala Teste", "Descrição teste", RoomType.NORMAL);
            
            if (room.getId() != 1) throw new RuntimeException("ID incorreto");
            if (!room.getName().equals("Sala Teste")) throw new RuntimeException("Nome incorreto");
            if (room.getType() != RoomType.NORMAL) throw new RuntimeException("Tipo incorreto");
            
            // Teste com puzzle
            Puzzle puzzle = new Puzzle(1, "Puzzle Teste", "Descrição");
            puzzle.setQuestion("Pergunta?");
            puzzle.setSolution("resposta");
            room.setPuzzle(puzzle);
            if (!room.hasPuzzle()) throw new RuntimeException("Puzzle não foi adicionado");
            if (room.getType() != RoomType.PUZZLE) throw new RuntimeException("Tipo não foi atualizado");
            
            // Teste com alavanca
            Lever lever = new Lever(1, "Alavanca Teste", "Descrição");
            room.setLever(lever);
            if (!room.hasLever()) throw new RuntimeException("Alavanca não foi adicionada");
            
            printPass("Room");
        } catch (Exception e) {
            printFail("Room: " + e.getMessage());
        }
    }
    
    /**
     * Testa Corridor.
     */
    private void testCorridor() {
        try {
            Room room1 = new Room(1, "Sala 1", "Descrição", RoomType.NORMAL);
            Room room2 = new Room(2, "Sala 2", "Descrição", RoomType.NORMAL);
            
            Corridor corridor = new Corridor(1, room1, room2, "norte");
            
            if (corridor.getId() != 1) throw new RuntimeException("ID incorreto");
            if (corridor.getFromRoom() != room1) throw new RuntimeException("Sala de origem incorreta");
            if (corridor.getToRoom() != room2) throw new RuntimeException("Sala de destino incorreta");
            if (!corridor.getDirection().equals("norte")) throw new RuntimeException("Direção incorreta");
            
            // Teste com eventos
            Event event = new Event(1, EventType.EXTRA_TURN, "Evento Teste");
            corridor.addEvent(event);
            if (!corridor.hasEvents()) throw new RuntimeException("Evento não foi adicionado");
            if (corridor.getEventCount() != 1) throw new RuntimeException("Contagem de eventos incorreta");
            
            printPass("Corridor");
        } catch (Exception e) {
            printFail("Corridor: " + e.getMessage());
        }
    }
    
    /**
     * Testa Player.
     */
    private void testPlayer() {
        try {
            Player player = new Player("Jogador Teste");
            
            if (!player.getName().equals("Jogador Teste")) throw new RuntimeException("Nome incorreto");
            if (player.getHealth() != 100) throw new RuntimeException("Saúde inicial incorreta");
            if (player.getScore() != 0) throw new RuntimeException("Pontuação inicial incorreta");
            
            // Teste de adicionar pontos
            player.addScore(50);
            if (player.getScore() != 50) throw new RuntimeException("Pontuação após adicionar incorreta");
            
            // Teste de turnos extras
            player.addExtraTurns(2);
            if (player.getExtraTurns() != 2) throw new RuntimeException("Turnos extras incorretos");
            if (!player.useExtraTurn()) throw new RuntimeException("Use extra turn falhou");
            if (player.getExtraTurns() != 1) throw new RuntimeException("Turnos extras após usar incorretos");
            
            // Teste de bloqueio
            player.setTurnsBlocked(3);
            if (!player.isBlocked()) throw new RuntimeException("Jogador não está bloqueado");
            if (player.getTurnsBlocked() != 3) throw new RuntimeException("Turnos bloqueados incorretos");
            
            printPass("Player");
        } catch (Exception e) {
            printFail("Player: " + e.getMessage());
        }
    }
    
    /**
     * Testa Puzzle.
     */
    private void testPuzzle() {
        try {
            Puzzle puzzle = new Puzzle(1, "Puzzle Teste", "Descrição");
            puzzle.setQuestion("Quanto é 2+2?");
            puzzle.setSolution("4");
            
            if (puzzle.isSolved()) throw new RuntimeException("Puzzle não deveria estar resolvido");
            
            // Teste de solução correta
            boolean correct = puzzle.checkSolution("4");
            if (!correct) throw new RuntimeException("Solução correta não foi reconhecida");
            if (!puzzle.isSolved()) throw new RuntimeException("Puzzle deveria estar resolvido");
            
            // Teste de solução incorreta
            Puzzle puzzle2 = new Puzzle(2, "Puzzle 2", "Descrição");
            puzzle2.setQuestion("Quanto é 2+2?");
            puzzle2.setSolution("4");
            boolean incorrect = puzzle2.checkSolution("5");
            if (incorrect) throw new RuntimeException("Solução incorreta foi aceita");
            if (puzzle2.isSolved()) throw new RuntimeException("Puzzle não deveria estar resolvido");
            
            printPass("Puzzle");
        } catch (Exception e) {
            printFail("Puzzle: " + e.getMessage());
        }
    }
    
    /**
     * Testa Lever.
     */
    private void testLever() {
        try {
            Lever lever = new Lever(1, "Alavanca Teste", "Descrição");
            
            if (lever.isActivated()) throw new RuntimeException("Alavanca não deveria estar ativada");
            
            // Teste de ativação
            boolean activated = lever.activate();
            if (!activated) throw new RuntimeException("Ativação falhou");
            if (!lever.isActivated()) throw new RuntimeException("Alavanca deveria estar ativada");
            
            // Teste de desativação
            boolean deactivated = lever.deactivate();
            if (!deactivated) throw new RuntimeException("Desativação falhou");
            if (lever.isActivated()) throw new RuntimeException("Alavanca não deveria estar ativada");
            
            // Teste de toggle
            lever.toggle();
            if (!lever.isActivated()) throw new RuntimeException("Toggle não funcionou");
            lever.toggle();
            if (lever.isActivated()) throw new RuntimeException("Toggle não funcionou");
            
            printPass("Lever");
        } catch (Exception e) {
            printFail("Lever: " + e.getMessage());
        }
    }
    
    /**
     * Testa Event.
     */
    private void testEvent() {
        try {
            Event event = new Event(1, EventType.EXTRA_TURN, "Evento Teste");
            
            if (!event.canTrigger()) throw new RuntimeException("Evento deveria poder ser disparado");
            if (event.isTriggered()) throw new RuntimeException("Evento não deveria estar disparado");
            
            // Teste de trigger
            boolean triggered = event.trigger();
            if (!triggered) throw new RuntimeException("Trigger falhou");
            if (!event.isTriggered()) throw new RuntimeException("Evento deveria estar disparado");
            if (event.getTriggerCount() != 1) throw new RuntimeException("Contagem de triggers incorreta");
            
            // Teste de maxTriggers
            Event event2 = new Event(2, EventType.SKIP_TURNS, "Evento 2");
            event2.setMaxTriggers(1);
            event2.trigger();
            if (event2.canTrigger()) throw new RuntimeException("Evento não deveria poder ser disparado novamente");
            
            printPass("Event");
        } catch (Exception e) {
            printFail("Event: " + e.getMessage());
        }
    }
    
    /**
     * Testa resolução de puzzles.
     */
    private void testPuzzleResolution() {
        try {
            GameEngine gameEngine = new GameEngine();
            
            // Criar labirinto simples
            Labyrinth labyrinth = new Labyrinth("Teste", "Descrição");
            Room room1 = new Room(1, "Sala 1", "Descrição", RoomType.ENTRY);
            Room room2 = new Room(2, "Sala Puzzle", "Descrição", RoomType.PUZZLE);
            
            Puzzle puzzle = new Puzzle(1, "Puzzle Teste", "Descrição");
            puzzle.setQuestion("Quanto é 2+2?");
            puzzle.setSolution("4");
            puzzle.setRewardPoints(50);
            room2.setPuzzle(puzzle);
            
            labyrinth.addRoom(room1);
            labyrinth.addRoom(room2);
            labyrinth.setEntrance(room1);
            labyrinth.setExit(room2);
            
            // Criar jogador
            Player player = new Player("Teste");
            ArrayListCustom<Player> players = new ArrayListCustom<>();
            players.add(player);
            
            gameEngine.initializeGame(labyrinth, players, null);
            
            // Resolver puzzle
            String result = gameEngine.solvePuzzle(player, puzzle, "4");
            if (!result.contains("correta")) throw new RuntimeException("Resposta correta não foi reconhecida");
            if (!puzzle.isSolved()) throw new RuntimeException("Puzzle deveria estar resolvido");
            if (player.getScore() != 50) throw new RuntimeException("Pontos não foram adicionados");
            
            // Tentar resolver novamente
            String result2 = gameEngine.solvePuzzle(player, puzzle, "4");
            if (!result2.contains("já foi resolvido")) throw new RuntimeException("Puzzle já resolvido não foi detectado");
            
            printPass("Resolução de Puzzles");
        } catch (Exception e) {
            printFail("Resolução de Puzzles: " + e.getMessage());
        }
    }
    
    /**
     * Testa ativação de alavancas.
     */
    private void testLeverActivation() {
        try {
            GameEngine gameEngine = new GameEngine();
            
            // Criar labirinto simples
            Labyrinth labyrinth = new Labyrinth("Teste", "Descrição");
            Room room1 = new Room(1, "Sala 1", "Descrição", RoomType.ENTRY);
            Room room2 = new Room(2, "Sala Alavanca", "Descrição", RoomType.LEVER);
            
            Lever lever = new Lever(1, "Alavanca Teste", "Descrição");
            lever.setActivationEffect("Abre portas");
            room2.setLever(lever);
            
            labyrinth.addRoom(room1);
            labyrinth.addRoom(room2);
            labyrinth.setEntrance(room1);
            labyrinth.setExit(room2);
            
            // Criar jogador
            Player player = new Player("Teste");
            ArrayListCustom<Player> players = new ArrayListCustom<>();
            players.add(player);
            
            gameEngine.initializeGame(labyrinth, players, null);
            
            // Ativar alavanca
            if (lever.isActivated()) throw new RuntimeException("Alavanca não deveria estar ativada");
            String result = gameEngine.activateLever(player, lever);
            if (!result.contains("ativada")) throw new RuntimeException("Alavanca não foi ativada");
            if (!lever.isActivated()) throw new RuntimeException("Alavanca deveria estar ativada");
            
            // Desativar alavanca
            String result2 = gameEngine.activateLever(player, lever);
            if (!result2.contains("desativada")) throw new RuntimeException("Alavanca não foi desativada");
            if (lever.isActivated()) throw new RuntimeException("Alavanca não deveria estar ativada");
            
            printPass("Ativação de Alavancas");
        } catch (Exception e) {
            printFail("Ativação de Alavancas: " + e.getMessage());
        }
    }
    
    /**
     * Testa execução de eventos.
     */
    private void testEventExecution() {
        try {
            GameEngine gameEngine = new GameEngine();
            
            // Criar labirinto simples
            Labyrinth labyrinth = new Labyrinth("Teste", "Descrição");
            Room room1 = new Room(1, "Sala 1", "Descrição", RoomType.ENTRY);
            Room room2 = new Room(2, "Sala 2", "Descrição", RoomType.NORMAL);
            
            Corridor corridor = new Corridor(1, room1, room2, "norte");
            Event event = new Event(1, EventType.EXTRA_TURN, "Turno Extra");
            event.setParameter("turns", 2);
            corridor.addEvent(event);
            
            labyrinth.addRoom(room1);
            labyrinth.addRoom(room2);
            labyrinth.addCorridor(corridor);
            labyrinth.setEntrance(room1);
            labyrinth.setExit(room2);
            
            // Criar jogador
            Player player = new Player("Teste");
            ArrayListCustom<Player> players = new ArrayListCustom<>();
            players.add(player);
            
            gameEngine.initializeGame(labyrinth, players, null);
            
            // Executar evento
            if (player.getExtraTurns() != 0) throw new RuntimeException("Turnos extras iniciais incorretos");
            String result = gameEngine.executeEvent(event, player);
            if (result == null) throw new RuntimeException("Evento não foi executado");
            if (player.getExtraTurns() != 2) throw new RuntimeException("Turnos extras não foram adicionados");
            
            // Teste de evento SKIP_TURNS
            Event skipEvent = new Event(2, EventType.SKIP_TURNS, "Pular Turnos");
            skipEvent.setParameter("turns", 1);
            gameEngine.executeEvent(skipEvent, player);
            if (!player.isBlocked()) throw new RuntimeException("Jogador deveria estar bloqueado");
            if (player.getTurnsBlocked() != 1) throw new RuntimeException("Turnos bloqueados incorretos");
            
            printPass("Execução de Eventos");
        } catch (Exception e) {
            printFail("Execução de Eventos: " + e.getMessage());
        }
    }
    
    /**
     * Testa condição de vitória.
     */
    private void testVictoryCondition() {
        try {
            GameEngine gameEngine = new GameEngine();
            
            // Criar labirinto simples
            Labyrinth labyrinth = new Labyrinth("Teste", "Descrição");
            Room room1 = new Room(1, "Sala Entrada", "Descrição", RoomType.ENTRY);
            Room room2 = new Room(2, "Sala Centro", "Descrição", RoomType.CENTER);
            
            Corridor corridor = new Corridor(1, room1, room2, "norte");
            
            labyrinth.addRoom(room1);
            labyrinth.addRoom(room2);
            labyrinth.addCorridor(corridor);
            labyrinth.setEntrance(room1);
            labyrinth.setExit(room2);
            
            // Criar jogador
            Player player = new Player("Teste");
            ArrayListCustom<Player> players = new ArrayListCustom<>();
            players.add(player);
            
            gameEngine.initializeGame(labyrinth, players, null);
            
            // Verificar que jogador está na entrada
            if (player.getCurrentRoom() != room1) throw new RuntimeException("Jogador não está na entrada");
            if (gameEngine.checkVictory(player)) throw new RuntimeException("Jogador não deveria ter vencido");
            
            // Mover para o centro
            gameEngine.movePlayer(player, room2);
            if (player.getCurrentRoom() != room2) throw new RuntimeException("Jogador não moveu para o centro");
            if (!gameEngine.checkVictory(player)) throw new RuntimeException("Jogador deveria ter vencido");
            
            printPass("Verificação de Vitória");
        } catch (Exception e) {
            printFail("Verificação de Vitória: " + e.getMessage());
        }
    }
    
    /**
     * Testa simulação completa de jogo automático.
     */
    private void testCompleteGameSimulation() {
        try {
            MapIO mapIO = new MapIO();
            GameEngine gameEngine = new GameEngine();
            
            // Carregar mapa
            Labyrinth labyrinth = mapIO.loadLabyrinth("resources/maps/example_map_1.json");
            if (labyrinth == null) throw new RuntimeException("Mapa não foi carregado");
            
            // Criar bots
            ArrayListCustom<BotPlayer> bots = new ArrayListCustom<>();
            BotPlayer bot1 = new BotPlayer("Bot1", new RandomBotStrategy());
            BotPlayer bot2 = new BotPlayer("Bot2", new HeuristicBotStrategy());
            bots.add(bot1);
            bots.add(bot2);
            
            // Inicializar jogo
            gameEngine.initializeGame(labyrinth, null, bots);
            
            // Simular alguns turnos
            int maxTurns = 50;
            int turnCount = 0;
            boolean gameEnded = false;
            
            while (gameEngine.isRunning() && turnCount < maxTurns) {
                Player currentPlayer = gameEngine.getCurrentPlayer();
                if (currentPlayer == null) {
                    break;
                }
                
                if (currentPlayer instanceof BotPlayer) {
                    BotPlayer bot = (BotPlayer) currentPlayer;
                    Room currentRoom = bot.getCurrentRoom();
                    
                    if (currentRoom != null) {
                        ArrayListCustom<Room> adjacent = gameEngine.getAdjacentRooms(currentRoom);
                        if (!adjacent.isEmpty()) {
                            Room chosenRoom = bot.getStrategy().chooseNextRoom(bot, currentRoom, adjacent, labyrinth);
                            if (chosenRoom != null) {
                                gameEngine.movePlayer(bot, chosenRoom);
                                
                                // Tentar resolver puzzle
                                if (chosenRoom.hasPuzzle() && !chosenRoom.getPuzzle().isSolved()) {
                                    Puzzle puzzle = chosenRoom.getPuzzle();
                                    String answer = bot.getStrategy().attemptPuzzle(bot, puzzle, chosenRoom);
                                    if (answer != null) {
                                        gameEngine.solvePuzzle(bot, puzzle, answer);
                                    }
                                }
                                
                                // Tentar ativar alavanca
                                if (chosenRoom.hasLever()) {
                                    Lever lever = chosenRoom.getLever();
                                    if (bot.getStrategy().shouldActivateLever(bot, lever, chosenRoom)) {
                                        gameEngine.activateLever(bot, lever);
                                    }
                                }
                            }
                        }
                    }
                }
                
                gameEngine.processNextTurn();
                turnCount++;
                
                // Verificar vitória
                if (gameEngine.getWinner() != null) {
                    gameEnded = true;
                    break;
                }
            }
            
            // Verificar que o jogo foi executado
            if (turnCount <= 0) throw new RuntimeException("Nenhum turno foi executado");
            if (!gameEnded && turnCount < maxTurns) throw new RuntimeException("Jogo não terminou corretamente");
            
            // Verificar que os jogadores se moveram
            boolean moved = false;
            for (int i = 0; i < bots.size(); i++) {
                if (bots.get(i).getVisitedRooms().size() > 1) {
                    moved = true;
                    break;
                }
            }
            if (!moved) throw new RuntimeException("Jogadores não se moveram");
            
            printPass("Simulação Completa de Jogo");
        } catch (Exception e) {
            printFail("Simulação Completa de Jogo: " + e.getMessage());
        }
    }
    
    /**
     * Imprime "PASS" e incrementa contador.
     */
    private void printPass(String testName) {
        System.out.println("  [PASS] " + testName);
        testsPassed++;
    }
    
    /**
     * Imprime "FAIL" e incrementa contador.
     */
    private void printFail(String testName) {
        System.out.println("  [FAIL] " + testName);
        testsFailed++;
    }
    
    /**
     * Imprime resumo dos testes.
     */
    private void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    RESUMO DOS TESTES                    ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        System.out.println("Testes passados: " + testsPassed);
        System.out.println("Testes falhados: " + testsFailed);
        System.out.println("Total: " + (testsPassed + testsFailed));
        
        if (testsFailed == 0) {
            System.out.println("\n✅ Todos os testes passaram!");
        } else {
            System.out.println("\n❌ Alguns testes falharam.");
        }
    }
    
    /**
     * Método principal para executar os testes.
     * 
     * @param args argumentos da linha de comando
     */
    public static void main(String[] args) {
        TestRunner runner = new TestRunner();
        runner.runAllTests();
    }
}

