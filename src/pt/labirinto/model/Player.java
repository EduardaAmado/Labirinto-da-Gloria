package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Representa o jogador no labirinto.
 * O jogador possui inventário, posição atual, estatísticas, bloqueios,
 * efeitos ativos e histórico do jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Player {
    
    private String name;
    private Room currentRoom;
    private ArrayListCustom<Room> visitedRooms; // Histórico de salas visitadas
    private ArrayListCustom<Item> inventory;
    private HashMapCustom<String, Integer> stats;
    private HashMapCustom<String, Object> activeEffects; // Efeitos ativos (ex: bloqueado, turnos extras)
    private ArrayListCustom<String> gameHistory; // Histórico de ações do jogador
    private int health;
    private int maxHealth;
    private int score;
    private int turnsBlocked; // Número de turnos bloqueados restantes
    private int extraTurns; // Número de turnos extras disponíveis
    private boolean isBlocked; // Se o jogador está bloqueado
    
    /**
     * Constrói um jogador com nome.
     * 
     * @param name o nome do jogador
     */
    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayListCustom<>();
        this.stats = new HashMapCustom<>();
        this.activeEffects = new HashMapCustom<>();
        this.visitedRooms = new ArrayListCustom<>();
        this.gameHistory = new ArrayListCustom<>();
        this.maxHealth = 100;
        this.health = maxHealth;
        this.score = 0;
        this.turnsBlocked = 0;
        this.extraTurns = 0;
        this.isBlocked = false;
    }
    
    /**
     * Retorna o nome do jogador.
     * 
     * @return o nome do jogador
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome do jogador.
     * 
     * @param name o nome do jogador
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a sala atual do jogador.
     * 
     * @return a sala atual
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }
    
    /**
     * Define a sala atual do jogador.
     * 
     * @param currentRoom a sala atual
     */
    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
    
    /**
     * Retorna o inventário do jogador.
     * 
     * @return o inventário do jogador
     */
    public ArrayListCustom<Item> getInventory() {
        return inventory;
    }
    
    /**
     * Retorna as estatísticas do jogador.
     * 
     * @return as estatísticas do jogador
     */
    public HashMapCustom<String, Integer> getStats() {
        return stats;
    }
    
    /**
     * Retorna a saúde atual do jogador.
     * 
     * @return a saúde atual
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Define a saúde atual do jogador.
     * 
     * @param health a saúde atual
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, maxHealth));
    }
    
    /**
     * Retorna a saúde máxima do jogador.
     * 
     * @return a saúde máxima
     */
    public int getMaxHealth() {
        return maxHealth;
    }
    
    /**
     * Define a saúde máxima do jogador.
     * 
     * @param maxHealth a saúde máxima
     */
    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }
    
    /**
     * Retorna a pontuação do jogador.
     * 
     * @return a pontuação
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Define a pontuação do jogador.
     * 
     * @param score a pontuação
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adiciona pontos à pontuação do jogador.
     * 
     * @param points os pontos a adicionar
     */
    public void addScore(int points) {
        this.score += points;
    }
    
    /**
     * Retorna o histórico de salas visitadas.
     * 
     * @return o histórico de salas visitadas
     */
    public ArrayListCustom<Room> getVisitedRooms() {
        return visitedRooms;
    }
    
    /**
     * Adiciona uma sala ao histórico de visitas.
     * 
     * @param room a sala visitada
     */
    public void addVisitedRoom(Room room) {
        if (room != null && !visitedRooms.contains(room)) {
            visitedRooms.add(room);
        }
    }
    
    /**
     * Verifica se o jogador já visitou uma sala.
     * 
     * @param room a sala a verificar
     * @return true se o jogador já visitou a sala
     */
    public boolean hasVisitedRoom(Room room) {
        return visitedRooms.contains(room);
    }
    
    /**
     * Retorna os efeitos ativos do jogador.
     * 
     * @return os efeitos ativos
     */
    public HashMapCustom<String, Object> getActiveEffects() {
        return activeEffects;
    }
    
    /**
     * Adiciona um efeito ativo ao jogador.
     * 
     * @param effectName o nome do efeito
     * @param effectValue o valor do efeito
     */
    public void addActiveEffect(String effectName, Object effectValue) {
        activeEffects.put(effectName, effectValue);
    }
    
    /**
     * Remove um efeito ativo do jogador.
     * 
     * @param effectName o nome do efeito a remover
     */
    public void removeActiveEffect(String effectName) {
        activeEffects.remove(effectName);
    }
    
    /**
     * Verifica se o jogador tem um efeito ativo.
     * 
     * @param effectName o nome do efeito
     * @return true se o jogador tem o efeito
     */
    public boolean hasActiveEffect(String effectName) {
        return activeEffects.containsKey(effectName);
    }
    
    /**
     * Retorna o histórico de ações do jogador.
     * 
     * @return o histórico de ações
     */
    public ArrayListCustom<String> getGameHistory() {
        return gameHistory;
    }
    
    /**
     * Adiciona uma entrada ao histórico do jogo.
     * 
     * @param entry a entrada a adicionar
     */
    public void addHistoryEntry(String entry) {
        if (entry != null && !entry.trim().isEmpty()) {
            gameHistory.add(entry);
        }
    }
    
    /**
     * Retorna o número de turnos bloqueados restantes.
     * 
     * @return o número de turnos bloqueados
     */
    public int getTurnsBlocked() {
        return turnsBlocked;
    }
    
    /**
     * Define o número de turnos bloqueados.
     * 
     * @param turnsBlocked o número de turnos bloqueados
     */
    public void setTurnsBlocked(int turnsBlocked) {
        this.turnsBlocked = Math.max(0, turnsBlocked);
        this.isBlocked = this.turnsBlocked > 0;
    }
    
    /**
     * Reduz o número de turnos bloqueados em 1.
     */
    public void decrementTurnsBlocked() {
        if (turnsBlocked > 0) {
            turnsBlocked--;
            if (turnsBlocked == 0) {
                isBlocked = false;
            }
        }
    }
    
    /**
     * Retorna o número de turnos extras disponíveis.
     * 
     * @return o número de turnos extras
     */
    public int getExtraTurns() {
        return extraTurns;
    }
    
    /**
     * Define o número de turnos extras.
     * 
     * @param extraTurns o número de turnos extras
     */
    public void setExtraTurns(int extraTurns) {
        this.extraTurns = Math.max(0, extraTurns);
    }
    
    /**
     * Adiciona turnos extras ao jogador.
     * 
     * @param turns o número de turnos a adicionar
     */
    public void addExtraTurns(int turns) {
        this.extraTurns += Math.max(0, turns);
    }
    
    /**
     * Usa um turno extra (reduz o contador).
     * 
     * @return true se havia turnos extras disponíveis
     */
    public boolean useExtraTurn() {
        if (extraTurns > 0) {
            extraTurns--;
            return true;
        }
        return false;
    }
    
    /**
     * Verifica se o jogador está bloqueado.
     * 
     * @return true se o jogador está bloqueado
     */
    public boolean isBlocked() {
        return isBlocked;
    }
    
    /**
     * Define se o jogador está bloqueado.
     * 
     * @param blocked true se o jogador está bloqueado
     */
    public void setBlocked(boolean blocked) {
        this.isBlocked = blocked;
        if (!blocked) {
            this.turnsBlocked = 0;
        }
    }
}

