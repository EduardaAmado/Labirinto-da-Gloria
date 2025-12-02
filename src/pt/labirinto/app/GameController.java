package pt.labirinto.app;

import pt.labirinto.engine.GameEngine;
import pt.labirinto.engine.GameState;
import pt.labirinto.io.MapIO;
import pt.labirinto.model.Labyrinth;
import pt.labirinto.model.Player;

/**
 * Controlador principal do jogo.
 * Gerencia o fluxo do jogo e a interação com o utilizador.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class GameController {
    
    private GameEngine gameEngine;
    private MapIO mapIO;
    
    /**
     * Constrói um controlador de jogo.
     */
    public GameController() {
        this.gameEngine = new GameEngine();
        this.mapIO = new MapIO();
    }
    
    /**
     * Inicia o jogo.
     */
    public void start() {
        // Lógica de inicialização será implementada aqui
        System.out.println("Iniciando jogo...");
        
        // Exemplo de inicialização
        // Labyrinth labyrinth = mapIO.loadLabyrinth("resources/maps/default.map");
        // Player player = new Player("Jogador");
        // gameEngine.initialize(labyrinth, player);
        
        gameLoop();
    }
    
    /**
     * Loop principal do jogo.
     */
    private void gameLoop() {
        while (gameEngine.isRunning()) {
            GameState state = gameEngine.getGameState();
            
            switch (state) {
                case MENU:
                    showMenu();
                    break;
                case PLAYING:
                    processGameTurn();
                    break;
                case PAUSED:
                    showPauseMenu();
                    break;
                case VICTORY:
                    showVictoryScreen();
                    break;
                case DEFEAT:
                    showDefeatScreen();
                    break;
                case EXIT:
                    return;
            }
        }
    }
    
    /**
     * Mostra o menu principal.
     */
    private void showMenu() {
        // Implementação será adicionada aqui
        System.out.println("Menu principal");
    }
    
    /**
     * Processa um turno do jogo.
     */
    private void processGameTurn() {
        // Implementação será adicionada aqui
        System.out.println("Processando turno...");
    }
    
    /**
     * Mostra o menu de pausa.
     */
    private void showPauseMenu() {
        // Implementação será adicionada aqui
        System.out.println("Jogo pausado");
    }
    
    /**
     * Mostra a tela de vitória.
     */
    private void showVictoryScreen() {
        // Implementação será adicionada aqui
        System.out.println("Parabéns! Você venceu!");
    }
    
    /**
     * Mostra a tela de derrota.
     */
    private void showDefeatScreen() {
        // Implementação será adicionada aqui
        System.out.println("Game Over!");
    }
}

