package pt.labirinto.model;

/**
 * Enumeração dos tipos de eventos que podem ocorrer nos corredores.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public enum EventType {
    
    /**
     * Concede um turno extra ao jogador.
     */
    EXTRA_TURN,
    
    /**
     * Troca a posição de dois jogadores.
     */
    SWAP_PLAYER,
    
    /**
     * Força o jogador a recuar para a sala anterior.
     */
    RETREAT,
    
    /**
     * Faz o jogador perder um ou mais turnos.
     */
    SKIP_TURNS,
    
    /**
     * Embaralha globalmente as posições dos jogadores.
     */
    GLOBAL_SHUFFLE,
    
    /**
     * Teleporta o jogador para uma sala aleatória.
     */
    TELEPORT,
    
    /**
     * Bloqueia o jogador temporariamente.
     */
    BLOCK_PLAYER,
    
    /**
     * Concede pontos ao jogador.
     */
    BONUS_POINTS,
    
    /**
     * Remove pontos do jogador.
     */
    PENALTY_POINTS,
    
    /**
     * Modifica a saúde do jogador.
     */
    HEALTH_MODIFIER,
    
    /**
     * Evento customizado definido pelo jogo.
     */
    CUSTOM
}

