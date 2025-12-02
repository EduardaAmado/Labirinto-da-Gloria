package pt.labirinto.structures;

/**
 * Implementação customizada de um mapa hash (HashMap).
 * Esta classe fornece uma estrutura de dados que armazena pares chave-valor
 * usando uma tabela hash para acesso rápido.
 * 
 * @param <K> o tipo das chaves
 * @param <V> o tipo dos valores
 * @author Labirinto da Glória
 * @version 1.0
 */
public class HashMapCustom<K, V> {
    
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    
    private Entry<K, V>[] buckets;
    private int size;
    private float loadFactor;
    
    /**
     * Classe interna que representa uma entrada no mapa.
     */
    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;
        
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    
    /**
     * Constrói um mapa vazio com capacidade inicial padrão.
     */
    @SuppressWarnings("unchecked")
    public HashMapCustom() {
        this.buckets = new Entry[DEFAULT_CAPACITY];
        this.size = 0;
        this.loadFactor = DEFAULT_LOAD_FACTOR;
    }
    
    /**
     * Constrói um mapa vazio com a capacidade inicial especificada.
     * 
     * @param initialCapacity a capacidade inicial do mapa
     */
    @SuppressWarnings("unchecked")
    public HashMapCustom(int initialCapacity) {
        this.buckets = new Entry[initialCapacity];
        this.size = 0;
        this.loadFactor = DEFAULT_LOAD_FACTOR;
    }
    
    /**
     * Associa o valor especificado com a chave especificada no mapa.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave com a qual o valor especificado será associado
     * @param value o valor a ser associado com a chave especificada
     * @return o valor anterior associado com a chave, ou null se não havia valor
     */
    public V put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Chave não pode ser null");
        }
        
        int index = hash(key) % buckets.length;
        Entry<K, V> entry = buckets[index];
        
        // Verifica se a chave já existe
        while (entry != null) {
            if (entry.key.equals(key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
            entry = entry.next;
        }
        
        // Adiciona nova entrada
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
        size++;
        
        // Verifica se é necessário redimensionar
        if (size > buckets.length * loadFactor) {
            resize();
        }
        
        return null;
    }
    
    /**
     * Retorna o valor associado com a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave cujo valor associado deve ser retornado
     * @return o valor associado com a chave, ou null se não encontrado
     */
    public V get(K key) {
        if (key == null) {
            return null;
        }
        
        int index = hash(key) % buckets.length;
        Entry<K, V> entry = buckets[index];
        
        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
            entry = entry.next;
        }
        
        return null;
    }
    
    /**
     * Remove o mapeamento para a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave cujo mapeamento deve ser removido
     * @return o valor anterior associado com a chave, ou null se não encontrado
     */
    public V remove(K key) {
        if (key == null) {
            return null;
        }
        
        int index = hash(key) % buckets.length;
        Entry<K, V> entry = buckets[index];
        Entry<K, V> previous = null;
        
        while (entry != null) {
            if (entry.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = entry.next;
                } else {
                    previous.next = entry.next;
                }
                size--;
                return entry.value;
            }
            previous = entry;
            entry = entry.next;
        }
        
        return null;
    }
    
    /**
     * Verifica se o mapa contém a chave especificada.
     * Complexidade: O(1) amortizado, O(n) no pior caso (colisões)
     * 
     * @param key a chave a ser verificada
     * @return true se o mapa contém a chave
     */
    public boolean containsKey(K key) {
        return get(key) != null;
    }
    
    /**
     * Retorna o número de pares chave-valor no mapa.
     * Complexidade: O(1)
     * 
     * @return o número de pares chave-valor no mapa
     */
    public int size() {
        return size;
    }
    
    /**
     * Verifica se o mapa está vazio.
     * Complexidade: O(1)
     * 
     * @return true se o mapa não contém pares chave-valor
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Remove todos os mapeamentos do mapa.
     * Complexidade: O(n) onde n é o número de buckets
     */
    @SuppressWarnings("unchecked")
    public void clear() {
        this.buckets = new Entry[DEFAULT_CAPACITY];
        this.size = 0;
    }
    
    /**
     * Calcula o hash code para a chave.
     * Complexidade: O(1)
     * 
     * @param key a chave
     * @return o hash code
     */
    private int hash(K key) {
        return Math.abs(key.hashCode());
    }
    
    /**
     * Redimensiona a tabela hash quando necessário.
     * Complexidade: O(n) onde n é o número de elementos
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        size = 0;
        
        for (Entry<K, V> entry : oldBuckets) {
            while (entry != null) {
                put(entry.key, entry.value);
                entry = entry.next;
            }
        }
    }
}

