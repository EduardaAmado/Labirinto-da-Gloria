package pt.labirinto.model;

/**
 * Representa uma alavanca que pode estar presente em uma sala.
 * Uma alavanca pode ativar ou desativar mecanismos no labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Lever {
    
    private int id;
    private String name;
    private String description;
    private boolean activated;
    private String activationEffect;
    private String deactivationEffect;
    private int requiredItemId; // ID do item necessário para ativar (pode ser -1 se nenhum)
    
    /**
     * Constrói uma alavanca vazia.
     */
    public Lever() {
        this.activated = false;
        this.requiredItemId = -1; // -1 significa que nenhum item é necessário
    }
    
    /**
     * Constrói uma alavanca com ID, nome e descrição.
     * 
     * @param id o identificador único da alavanca
     * @param name o nome da alavanca
     * @param description a descrição da alavanca
     */
    public Lever(int id, String name, String description) {
        this();
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    /**
     * Ativa a alavanca.
     * 
     * @return true se a alavanca foi ativada
     */
    public boolean activate() {
        if (!activated) {
            this.activated = true;
            return true;
        }
        return false;
    }
    
    /**
     * Desativa a alavanca.
     * 
     * @return true se a alavanca foi desativada
     */
    public boolean deactivate() {
        if (activated) {
            this.activated = false;
            return true;
        }
        return false;
    }
    
    /**
     * Alterna o estado da alavanca (ativa/desativa).
     * 
     * @return o novo estado da alavanca
     */
    public boolean toggle() {
        if (activated) {
            deactivate();
        } else {
            activate();
        }
        return activated;
    }
    
    /**
     * Retorna o ID da alavanca.
     * 
     * @return o ID da alavanca
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID da alavanca.
     * 
     * @param id o ID da alavanca
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna o nome da alavanca.
     * 
     * @return o nome da alavanca
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome da alavanca.
     * 
     * @param name o nome da alavanca
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição da alavanca.
     * 
     * @return a descrição da alavanca
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição da alavanca.
     * 
     * @param description a descrição da alavanca
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Verifica se a alavanca está ativada.
     * 
     * @return true se a alavanca está ativada
     */
    public boolean isActivated() {
        return activated;
    }
    
    /**
     * Define se a alavanca está ativada.
     * 
     * @param activated true se a alavanca está ativada
     */
    public void setActivated(boolean activated) {
        this.activated = activated;
    }
    
    /**
     * Retorna o efeito de ativação da alavanca.
     * 
     * @return o efeito de ativação
     */
    public String getActivationEffect() {
        return activationEffect;
    }
    
    /**
     * Define o efeito de ativação da alavanca.
     * 
     * @param activationEffect o efeito de ativação
     */
    public void setActivationEffect(String activationEffect) {
        this.activationEffect = activationEffect;
    }
    
    /**
     * Retorna o efeito de desativação da alavanca.
     * 
     * @return o efeito de desativação
     */
    public String getDeactivationEffect() {
        return deactivationEffect;
    }
    
    /**
     * Define o efeito de desativação da alavanca.
     * 
     * @param deactivationEffect o efeito de desativação
     */
    public void setDeactivationEffect(String deactivationEffect) {
        this.deactivationEffect = deactivationEffect;
    }
    
    /**
     * Retorna o ID do item necessário para ativar a alavanca.
     * 
     * @return o ID do item necessário, ou -1 se nenhum item é necessário
     */
    public int getRequiredItemId() {
        return requiredItemId;
    }
    
    /**
     * Define o ID do item necessário para ativar a alavanca.
     * 
     * @param requiredItemId o ID do item necessário, ou -1 se nenhum item é necessário
     */
    public void setRequiredItemId(int requiredItemId) {
        this.requiredItemId = requiredItemId;
    }
}

