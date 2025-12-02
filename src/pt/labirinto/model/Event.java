package pt.labirinto.model;

import pt.labirinto.structures.HashMapCustom;

/**
 * Representa um evento que pode ocorrer ao atravessar um corredor.
 * Um evento pode ter diferentes tipos e efeitos no jogo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Event {
    
    private int id;
    private EventType type;
    private String name;
    private String description;
    private HashMapCustom<String, Object> parameters;
    private boolean triggered;
    private int triggerCount;
    private int maxTriggers; // -1 para ilimitado
    
    /**
     * Constrói um evento vazio.
     */
    public Event() {
        this.parameters = new HashMapCustom<>();
        this.triggered = false;
        this.triggerCount = 0;
        this.maxTriggers = -1; // Ilimitado por padrão
    }
    
    /**
     * Constrói um evento com ID, tipo e nome.
     * 
     * @param id o identificador único do evento
     * @param type o tipo do evento
     * @param name o nome do evento
     */
    public Event(int id, EventType type, String name) {
        this();
        this.id = id;
        this.type = type;
        this.name = name;
    }
    
    /**
     * Dispara o evento.
     * 
     * @return true se o evento foi disparado com sucesso
     */
    public boolean trigger() {
        if (maxTriggers > 0 && triggerCount >= maxTriggers) {
            return false; // Evento já foi disparado o máximo de vezes
        }
        this.triggered = true;
        this.triggerCount++;
        return true;
    }
    
    /**
     * Reseta o estado do evento.
     */
    public void reset() {
        this.triggered = false;
        this.triggerCount = 0;
    }
    
    /**
     * Verifica se o evento pode ser disparado.
     * 
     * @return true se o evento pode ser disparado
     */
    public boolean canTrigger() {
        return maxTriggers < 0 || triggerCount < maxTriggers;
    }
    
    /**
     * Retorna o ID do evento.
     * 
     * @return o ID do evento
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID do evento.
     * 
     * @param id o ID do evento
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna o tipo do evento.
     * 
     * @return o tipo do evento
     */
    public EventType getType() {
        return type;
    }
    
    /**
     * Define o tipo do evento.
     * 
     * @param type o tipo do evento
     */
    public void setType(EventType type) {
        this.type = type;
    }
    
    /**
     * Retorna o nome do evento.
     * 
     * @return o nome do evento
     */
    public String getName() {
        return name;
    }
    
    /**
     * Define o nome do evento.
     * 
     * @param name o nome do evento
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Retorna a descrição do evento.
     * 
     * @return a descrição do evento
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição do evento.
     * 
     * @param description a descrição do evento
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna os parâmetros do evento.
     * 
     * @return os parâmetros do evento
     */
    public HashMapCustom<String, Object> getParameters() {
        return parameters;
    }
    
    /**
     * Define um parâmetro do evento.
     * 
     * @param key a chave do parâmetro
     * @param value o valor do parâmetro
     */
    public void setParameter(String key, Object value) {
        this.parameters.put(key, value);
    }
    
    /**
     * Retorna um parâmetro do evento.
     * 
     * @param key a chave do parâmetro
     * @return o valor do parâmetro, ou null se não encontrado
     */
    public Object getParameter(String key) {
        return this.parameters.get(key);
    }
    
    /**
     * Verifica se o evento foi disparado.
     * 
     * @return true se o evento foi disparado
     */
    public boolean isTriggered() {
        return triggered;
    }
    
    /**
     * Define se o evento foi disparado.
     * 
     * @param triggered true se o evento foi disparado
     */
    public void setTriggered(boolean triggered) {
        this.triggered = triggered;
    }
    
    /**
     * Retorna o número de vezes que o evento foi disparado.
     * 
     * @return o número de disparos
     */
    public int getTriggerCount() {
        return triggerCount;
    }
    
    /**
     * Retorna o número máximo de disparos permitidos.
     * 
     * @return o número máximo de disparos, ou -1 se ilimitado
     */
    public int getMaxTriggers() {
        return maxTriggers;
    }
    
    /**
     * Define o número máximo de disparos permitidos.
     * 
     * @param maxTriggers o número máximo de disparos, ou -1 para ilimitado
     */
    public void setMaxTriggers(int maxTriggers) {
        this.maxTriggers = maxTriggers;
    }
}

