package pt.labirinto.app;

import pt.labirinto.engine.GameEngine;
import pt.labirinto.engine.RandomBotStrategy;
import pt.labirinto.engine.HeuristicBotStrategy;
import pt.labirinto.model.BotStrategy;
import pt.labirinto.io.MapIO;
import pt.labirinto.io.MapEditorCLI;
import pt.labirinto.model.*;
import pt.labirinto.structures.ArrayListCustom;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Classe principal do jogo Labirinto da Glória.
 * Ponto de entrada da aplicação com menu inicial.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Main {
    
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static MapIO mapIO = new MapIO();
    
    /**
     * Método principal que inicia o jogo.
     * 
     * @param args argumentos da linha de comando
     */
    public static void main(String[] args) {
        showWelcomeScreen();
        
        boolean running = true;
        while (running) {
            showMainMenu();
            String choice = readLine().trim();
            
            switch (choice) {
                case "1":
                    startManualGame();
                    break;
                case "2":
                    startAutomaticGame();
                    break;
                case "3":
                    startMapEditor();
                    break;
                case "4":
                    analyzeReport();
                    break;
                case "0":
                case "sair":
                    running = false;
                    System.out.println("\nObrigado por jogar Labirinto da Glória!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
                    waitForEnter();
                    break;
            }
        }
    }
    
    /**
     * Mostra a tela de boas-vindas.
     */
    private static void showWelcomeScreen() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║              🎮 LABIRINTO DA GLÓRIA 🎮                  ║");
        System.out.println("║                                                          ║");
        System.out.println("║         Um jogo de aventura e estratégia                ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        waitForEnter();
    }
    
    /**
     * Mostra o menu principal.
     */
    private static void showMainMenu() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    MENU PRINCIPAL                       ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        System.out.println("1. Jogar (Manual)");
        System.out.println("2. Jogar (Automático)");
        System.out.println("3. Editor de Mapas");
        System.out.println("4. Analisar Relatório");
        System.out.println("0. Sair");
        System.out.print("\nEscolha uma opção: ");
    }
    
    /**
     * Inicia um jogo manual.
     */
    private static void startManualGame() {
        try {
            // Carregar mapa
            System.out.print("\nCaminho do mapa (ex: resources/maps/example_map_1.json): ");
            String mapPath = readLine().trim();
            
            if (mapPath.isEmpty()) {
                mapPath = "resources/maps/example_map_1.json";
            }
            
            Labyrinth labyrinth = mapIO.loadLabyrinth(mapPath);
            System.out.println("Mapa carregado: " + labyrinth.getName());
            
            // Criar jogadores
            ArrayListCustom<Player> humanPlayers = new ArrayListCustom<>();
            ArrayListCustom<BotPlayer> botPlayers = new ArrayListCustom<>();
            
            System.out.print("\nNúmero de jogadores humanos (1-4): ");
            int numHumans = Integer.parseInt(readLine().trim());
            numHumans = Math.max(1, Math.min(4, numHumans));
            
            for (int i = 0; i < numHumans; i++) {
                System.out.print("Nome do jogador " + (i + 1) + ": ");
                String name = readLine().trim();
                if (name.isEmpty()) {
                    name = "Jogador " + (i + 1);
                }
                humanPlayers.add(new Player(name));
            }
            
            System.out.print("\nNúmero de bots (0-3): ");
            int numBots = Integer.parseInt(readLine().trim());
            numBots = Math.max(0, Math.min(3, numBots));
            
            for (int i = 0; i < numBots; i++) {
                System.out.print("Nome do bot " + (i + 1) + ": ");
                String name = readLine().trim();
                if (name.isEmpty()) {
                    name = "Bot " + (i + 1);
                }
                
                System.out.print("Estratégia (1=Aleatória, 2=Heurística): ");
                String strategyChoice = readLine().trim();
                BotStrategy strategy;
                if (strategyChoice.equals("2")) {
                    strategy = new HeuristicBotStrategy();
                } else {
                    strategy = new RandomBotStrategy();
                }
                
                botPlayers.add(new BotPlayer(name, strategy));
            }
            
            // Inicializar jogo
            GameEngine gameEngine = new GameEngine();
            gameEngine.initializeGame(labyrinth, humanPlayers, botPlayers);
            
            // Iniciar CLI
            CLIManager cliManager = new CLIManager(gameEngine);
            cliManager.startManualGame();
            
        } catch (Exception e) {
            System.out.println("\nErro ao iniciar jogo: " + e.getMessage());
            e.printStackTrace();
            waitForEnter();
        }
    }
    
    /**
     * Inicia um jogo automático (apenas bots).
     */
    private static void startAutomaticGame() {
        try {
            // Carregar mapa
            System.out.print("\nCaminho do mapa (ex: resources/maps/example_map_1.json): ");
            String mapPath = readLine().trim();
            
            if (mapPath.isEmpty()) {
                mapPath = "resources/maps/example_map_1.json";
            }
            
            Labyrinth labyrinth = mapIO.loadLabyrinth(mapPath);
            System.out.println("Mapa carregado: " + labyrinth.getName());
            
            // Criar apenas bots
            ArrayListCustom<BotPlayer> botPlayers = new ArrayListCustom<>();
            
            System.out.print("\nNúmero de bots (2-4): ");
            int numBots = Integer.parseInt(readLine().trim());
            numBots = Math.max(2, Math.min(4, numBots));
            
            for (int i = 0; i < numBots; i++) {
                System.out.print("Nome do bot " + (i + 1) + ": ");
                String name = readLine().trim();
                if (name.isEmpty()) {
                    name = "Bot " + (i + 1);
                }
                
                System.out.print("Estratégia (1=Aleatória, 2=Heurística): ");
                String strategyChoice = readLine().trim();
                BotStrategy strategy;
                if (strategyChoice.equals("2")) {
                    strategy = new HeuristicBotStrategy();
                } else {
                    strategy = new RandomBotStrategy();
                }
                
                botPlayers.add(new BotPlayer(name, strategy));
            }
            
            // Inicializar jogo
            GameEngine gameEngine = new GameEngine();
            gameEngine.initializeGame(labyrinth, null, botPlayers);
            
            // Iniciar CLI
            CLIManager cliManager = new CLIManager(gameEngine);
            cliManager.startAutomaticGame();
            
        } catch (Exception e) {
            System.out.println("\nErro ao iniciar jogo: " + e.getMessage());
            e.printStackTrace();
            waitForEnter();
        }
    }
    
    /**
     * Inicia o editor de mapas.
     */
    private static void startMapEditor() {
        System.out.println("\nIniciando editor de mapas...\n");
        MapEditorCLI editor = new MapEditorCLI();
        editor.start();
    }
    
    /**
     * Analisa um relatório existente.
     */
    private static void analyzeReport() {
        System.out.print("\nCaminho do ficheiro de relatório: ");
        String filePath = readLine().trim();
        
        if (filePath.isEmpty()) {
            System.out.println("Caminho inválido!");
            waitForEnter();
            return;
        }
        
        pt.labirinto.io.ReportWriter reportWriter = new pt.labirinto.io.ReportWriter();
        reportWriter.analyzeReport(filePath);
    }
    
    /**
     * Limpa a tela (simula).
     */
    private static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    /**
     * Lê uma linha do console.
     */
    private static String readLine() {
        try {
            return reader.readLine();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Aguarda o usuário pressionar ENTER.
     */
    private static void waitForEnter() {
        System.out.print("\nPressione ENTER para continuar...");
        readLine();
    }
}
