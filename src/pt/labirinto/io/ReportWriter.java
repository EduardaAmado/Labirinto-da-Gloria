package pt.labirinto.io;

import pt.labirinto.engine.GameEngine;
import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Gera relatórios finais do jogo em formato JSON.
 * O relatório contém informações completas sobre o caminho de cada jogador,
 * eventos sofridos, erros/acertos de enigmas, turnos extras, penalidades,
 * trocas e tempo total de jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class ReportWriter {
    
    private FileManager fileManager;
    private BufferedReader reader;
    
    /**
     * Constrói um escritor de relatórios.
     */
    public ReportWriter() {
        this.fileManager = new FileManager();
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }
    
    /**
     * Gera um relatório final completo do jogo em formato JSON.
     * 
     * @param gameEngine o motor do jogo
     * @param statistics as estatísticas do jogo
     * @param filePath o caminho do ficheiro de saída
     * @return true se a escrita foi bem-sucedida
     */
    public boolean writeCompleteGameReport(GameEngine gameEngine, GameStatistics statistics, String filePath) {
        if (gameEngine == null || statistics == null) {
            return false;
        }
        
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        
        // Informações do jogo
        json.append("  \"gameInfo\": {\n");
        json.append("    \"startTime\": ").append(gameEngine.getGameStartTime()).append(",\n");
        long endTime = System.currentTimeMillis();
        json.append("    \"endTime\": ").append(endTime).append(",\n");
        json.append("    \"totalTime\": ").append(endTime - gameEngine.getGameStartTime()).append(",\n");
        json.append("    \"totalTimeSeconds\": ").append((endTime - gameEngine.getGameStartTime()) / 1000).append(",\n");
        json.append("    \"totalTurns\": ").append(statistics.getTotalTurns()).append(",\n");
        
        // Jogador vencedor
        Player winner = gameEngine.getWinner();
        if (winner != null) {
            json.append("    \"winner\": \"").append(escapeJSON(winner.getName())).append("\",\n");
        } else {
            json.append("    \"winner\": null,\n");
        }
        json.append("    \"labyrinthName\": \"").append(escapeJSON(gameEngine.getLabyrinth().getName())).append("\"\n");
        json.append("  },\n");
        
        // Estatísticas gerais
        json.append("  \"statistics\": {\n");
        json.append("    \"totalTurns\": ").append(statistics.getTotalTurns()).append(",\n");
        
        // Eventos por tipo
        json.append("    \"eventsByType\": {\n");
        HashMapCustom<EventType, Integer> eventsByType = statistics.getEventsByType();
        // Lista de todos os tipos de eventos para iterar
        EventType[] allEventTypes = EventType.values();
        boolean firstEvent = true;
        for (EventType type : allEventTypes) {
            Integer count = eventsByType.get(type);
            if (count != null && count > 0) {
                if (!firstEvent) {
                    json.append(",\n");
                }
                json.append("      \"").append(type.name()).append("\": ").append(count);
                firstEvent = false;
            }
        }
        json.append("\n    },\n");
        
        json.append("    \"totalEvents\": ").append(countTotalEvents(eventsByType)).append("\n");
        json.append("  },\n");
        
        // Jogadores
        json.append("  \"players\": [\n");
        ArrayListCustom<Player> players = gameEngine.getPlayers();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            GameStatistics.PlayerStats playerStats = statistics.getPlayerStats(player.getName());
            json.append("    ").append(playerToCompleteJSON(player, playerStats));
            if (i < players.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("  ]\n");
        
        json.append("}\n");
        
        return fileManager.writeFile(filePath, json.toString());
    }
    
    /**
     * Converte um jogador para JSON completo com todas as informações.
     */
    private String playerToCompleteJSON(Player player, GameStatistics.PlayerStats stats) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("      \"name\": \"").append(escapeJSON(player.getName())).append("\",\n");
        json.append("      \"score\": ").append(player.getScore()).append(",\n");
        json.append("      \"health\": ").append(player.getHealth()).append(",\n");
        json.append("      \"maxHealth\": ").append(player.getMaxHealth()).append(",\n");
        
        // Posição final
        json.append("      \"finalPosition\": ");
        if (player.getCurrentRoom() != null) {
            json.append("{\n");
            json.append("        \"roomId\": ").append(player.getCurrentRoom().getId()).append(",\n");
            json.append("        \"roomName\": \"").append(escapeJSON(player.getCurrentRoom().getName())).append("\"\n");
            json.append("      },\n");
        } else {
            json.append("null,\n");
        }
        
        // Caminho completo
        json.append("      \"completePath\": [\n");
        ArrayListCustom<Room> visitedRooms = player.getVisitedRooms();
        for (int i = 0; i < visitedRooms.size(); i++) {
            Room room = visitedRooms.get(i);
            json.append("        {\n");
            json.append("          \"roomId\": ").append(room.getId()).append(",\n");
            json.append("          \"roomName\": \"").append(escapeJSON(room.getName())).append("\",\n");
            json.append("          \"step\": ").append(i + 1).append("\n");
            json.append("        }");
            if (i < visitedRooms.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("      ],\n");
        
        // Eventos ativados
        json.append("      \"eventsActivated\": [\n");
        if (stats != null && !stats.getEvents().isEmpty()) {
            ArrayListCustom<Event> events = stats.getEvents();
            for (int i = 0; i < events.size(); i++) {
                Event event = events.get(i);
                json.append("        {\n");
                json.append("          \"id\": ").append(event.getId()).append(",\n");
                json.append("          \"name\": \"").append(escapeJSON(event.getName())).append("\",\n");
                json.append("          \"type\": \"").append(event.getType().name()).append("\",\n");
                json.append("          \"description\": \"").append(escapeJSON(event.getDescription())).append("\"\n");
                json.append("        }");
                if (i < events.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
        }
        json.append("      ],\n");
        
        // Enigmas enfrentados
        json.append("      \"puzzlesFaced\": [\n");
        if (stats != null && !stats.getPuzzleAttempts().isEmpty()) {
            ArrayListCustom<GameStatistics.PuzzleAttempt> attempts = stats.getPuzzleAttempts();
            for (int i = 0; i < attempts.size(); i++) {
                GameStatistics.PuzzleAttempt attempt = attempts.get(i);
                Puzzle puzzle = attempt.getPuzzle();
                json.append("        {\n");
                json.append("          \"puzzleId\": ").append(puzzle.getId()).append(",\n");
                json.append("          \"puzzleName\": \"").append(escapeJSON(puzzle.getName())).append("\",\n");
                json.append("          \"question\": \"").append(escapeJSON(puzzle.getQuestion())).append("\",\n");
                json.append("          \"correct\": ").append(attempt.isCorrect()).append(",\n");
                json.append("          \"rewardPoints\": ").append(puzzle.getRewardPoints()).append("\n");
                json.append("        }");
                if (i < attempts.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
        }
        json.append("      ],\n");
        
        // Estatísticas de puzzles
        json.append("      \"puzzleStatistics\": {\n");
        if (stats != null) {
            int totalPuzzles = stats.getPuzzleAttempts().size();
            int correctPuzzles = 0;
            for (int i = 0; i < stats.getPuzzleAttempts().size(); i++) {
                if (stats.getPuzzleAttempts().get(i).isCorrect()) {
                    correctPuzzles++;
                }
            }
            json.append("        \"totalAttempts\": ").append(totalPuzzles).append(",\n");
            json.append("        \"correctAnswers\": ").append(correctPuzzles).append(",\n");
            json.append("        \"wrongAnswers\": ").append(totalPuzzles - correctPuzzles).append(",\n");
            json.append("        \"accuracyPercentage\": ").append(String.format("%.2f", stats.getPuzzleAccuracy())).append("\n");
        } else {
            json.append("        \"totalAttempts\": 0,\n");
            json.append("        \"correctAnswers\": 0,\n");
            json.append("        \"wrongAnswers\": 0,\n");
            json.append("        \"accuracyPercentage\": 0.0\n");
        }
        json.append("      },\n");
        
        // Turnos
        json.append("      \"turns\": {\n");
        json.append("        \"turnsBlocked\": ").append(player.getTurnsBlocked()).append(",\n");
        json.append("        \"extraTurns\": ").append(player.getExtraTurns()).append(",\n");
        if (stats != null) {
            json.append("        \"totalTurnsBlocked\": ").append(stats.getTurnsBlocked()).append(",\n");
            json.append("        \"totalExtraTurns\": ").append(stats.getExtraTurns()).append("\n");
        } else {
            json.append("        \"totalTurnsBlocked\": 0,\n");
            json.append("        \"totalExtraTurns\": 0\n");
        }
        json.append("      },\n");
        
        // Histórico do jogo
        json.append("      \"gameHistory\": [\n");
        ArrayListCustom<String> history = player.getGameHistory();
        for (int i = 0; i < history.size(); i++) {
            json.append("        \"").append(escapeJSON(history.get(i))).append("\"");
            if (i < history.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("      ]\n");
        
        json.append("    }");
        return json.toString();
    }
    
    /**
     * Conta o total de eventos.
     */
    private int countTotalEvents(HashMapCustom<EventType, Integer> eventsByType) {
        int total = 0;
        EventType[] allEventTypes = EventType.values();
        for (EventType type : allEventTypes) {
            Integer count = eventsByType.get(type);
            if (count != null) {
                total += count;
            }
        }
        return total;
    }
    
    /**
     * Analisa e exibe estatísticas de um relatório existente.
     * 
     * @param filePath o caminho do ficheiro de relatório
     */
    public void analyzeReport(String filePath) {
        if (!fileManager.fileExists(filePath)) {
            System.out.println("Ficheiro não encontrado: " + filePath);
            return;
        }
        
        String jsonContent = fileManager.readFile(filePath);
        if (jsonContent == null || jsonContent.trim().isEmpty()) {
            System.out.println("Erro ao ler o ficheiro ou ficheiro vazio.");
            return;
        }
        
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              ANÁLISE DE RELATÓRIO                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        // Parse básico do JSON (simplificado)
        parseAndDisplayReport(jsonContent);
    }
    
    /**
     * Faz parse e exibe o relatório.
     */
    private void parseAndDisplayReport(String jsonContent) {
        // Parse simplificado do JSON
        JSONParser parser = new JSONParser(jsonContent);
        HashMapCustom<String, Object> reportData = parser.parseObject();
        
        // Informações do jogo
        Object gameInfoObj = reportData.get("gameInfo");
        if (gameInfoObj instanceof HashMapCustom) {
            @SuppressWarnings("unchecked")
            HashMapCustom<String, Object> gameInfo = (HashMapCustom<String, Object>) gameInfoObj;
            
            System.out.println("=== INFORMAÇÕES DO JOGO ===");
            Object winnerObj = gameInfo.get("winner");
            if (winnerObj != null) {
                System.out.println("Vencedor: " + winnerObj.toString());
            }
            
            Object totalTurnsObj = gameInfo.get("totalTurns");
            if (totalTurnsObj != null) {
                System.out.println("Turnos totais: " + totalTurnsObj.toString());
            }
            
            Object totalTimeObj = gameInfo.get("totalTimeSeconds");
            if (totalTimeObj != null) {
                System.out.println("Tempo total: " + totalTimeObj.toString() + " segundos");
            }
            System.out.println();
        }
        
        // Estatísticas
        Object statisticsObj = reportData.get("statistics");
        if (statisticsObj instanceof HashMapCustom) {
            @SuppressWarnings("unchecked")
            HashMapCustom<String, Object> statistics = (HashMapCustom<String, Object>) statisticsObj;
            
            System.out.println("=== ESTATÍSTICAS GERAIS ===");
            Object totalTurnsObj = statistics.get("totalTurns");
            if (totalTurnsObj != null) {
                System.out.println("Turnos totais: " + totalTurnsObj.toString());
            }
            
            Object totalEventsObj = statistics.get("totalEvents");
            if (totalEventsObj != null) {
                System.out.println("Total de eventos: " + totalEventsObj.toString());
            }
            
            // Eventos por tipo
            Object eventsByTypeObj = statistics.get("eventsByType");
            if (eventsByTypeObj instanceof HashMapCustom) {
                @SuppressWarnings("unchecked")
                HashMapCustom<String, Object> eventsByType = (HashMapCustom<String, Object>) eventsByTypeObj;
                System.out.println("\nEventos por tipo:");
                // Iterar sobre tipos de eventos
                EventType[] allTypes = EventType.values();
                for (EventType type : allTypes) {
                    Object count = eventsByType.get(type.name());
                    if (count != null) {
                        System.out.println("  - " + type.name() + ": " + count.toString());
                    }
                }
            }
            System.out.println();
        }
        
        // Jogadores
        Object playersObj = reportData.get("players");
        if (playersObj instanceof ArrayListCustom) {
            @SuppressWarnings("unchecked")
            ArrayListCustom<Object> players = (ArrayListCustom<Object>) playersObj;
            
            System.out.println("=== JOGADORES ===");
            for (int i = 0; i < players.size(); i++) {
                Object playerObj = players.get(i);
                if (playerObj instanceof HashMapCustom) {
                    @SuppressWarnings("unchecked")
                    HashMapCustom<String, Object> player = (HashMapCustom<String, Object>) playerObj;
                    
                    Object nameObj = player.get("name");
                    Object scoreObj = player.get("score");
                    System.out.println("\n" + (i + 1) + ". " + (nameObj != null ? nameObj.toString() : "Desconhecido"));
                    System.out.println("   Pontuação: " + (scoreObj != null ? scoreObj.toString() : "0"));
                    
                    // Estatísticas de puzzles
                    Object puzzleStatsObj = player.get("puzzleStatistics");
                    if (puzzleStatsObj instanceof HashMapCustom) {
                        @SuppressWarnings("unchecked")
                        HashMapCustom<String, Object> puzzleStats = (HashMapCustom<String, Object>) puzzleStatsObj;
                        
                        Object accuracyObj = puzzleStats.get("accuracyPercentage");
                        Object totalAttemptsObj = puzzleStats.get("totalAttempts");
                        Object correctObj = puzzleStats.get("correctAnswers");
                        Object wrongObj = puzzleStats.get("wrongAnswers");
                        if (accuracyObj != null && totalAttemptsObj != null) {
                            System.out.println("   Enigmas: " + totalAttemptsObj.toString() + " tentativas (" + 
                                             (correctObj != null ? correctObj.toString() : "0") + " corretas, " +
                                             (wrongObj != null ? wrongObj.toString() : "0") + " erradas), " + 
                                             accuracyObj.toString() + "% de acerto");
                        }
                    }
                    
                    // Turnos
                    Object turnsObj = player.get("turns");
                    if (turnsObj instanceof HashMapCustom) {
                        @SuppressWarnings("unchecked")
                        HashMapCustom<String, Object> turns = (HashMapCustom<String, Object>) turnsObj;
                        
                        Object blockedObj = turns.get("totalTurnsBlocked");
                        Object extraObj = turns.get("totalExtraTurns");
                        System.out.println("   Turnos bloqueados: " + (blockedObj != null ? blockedObj.toString() : "0"));
                        System.out.println("   Turnos extras: " + (extraObj != null ? extraObj.toString() : "0"));
                    }
                    
                    // Caminho completo
                    Object pathObj = player.get("completePath");
                    if (pathObj instanceof ArrayListCustom) {
                        @SuppressWarnings("unchecked")
                        ArrayListCustom<Object> path = (ArrayListCustom<Object>) pathObj;
                        System.out.println("   Caminho percorrido: " + path.size() + " salas");
                    }
                    
                    // Eventos ativados
                    Object eventsObj = player.get("eventsActivated");
                    if (eventsObj instanceof ArrayListCustom) {
                        @SuppressWarnings("unchecked")
                        ArrayListCustom<Object> events = (ArrayListCustom<Object>) eventsObj;
                        System.out.println("   Eventos ativados: " + events.size());
                    }
                }
            }
        }
        
        System.out.println("\n" + "═".repeat(60));
        System.out.println("\nPressione ENTER para continuar...");
        try {
            reader.readLine();
        } catch (Exception e) {
            // Ignorar
        }
    }
    
    /**
     * Gera um relatório final do jogo em formato JSON (método legado).
     */
    public boolean writeReport(Report report, String filePath) {
        if (report == null) {
            return false;
        }
        
        String json = generateReportJSON(report);
        return fileManager.writeFile(filePath, json);
    }
    
    /**
     * Gera um relatório completo do jogo a partir de dados dos jogadores (método legado).
     */
    public boolean writeGameReport(ArrayListCustom<Player> players, long gameStartTime, long gameEndTime, String filePath) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"gameInfo\": {\n");
        json.append("    \"startTime\": ").append(gameStartTime).append(",\n");
        json.append("    \"endTime\": ").append(gameEndTime).append(",\n");
        json.append("    \"totalTime\": ").append(gameEndTime - gameStartTime).append(",\n");
        json.append("    \"totalTimeSeconds\": ").append((gameEndTime - gameStartTime) / 1000).append("\n");
        json.append("  },\n");
        json.append("  \"players\": [\n");
        
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            json.append("    ").append(playerToJSON(player));
            if (i < players.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        
        json.append("  ]\n");
        json.append("}\n");
        
        return fileManager.writeFile(filePath, json.toString());
    }
    
    /**
     * Gera JSON de um relatório (método legado).
     */
    private String generateReportJSON(Report report) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"title\": \"").append(escapeJSON(report.getTitle())).append("\",\n");
        json.append("  \"description\": \"").append(escapeJSON(report.getDescription())).append("\",\n");
        json.append("  \"type\": \"").append(report.getType().name()).append("\",\n");
        json.append("  \"timestamp\": ").append(report.getTimestamp()).append(",\n");
        json.append("  \"entries\": [\n");
        
        ArrayListCustom<String> entries = report.getEntries();
        for (int i = 0; i < entries.size(); i++) {
            json.append("    \"").append(escapeJSON(entries.get(i))).append("\"");
            if (i < entries.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        
        json.append("  ]\n");
        json.append("}\n");
        
        return json.toString();
    }
    
    /**
     * Converte um jogador para JSON no formato de relatório (método legado).
     */
    private String playerToJSON(Player player) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("      \"name\": \"").append(escapeJSON(player.getName())).append("\",\n");
        json.append("      \"score\": ").append(player.getScore()).append(",\n");
        json.append("      \"health\": ").append(player.getHealth()).append(",\n");
        json.append("      \"maxHealth\": ").append(player.getMaxHealth()).append(",\n");
        json.append("      \"currentRoom\": ");
        if (player.getCurrentRoom() != null) {
            json.append(player.getCurrentRoom().getId());
        } else {
            json.append("null");
        }
        json.append(",\n");
        
        // Caminho percorrido
        json.append("      \"path\": [\n");
        ArrayListCustom<Room> visitedRooms = player.getVisitedRooms();
        for (int i = 0; i < visitedRooms.size(); i++) {
            json.append("        ").append(visitedRooms.get(i).getId());
            if (i < visitedRooms.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("      ],\n");
        
        // Histórico do jogo
        json.append("      \"gameHistory\": [\n");
        ArrayListCustom<String> history = player.getGameHistory();
        for (int i = 0; i < history.size(); i++) {
            json.append("        \"").append(escapeJSON(history.get(i))).append("\"");
            if (i < history.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("      ],\n");
        
        // Turnos bloqueados e extras
        json.append("      \"turnsBlocked\": ").append(player.getTurnsBlocked()).append(",\n");
        json.append("      \"extraTurns\": ").append(player.getExtraTurns()).append(",\n");
        json.append("      \"isBlocked\": ").append(player.isBlocked()).append("\n");
        
        json.append("    }");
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
}
