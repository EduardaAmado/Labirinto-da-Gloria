package pt.labirinto.model;

/**
 * Representa um jogador controlado por IA (bot).
 * Um bot player herda todas as características de um Player normal,
 * mas possui uma estratégia que determina seu comportamento automático.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class BotPlayer extends Player {
    
    private BotStrategy strategy;
    private String difficulty; // Nível de dificuldade do bot (easy, medium, hard)
    private int decisionDelay; // Delay em milissegundos para simular tempo de decisão
    
    /**
     * Constrói um bot player com nome e estratégia.
     * 
     * @param name o nome do bot
     * @param strategy a estratégia de comportamento do bot
     */
    public BotPlayer(String name, BotStrategy strategy) {
        super(name);
        this.strategy = strategy;
        this.difficulty = "medium";
        this.decisionDelay = 500; // 500ms por padrão
    }
    
    /**
     * Constrói um bot player com nome, estratégia e dificuldade.
     * 
     * @param name o nome do bot
     * @param strategy a estratégia de comportamento do bot
     * @param difficulty o nível de dificuldade (easy, medium, hard)
     */
    public BotPlayer(String name, BotStrategy strategy, String difficulty) {
        this(name, strategy);
        this.difficulty = difficulty;
        setDifficultySettings(difficulty);
    }
    
    /**
     * Define as configurações baseadas na dificuldade.
     * 
     * @param difficulty o nível de dificuldade
     */
    private void setDifficultySettings(String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "easy":
                this.decisionDelay = 1000; // Decisões mais lentas
                break;
            case "medium":
                this.decisionDelay = 500;
                break;
            case "hard":
                this.decisionDelay = 200; // Decisões mais rápidas
                break;
            default:
                this.decisionDelay = 500;
        }
    }
    
    /**
     * Retorna a estratégia do bot.
     * 
     * @return a estratégia do bot
     */
    public BotStrategy getStrategy() {
        return strategy;
    }
    
    /**
     * Define a estratégia do bot.
     * 
     * @param strategy a estratégia do bot
     */
    public void setStrategy(BotStrategy strategy) {
        this.strategy = strategy;
    }
    
    /**
     * Retorna o nível de dificuldade do bot.
     * 
     * @return o nível de dificuldade
     */
    public String getDifficulty() {
        return difficulty;
    }
    
    /**
     * Define o nível de dificuldade do bot.
     * 
     * @param difficulty o nível de dificuldade
     */
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
        setDifficultySettings(difficulty);
    }
    
    /**
     * Retorna o delay de decisão em milissegundos.
     * 
     * @return o delay de decisão
     */
    public int getDecisionDelay() {
        return decisionDelay;
    }
    
    /**
     * Define o delay de decisão em milissegundos.
     * 
     * @param decisionDelay o delay de decisão
     */
    public void setDecisionDelay(int decisionDelay) {
        this.decisionDelay = Math.max(0, decisionDelay);
    }
    
    /**
     * Verifica se o bot é controlado por IA.
     * 
     * @return sempre true para BotPlayer
     */
    public boolean isBot() {
        return true;
    }
}

