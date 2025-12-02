package pt.labirinto.model;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Representa um relatório sobre o estado do jogo ou de um jogador.
 * Um relatório pode conter estatísticas, histórico de ações, e outras informações.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Report {
    
    private String title;
    private String description;
    private long timestamp;
    private ReportType type;
    private HashMapCustom<String, Object> data;
    private ArrayListCustom<String> entries;
    
    /**
     * Enumeração dos tipos de relatórios disponíveis.
     */
    public enum ReportType {
        /**
         * Relatório de jogo completo.
         */
        GAME_REPORT,
        
        /**
         * Relatório de jogador.
         */
        PLAYER_REPORT,
        
        /**
         * Relatório de turno.
         */
        TURN_REPORT,
        
        /**
         * Relatório de estatísticas.
         */
        STATISTICS_REPORT,
        
        /**
         * Relatório de erro ou exceção.
         */
        ERROR_REPORT,
        
        /**
         * Relatório customizado.
         */
        CUSTOM
    }
    
    /**
     * Constrói um relatório vazio.
     */
    public Report() {
        this.data = new HashMapCustom<>();
        this.entries = new ArrayListCustom<>();
        this.timestamp = System.currentTimeMillis();
        this.type = ReportType.CUSTOM;
    }
    
    /**
     * Constrói um relatório com título e tipo.
     * 
     * @param title o título do relatório
     * @param type o tipo do relatório
     */
    public Report(String title, ReportType type) {
        this();
        this.title = title;
        this.type = type;
    }
    
    /**
     * Adiciona uma entrada ao relatório.
     * 
     * @param entry a entrada a adicionar
     */
    public void addEntry(String entry) {
        if (entry != null && !entry.trim().isEmpty()) {
            entries.add(entry);
        }
    }
    
    /**
     * Adiciona um dado ao relatório.
     * 
     * @param key a chave do dado
     * @param value o valor do dado
     */
    public void addData(String key, Object value) {
        if (key != null && !key.trim().isEmpty()) {
            data.put(key, value);
        }
    }
    
    /**
     * Retorna o título do relatório.
     * 
     * @return o título do relatório
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Define o título do relatório.
     * 
     * @param title o título do relatório
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Retorna a descrição do relatório.
     * 
     * @return a descrição do relatório
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Define a descrição do relatório.
     * 
     * @param description a descrição do relatório
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Retorna o timestamp do relatório.
     * 
     * @return o timestamp em milissegundos
     */
    public long getTimestamp() {
        return timestamp;
    }
    
    /**
     * Define o timestamp do relatório.
     * 
     * @param timestamp o timestamp em milissegundos
     */
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    /**
     * Retorna o tipo do relatório.
     * 
     * @return o tipo do relatório
     */
    public ReportType getType() {
        return type;
    }
    
    /**
     * Define o tipo do relatório.
     * 
     * @param type o tipo do relatório
     */
    public void setType(ReportType type) {
        this.type = type;
    }
    
    /**
     * Retorna os dados do relatório.
     * 
     * @return os dados do relatório
     */
    public HashMapCustom<String, Object> getData() {
        return data;
    }
    
    /**
     * Retorna um dado específico do relatório.
     * 
     * @param key a chave do dado
     * @return o valor do dado, ou null se não encontrado
     */
    public Object getData(String key) {
        return data.get(key);
    }
    
    /**
     * Retorna as entradas do relatório.
     * 
     * @return as entradas do relatório
     */
    public ArrayListCustom<String> getEntries() {
        return entries;
    }
    
    /**
     * Gera uma representação em texto do relatório.
     * 
     * @return o relatório formatado como string
     */
    public String generateTextReport() {
        StringBuilder sb = new StringBuilder();
        
        if (title != null) {
            sb.append("=== ").append(title).append(" ===\n");
        }
        
        if (description != null) {
            sb.append(description).append("\n\n");
        }
        
        sb.append("Tipo: ").append(type).append("\n");
        sb.append("Timestamp: ").append(timestamp).append("\n\n");
        
        if (!data.isEmpty()) {
            sb.append("Dados:\n");
            // Iterar sobre os dados seria necessário aqui
            sb.append("  [Dados disponíveis]\n\n");
        }
        
        if (!entries.isEmpty()) {
            sb.append("Entradas:\n");
            for (int i = 0; i < entries.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(entries.get(i)).append("\n");
            }
        }
        
        return sb.toString();
    }
    
    /**
     * Limpa todos os dados e entradas do relatório.
     */
    public void clear() {
        data.clear();
        entries.clear();
    }
}

