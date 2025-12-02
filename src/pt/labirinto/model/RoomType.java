package pt.labirinto.model;

/**
 * Enumeração dos tipos de salas disponíveis no labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public enum RoomType {
    
    /**
     * Sala de entrada do labirinto.
     */
    ENTRY,
    
    /**
     * Sala normal sem características especiais.
     */
    NORMAL,
    
    /**
     * Sala com alavanca que pode ativar/desativar mecanismos.
     */
    LEVER,
    
    /**
     * Sala com puzzle que deve ser resolvido.
     */
    PUZZLE,
    
    /**
     * Sala central do labirinto (ponto de referência).
     */
    CENTER
}

