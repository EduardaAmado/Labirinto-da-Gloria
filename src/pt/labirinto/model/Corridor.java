package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;

/**
 * Representa um corredor que conecta duas salas no labirinto.
 * Um corredor pode ter condições para ser atravessado e múltiplos eventos
 * que podem ocorrer ao atravessá-lo.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Corridor {
    
    private int id;
    private Room fromRoom;
    private Room toRoom;
    private String direction;
    private boolean bidirectional;
    private boolean blocked;
    private String blockReason;
    private int weight;
    private ArrayListCustom<Event> events; // Eventos que podem ocorrer ao atravessar
    
    /**
     * Constrói um corredor vazio.
     */
    public Corridor() {
        this.bidirectional = true;
        this.blocked = false;
        this.weight = 1;
        this.events = new ArrayListCustom<>();
    }
    
    /**
     * Constrói um corredor conectando duas salas.
     * 
     * @param id o identificador único do corredor
     * @param fromRoom a sala de origem
     * @param toRoom a sala de destino
     * @param direction a direção do corredor (norte, sul, este, oeste, etc.)
     */
    public Corridor(int id, Room fromRoom, Room toRoom, String direction) {
        this();
        this.id = id;
        this.fromRoom = fromRoom;
        this.toRoom = toRoom;
        this.direction = direction;
    }
    
    /**
     * Retorna o ID do corredor.
     * 
     * @return o ID do corredor
     */
    public int getId() {
        return id;
    }
    
    /**
     * Define o ID do corredor.
     * 
     * @param id o ID do corredor
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Retorna a sala de origem.
     * 
     * @return a sala de origem
     */
    public Room getFromRoom() {
        return fromRoom;
    }
    
    /**
     * Define a sala de origem.
     * 
     * @param fromRoom a sala de origem
     */
    public void setFromRoom(Room fromRoom) {
        this.fromRoom = fromRoom;
    }
    
    /**
     * Retorna a sala de destino.
     * 
     * @return a sala de destino
     */
    public Room getToRoom() {
        return toRoom;
    }
    
    /**
     * Define a sala de destino.
     * 
     * @param toRoom a sala de destino
     */
    public void setToRoom(Room toRoom) {
        this.toRoom = toRoom;
    }
    
    /**
     * Retorna a direção do corredor.
     * 
     * @return a direção do corredor
     */
    public String getDirection() {
        return direction;
    }
    
    /**
     * Define a direção do corredor.
     * 
     * @param direction a direção do corredor
     */
    public void setDirection(String direction) {
        this.direction = direction;
    }
    
    /**
     * Verifica se o corredor é bidirecional.
     * 
     * @return true se o corredor é bidirecional
     */
    public boolean isBidirectional() {
        return bidirectional;
    }
    
    /**
     * Define se o corredor é bidirecional.
     * 
     * @param bidirectional true se o corredor é bidirecional
     */
    public void setBidirectional(boolean bidirectional) {
        this.bidirectional = bidirectional;
    }
    
    /**
     * Verifica se o corredor está bloqueado.
     * 
     * @return true se o corredor está bloqueado
     */
    public boolean isBlocked() {
        return blocked;
    }
    
    /**
     * Define se o corredor está bloqueado.
     * 
     * @param blocked true se o corredor está bloqueado
     */
    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
    
    /**
     * Retorna a razão do bloqueio do corredor.
     * 
     * @return a razão do bloqueio
     */
    public String getBlockReason() {
        return blockReason;
    }
    
    /**
     * Define a razão do bloqueio do corredor.
     * 
     * @param blockReason a razão do bloqueio
     */
    public void setBlockReason(String blockReason) {
        this.blockReason = blockReason;
    }
    
    /**
     * Retorna o peso do corredor (para algoritmos de caminho).
     * 
     * @return o peso do corredor
     */
    public int getWeight() {
        return weight;
    }
    
    /**
     * Define o peso do corredor.
     * 
     * @param weight o peso do corredor
     */
    public void setWeight(int weight) {
        this.weight = weight;
    }
    
    /**
     * Retorna a lista de eventos do corredor.
     * 
     * @return a lista de eventos
     */
    public ArrayListCustom<Event> getEvents() {
        return events;
    }
    
    /**
     * Adiciona um evento ao corredor.
     * 
     * @param event o evento a ser adicionado
     */
    public void addEvent(Event event) {
        if (event != null) {
            events.add(event);
        }
    }
    
    /**
     * Remove um evento do corredor.
     * 
     * @param event o evento a ser removido
     * @return true se o evento foi removido
     */
    public boolean removeEvent(Event event) {
        return events.remove(event);
    }
    
    /**
     * Remove um evento do corredor pelo ID.
     * 
     * @param eventId o ID do evento a ser removido
     * @return true se o evento foi removido
     */
    public boolean removeEventById(int eventId) {
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            if (event.getId() == eventId) {
                events.remove(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Retorna um evento pelo ID.
     * 
     * @param eventId o ID do evento
     * @return o evento, ou null se não encontrado
     */
    public Event getEventById(int eventId) {
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            if (event.getId() == eventId) {
                return event;
            }
        }
        return null;
    }
    
    /**
     * Verifica se o corredor tem eventos.
     * 
     * @return true se o corredor tem eventos
     */
    public boolean hasEvents() {
        return !events.isEmpty();
    }
    
    /**
     * Retorna o número de eventos no corredor.
     * 
     * @return o número de eventos
     */
    public int getEventCount() {
        return events.size();
    }
}

