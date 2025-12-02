package pt.labirinto.engine;

/**
 * Enumeração dos possíveis estados do jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public enum GameState {
    
    /**
     * Estado inicial do jogo, mostrando o menu principal.
     */
    MENU,
    
    /**
     * Estado em que o jogo está sendo jogado.
     */
    PLAYING,
    
    /**
     * Estado em que o jogo está pausado.
     */
    PAUSED,
    
    /**
     * Estado em que o jogo foi concluído com sucesso.
     */
    VICTORY,
    
    /**
     * Estado em que o jogo terminou em derrota.
     */
    DEFEAT,
    
    /**
     * Estado em que o jogo foi encerrado.
     */
    EXIT
}

