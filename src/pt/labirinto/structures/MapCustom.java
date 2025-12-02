package pt.labirinto.structures;

/**
 * Interface que define o contrato para uma estrutura de dados do tipo mapa.
 * Um mapa armazena pares chave-valor e permite acesso rápido por chave.
 * 
 * @param <K> o tipo das chaves
 * @param <V> o tipo dos valores
 * @author Labirinto da Glória
 * @version 1.0
 */
public interface MapCustom<K, V> {
    
    /**
     * Associa o valor especificado com a chave especificada no mapa.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave com a qual o valor especificado será associado
     * @param value o valor a ser associado com a chave especificada
     * @return o valor anterior associado com a chave, ou null se não havia valor
     */
    V put(K key, V value);
    
    /**
     * Retorna o valor associado com a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave cujo valor associado deve ser retornado
     * @return o valor associado com a chave, ou null se não encontrado
     */
    V get(K key);
    
    /**
     * Remove o mapeamento para a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave cujo mapeamento deve ser removido
     * @return o valor anterior associado com a chave, ou null se não encontrado
     */
    V remove(K key);
    
    /**
     * Verifica se o mapa contém a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave a ser verificada
     * @return true se o mapa contém a chave
     */
    boolean containsKey(K key);
    
    /**
     * Retorna o número de pares chave-valor no mapa.
     * Complexidade: O(1)
     * 
     * @return o número de pares chave-valor no mapa
     */
    int size();
    
    /**
     * Verifica se o mapa está vazio.
     * Complexidade: O(1)
     * 
     * @return true se o mapa não contém pares chave-valor
     */
    boolean isEmpty();
    
    /**
     * Remove todos os mapeamentos do mapa.
     * Complexidade: O(n) onde n é o número de buckets
     */
    void clear();
}

