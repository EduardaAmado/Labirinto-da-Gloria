package pt.labirinto.model;

/**
 * Representa um item no jogo.
 * Um item pode ser coletado pelo jogador e usado para resolver puzzles
 * ou desbloquear áreas do labirinto.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Item {
    
    private int id;
    private String name;
    private String description;
    private ItemType type;
    private boolean collectible;
    private boolean usable;
    private String useEffect;
    
    /**
     * Enumeração dos tipos de itens disponíveis.
     */
    public enum ItemType {
        KEY,
        TOOL,
        CONSUMABLE,
        QUEST_ITEM,
        TREASURE,
        OTHER
    }
    
    /**
     * Constrói um item vazio.
     */
    public Item() {
        this.collectible = true;
        this.usable = false;
        this.type = ItemType.OTHER;
    }
    
    /**
     * Constrói um item com ID, nome e descrição.
     * 
     * @param id o identificador único do item
     * @param name o nome do item
     * @param description a descrição do item
     */
    public Item(int id, String name, String description) {
        this();
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    /**
     * Retorna o ID do item.
     * 
     * @return o ID do item
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID do item.
     * 
     * @param id o ID do item
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna o nome do item.
     * 
     * @return o nome do item
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome do item.
     * 
     * @param name o nome do item
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição do item.
     * 
     * @return a descrição do item
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição do item.
     * 
     * @param description a descrição do item
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna o tipo do item.
     * 
     * @return o tipo do item
     */
    public ItemType getType() {
        return type;
    }
    
    /**
     * Define o tipo do item.
     * 
     * @param type o tipo do item
     */
    public void setType(ItemType type) {
        this.type = type;
    }
    
    /**
     * Verifica se o item pode ser coletado.
     * 
     * @return true se o item pode ser coletado
     */
    public boolean isCollectible() {
        return collectible;
    }
    
    /**
     * Define se o item pode ser coletado.
     * 
     * @param collectible true se o item pode ser coletado
     */
    public void setCollectible(boolean collectible) {
        this.collectible = collectible;
    }
    
    /**
     * Verifica se o item pode ser usado.
     * 
     * @return true se o item pode ser usado
     */
    public boolean isUsable() {
        return usable;
    }
    
    /**
     * Define se o item pode ser usado.
     * 
     * @param usable true se o item pode ser usado
     */
    public void setUsable(boolean usable) {
        this.usable = usable;
    }
    
    /**
     * Retorna o efeito de uso do item.
     * 
     * @return o efeito de uso
     */
    public String getUseEffect() {
        return useEffect;
    }
    
    /**
     * Define o efeito de uso do item.
     * 
     * @param useEffect o efeito de uso
     */
    public void setUseEffect(String useEffect) {
        this.useEffect = useEffect;
    }
}

