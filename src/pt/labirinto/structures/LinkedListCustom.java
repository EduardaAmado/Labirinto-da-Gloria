package pt.labirinto.structures;

/**
 * Implementação customizada de uma lista ligada (LinkedList).
 * Esta classe fornece uma estrutura de dados que armazena elementos
 * em nós encadeados, permitindo inserções e remoções eficientes.
 * 
 * @param <T> o tipo de elementos nesta lista
 * @author Labirinto da Glória
 * @version 1.0
 */
public class LinkedListCustom<T> {
    
    /**
     * Classe interna que representa um nó na lista ligada.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node<T> head;
    private int size;
    
    /**
     * Constrói uma lista ligada vazia.
     */
    public LinkedListCustom() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * Adiciona um elemento ao final da lista.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser adicionado
     * @return true se o elemento foi adicionado com sucesso
     */
    public boolean add(T element) {
        Node<T> newNode = new Node<>(element);
        
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            // Percorre até o final da lista (sem recursão)
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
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
        
        Node<T> newNode = new Node<>(element);
        
        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            // Percorre até a posição anterior (sem recursão)
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }
    
    /**
     * Retorna o elemento na posição especificada.
     * Complexidade: O(n) onde n é o índice
     * 
     * @param index o índice do elemento a retornar
     * @return o elemento na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        
        Node<T> current = head;
        // Percorre até a posição desejada (sem recursão)
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
    
    /**
     * Remove o elemento na posição especificada.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param index o índice do elemento a remover
     * @return o elemento que foi removido
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        
        T removed;
        if (index == 0) {
            removed = head.data;
            head = head.next;
        } else {
            Node<T> current = head;
            // Percorre até a posição anterior (sem recursão)
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removed = current.next.data;
            current.next = current.next.next;
        }
        size--;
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
        if (head == null) {
            return false;
        }
        
        if (head.data == null ? element == null : head.data.equals(element)) {
            head = head.next;
            size--;
            return true;
        }
        
        Node<T> current = head;
        // Percorre a lista procurando o elemento (sem recursão)
        while (current.next != null) {
            if (current.next.data == null ? element == null : current.next.data.equals(element)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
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
     * Complexidade: O(1)
     */
    public void clear() {
        head = null;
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
        Node<T> current = head;
        int index = 0;
        // Percorre a lista procurando o elemento (sem recursão)
        while (current != null) {
            if (current.data == null ? element == null : current.data.equals(element)) {
                return index;
            }
            current = current.next;
            index++;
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
        Node<T> current = head;
        int index = 0;
        int lastIndex = -1;
        // Percorre toda a lista procurando o elemento (sem recursão)
        while (current != null) {
            if (current.data == null ? element == null : current.data.equals(element)) {
                lastIndex = index;
            }
            current = current.next;
            index++;
        }
        return lastIndex;
    }
    
    /**
     * Substitui o elemento na posição especificada.
     * Complexidade: O(n) onde n é o índice
     * 
     * @param index o índice do elemento a substituir
     * @param element o novo elemento
     * @return o elemento anterior na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    public T set(int index, T element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice: " + index + ", Tamanho: " + size);
        }
        
        Node<T> current = head;
        // Percorre até a posição desejada (sem recursão)
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        T oldValue = current.data;
        current.data = element;
        return oldValue;
    }
}

