package pt.labirinto.structures;

/**
 * Implementação customizada de uma lista dinâmica (ArrayList).
 * Esta classe fornece uma estrutura de dados que armazena elementos
 * em um array que cresce dinamicamente conforme necessário.
 * 
 * @param <T> o tipo de elementos nesta lista
 * @author Labirinto da Glória
 * @version 1.0
 */
public class ArrayListCustom<T> {
    
    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;
    
    /**
     * Constrói uma lista vazia com capacidade inicial padrão.
     */
    public ArrayListCustom() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }
    
    /**
     * Constrói uma lista vazia com a capacidade inicial especificada.
     * 
     * @param initialCapacity a capacidade inicial da lista
     * @throws IllegalArgumentException se a capacidade inicial for negativa
     */
    public ArrayListCustom(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Capacidade inicial não pode ser negativa");
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }
    
    /**
     * Adiciona um elemento ao final da lista.
     * Complexidade: O(1) amortizado (O(n) quando precisa redimensionar)
     * 
     * @param element o elemento a ser adicionado
     * @return true se o elemento foi adicionado com sucesso
     */
    public boolean add(T element) {
        ensureCapacity();
        elements[size++] = element;
        return true;
    }
    
    /**
     * Adiciona um elemento na posição especificada.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param index o índice onde o elemento será inserido
     * @param element o elemento a ser adicionado
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    public void add(int index, T element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        ensureCapacity();
        // Desloca elementos para a direita
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }
    
    /**
     * Retorna o elemento na posição especificada.
     * Complexidade: O(1)
     * 
     * @param index o índice do elemento a retornar
     * @return o elemento na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        return (T) elements[index];
    }
    
    /**
     * Remove o elemento na posição especificada.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param index o índice do elemento a remover
     * @return o elemento que foi removido
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        T removed = (T) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null;
        return removed;
    }
    
    /**
     * Remove a primeira ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser removido
     * @return true se o elemento foi removido
     */
    public boolean remove(T element) {
        int index = indexOf(element);
        if (index >= 0) {
            remove(index);
            return true;
        }
        return false;
    }
    
    /**
     * Retorna o número de elementos na lista.
     * Complexidade: O(1)
     * 
     * @return o número de elementos na lista
     */
    public int size() {
        return size;
    }
    
    /**
     * Verifica se a lista está vazia.
     * Complexidade: O(1)
     * 
     * @return true se a lista não contém elementos
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Remove todos os elementos da lista.
     * Complexidade: O(n) onde n é o tamanho da lista
     */
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }
    
    /**
     * Verifica se a lista contém o elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser verificado
     * @return true se a lista contém o elemento
     */
    public boolean contains(T element) {
        return indexOf(element) >= 0;
    }
    
    /**
     * Retorna o índice da primeira ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser procurado
     * @return o índice do elemento, ou -1 se não encontrado
     */
    public int indexOf(T element) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == null ? element == null : elements[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Retorna o índice da última ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser procurado
     * @return o índice do elemento, ou -1 se não encontrado
     */
    public int lastIndexOf(T element) {
        for (int i = size - 1; i >= 0; i--) {
            if (elements[i] == null ? element == null : elements[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Substitui o elemento na posição especificada.
     * Complexidade: O(1)
     * 
     * @param index o índice do elemento a substituir
     * @param element o novo elemento
     * @return o elemento anterior na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    @SuppressWarnings("unchecked")
    public T set(int index, T element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        T oldValue = (T) elements[index];
        elements[index] = element;
        return oldValue;
    }
    
    /**
     * Garante que a lista tem capacidade suficiente para adicionar novos elementos.
     */
    private void ensureCapacity() {
        if (size >= elements.length) {
            int newCapacity = elements.length * 2;
            Object[] newElements = new Object[newCapacity];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
    }
}

