package pt.labirinto.engine;

import pt.labirinto.model.Player;
import pt.labirinto.model.Room;

/**
 * Gerencia as regras do jogo.
 * Define as condições de vitória, derrota e outras regras
 * que governam o comportamento do jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class GameRules {
    
    private int maxMoves;
    private boolean timeLimitEnabled;
    private int timeLimitSeconds;
    private boolean healthSystemEnabled;
    
    /**
     * Constrói um conjunto de regras padrão.
     */
    public GameRules() {
        this.maxMoves = -1; // -1 significa sem limite
        this.timeLimitEnabled = false;
        this.timeLimitSeconds = 0;
        this.healthSystemEnabled = true;
    }
    
    /**
     * Verifica se o jogador pode mover-se para uma sala.
     * 
     * @param player o jogador
     * @param targetRoom a sala de destino
     * @return true se o movimento é permitido
     */
    public boolean canMoveToRoom(Player player, Room targetRoom) {
        if (targetRoom == null) {
            return false;
        }
        
        if (targetRoom.isLocked()) {
            // Verificar se o jogador tem a chave necessária
            // Lógica será implementada aqui
            return false;
        }
        
        return true;
    }
    
    /**
     * Verifica se o jogador perdeu o jogo.
     * 
     * @param player o jogador
     * @return true se o jogador perdeu
     */
    public boolean hasPlayerLost(Player player) {
        if (healthSystemEnabled && player.getHealth() <= 0) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Verifica se o jogador venceu o jogo.
     * 
     * @param player o jogador
     * @param exitRoom a sala de saída
     * @return true se o jogador venceu
     */
    public boolean hasPlayerWon(Player player, Room exitRoom) {
        if (player.getCurrentRoom() == exitRoom) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Retorna o número máximo de movimentos permitidos.
     * 
     * @return o número máximo de movimentos, ou -1 se ilimitado
     */
    public int getMaxMoves() {
        return maxMoves;
    }
    
    /**
     * Define o número máximo de movimentos permitidos.
     * 
     * @param maxMoves o número máximo de movimentos, ou -1 para ilimitado
     */
    public void setMaxMoves(int maxMoves) {
        this.maxMoves = maxMoves;
    }
    
    /**
     * Verifica se o limite de tempo está habilitado.
     * 
     * @return true se o limite de tempo está habilitado
     */
    public boolean isTimeLimitEnabled() {
        return timeLimitEnabled;
    }
    
    /**
     * Define se o limite de tempo está habilitado.
     * 
     * @param timeLimitEnabled true para habilitar o limite de tempo
     */
    public void setTimeLimitEnabled(boolean timeLimitEnabled) {
        this.timeLimitEnabled = timeLimitEnabled;
    }
    
    /**
     * Retorna o limite de tempo em segundos.
     * 
     * @return o limite de tempo em segundos
     */
    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }
    
    /**
     * Define o limite de tempo em segundos.
     * 
     * @param timeLimitSeconds o limite de tempo em segundos
     */
    public void setTimeLimitSeconds(int timeLimitSeconds) {
        this.timeLimitSeconds = timeLimitSeconds;
    }
    
    /**
     * Verifica se o sistema de saúde está habilitado.
     * 
     * @return true se o sistema de saúde está habilitado
     */
    public boolean isHealthSystemEnabled() {
        return healthSystemEnabled;
    }
    
    /**
     * Define se o sistema de saúde está habilitado.
     * 
     * @param healthSystemEnabled true para habilitar o sistema de saúde
     */
    public void setHealthSystemEnabled(boolean healthSystemEnabled) {
        this.healthSystemEnabled = healthSystemEnabled;
    }
}

