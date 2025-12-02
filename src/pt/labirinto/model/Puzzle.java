package pt.labirinto.model;

/**
 * Representa um puzzle que pode estar presente em uma sala.
 * Um puzzle deve ser resolvido para progredir no jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Puzzle {
    
    private int id;
    private String name;
    private String description;
    private String question;
    private String solution;
    private boolean solved;
    private int rewardPoints;
    private String hint;
    
    /**
     * Constrói um puzzle vazio.
     */
    public Puzzle() {
        this.solved = false;
        this.rewardPoints = 0;
    }
    
    /**
     * Constrói um puzzle com ID, nome e descrição.
     * 
     * @param id o identificador único do puzzle
     * @param name o nome do puzzle
     * @param description a descrição do puzzle
     */
    public Puzzle(int id, String name, String description) {
        this();
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    /**
     * Verifica se a resposta fornecida está correta.
     * 
     * @param answer a resposta a ser verificada
     * @return true se a resposta está correta
     */
    public boolean checkSolution(String answer) {
        if (answer == null || solution == null) {
            return false;
        }
        boolean correct = solution.equalsIgnoreCase(answer.trim());
        if (correct) {
            this.solved = true;
        }
        return correct;
    }
    
    /**
     * Retorna o ID do puzzle.
     * 
     * @return o ID do puzzle
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID do puzzle.
     * 
     * @param id o ID do puzzle
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna o nome do puzzle.
     * 
     * @return o nome do puzzle
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome do puzzle.
     * 
     * @param name o nome do puzzle
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição do puzzle.
     * 
     * @return a descrição do puzzle
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição do puzzle.
     * 
     * @param description a descrição do puzzle
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna a pergunta do puzzle.
     * 
     * @return a pergunta do puzzle
     */
    public String getQuestion() {
        return question;
    }
    
    /**
     * Define a pergunta do puzzle.
     * 
     * @param question a pergunta do puzzle
     */
    public void setQuestion(String question) {
        this.question = question;
    }
    
    /**
     * Retorna a solução do puzzle.
     * 
     * @return a solução do puzzle
     */
    public String getSolution() {
        return solution;
    }
    
    /**
     * Define a solução do puzzle.
     * 
     * @param solution a solução do puzzle
     */
    public void setSolution(String solution) {
        this.solution = solution;
    }
    
    /**
     * Verifica se o puzzle foi resolvido.
     * 
     * @return true se o puzzle foi resolvido
     */
    public boolean isSolved() {
        return solved;
    }
    
    /**
     * Define se o puzzle foi resolvido.
     * 
     * @param solved true se o puzzle foi resolvido
     */
    public void setSolved(boolean solved) {
        this.solved = solved;
    }
    
    /**
     * Retorna os pontos de recompensa por resolver o puzzle.
     * 
     * @return os pontos de recompensa
     */
    public int getRewardPoints() {
        return rewardPoints;
    }
    
    /**
     * Define os pontos de recompensa por resolver o puzzle.
     * 
     * @param rewardPoints os pontos de recompensa
     */
    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }
    
    /**
     * Retorna a dica do puzzle.
     * 
     * @return a dica do puzzle
     */
    public String getHint() {
        return hint;
    }
    
    /**
     * Define a dica do puzzle.
     * 
     * @param hint a dica do puzzle
     */
    public void setHint(String hint) {
        this.hint = hint;
    }
}

