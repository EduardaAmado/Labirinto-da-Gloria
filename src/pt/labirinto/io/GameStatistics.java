package pt.labirinto.io;

import pt.labirinto.model.Event;
import pt.labirinto.model.EventType;
import pt.labirinto.model.Player;
import pt.labirinto.model.Puzzle;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Rastreia estatísticas do jogo durante a partida.
 * Armazena informações sobre eventos, puzzles, turnos e ações dos jogadores.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class GameStatistics {
    
    private HashMapCustom<String, PlayerStats> playerStats;
    private HashMapCustom<EventType, Integer> eventsByType;
    private int totalTurns;
    
    /**
     * Constrói um rastreador de estatísticas.
     */
    public GameStatistics() {
        this.playerStats = new HashMapCustom<>();
        this.eventsByType = new HashMapCustom<>();
        this.totalTurns = 0;
    }
    
    /**
     * Registra um jogador nas estatísticas.
     */
    public void registerPlayer(Player player) {
        if (player != null && !playerStats.containsKey(player.getName())) {
            playerStats.put(player.getName(), new PlayerStats(player.getName()));
        }
    }
    
    /**
     * Registra um evento ativado.
     */
    public void recordEvent(Player player, Event event) {
        if (event != null) {
            EventType type = event.getType();
            Integer count = eventsByType.get(type);
            eventsByType.put(type, (count != null ? count : 0) + 1);
            
            if (player != null) {
                PlayerStats stats = playerStats.get(player.getName());
                if (stats != null) {
                    stats.addEvent(event);
                }
            }
        }
    }
    
    /**
     * Registra uma tentativa de resolver puzzle.
     */
    public void recordPuzzleAttempt(Player player, Puzzle puzzle, boolean correct) {
        if (player != null && puzzle != null) {
            PlayerStats stats = playerStats.get(player.getName());
            if (stats != null) {
                stats.addPuzzleAttempt(puzzle, correct);
            }
        }
    }
    
    /**
     * Registra um turno.
     */
    public void recordTurn() {
        totalTurns++;
    }
    
    /**
     * Retorna as estatísticas de um jogador.
     */
    public PlayerStats getPlayerStats(String playerName) {
        return playerStats.get(playerName);
    }
    
    /**
     * Retorna o número de eventos por tipo.
     */
    public HashMapCustom<EventType, Integer> getEventsByType() {
        return eventsByType;
    }
    
    /**
     * Retorna o número total de turnos.
     */
    public int getTotalTurns() {
        return totalTurns;
    }
    
    /**
     * Classe interna para estatísticas de um jogador.
     */
    public static class PlayerStats {
        private String playerName;
        private ArrayListCustom<Event> events;
        private ArrayListCustom<PuzzleAttempt> puzzleAttempts;
        private int turnsBlocked;
        private int extraTurns;
        
        public PlayerStats(String playerName) {
            this.playerName = playerName;
            this.events = new ArrayListCustom<>();
            this.puzzleAttempts = new ArrayListCustom<>();
            this.turnsBlocked = 0;
            this.extraTurns = 0;
        }
        
        public void addEvent(Event event) {
            events.add(event);
        }
        
        public void addPuzzleAttempt(Puzzle puzzle, boolean correct) {
            puzzleAttempts.add(new PuzzleAttempt(puzzle, correct));
        }
        
        public void addTurnsBlocked(int turns) {
            this.turnsBlocked += turns;
        }
        
        public void addExtraTurns(int turns) {
            this.extraTurns += turns;
        }
        
        public String getPlayerName() {
            return playerName;
        }
        
        public ArrayListCustom<Event> getEvents() {
            return events;
        }
        
        public ArrayListCustom<PuzzleAttempt> getPuzzleAttempts() {
            return puzzleAttempts;
        }
        
        public int getTurnsBlocked() {
            return turnsBlocked;
        }
        
        public int getExtraTurns() {
            return extraTurns;
        }
        
        public double getPuzzleAccuracy() {
            if (puzzleAttempts.isEmpty()) {
                return 0.0;
            }
            int correct = 0;
            for (int i = 0; i < puzzleAttempts.size(); i++) {
                if (puzzleAttempts.get(i).isCorrect()) {
                    correct++;
                }
            }
            return (correct * 100.0) / puzzleAttempts.size();
        }
    }
    
    /**
     * Classe interna para tentativa de puzzle.
     */
    public static class PuzzleAttempt {
        private Puzzle puzzle;
        private boolean correct;
        
        public PuzzleAttempt(Puzzle puzzle, boolean correct) {
            this.puzzle = puzzle;
            this.correct = correct;
        }
        
        public Puzzle getPuzzle() {
            return puzzle;
        }
        
        public boolean isCorrect() {
            return correct;
        }
    }
}

