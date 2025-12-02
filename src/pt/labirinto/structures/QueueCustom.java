package pt.labirinto.structures;

/**
 * Implementação customizada de uma fila (Queue) usando lista encadeada.
 * Esta classe fornece uma estrutura de dados FIFO (First In, First Out).
 * 
 * @param <T> o tipo de elementos nesta fila
 * @author Labirinto da Glória
 * @version 1.0
 */
public class QueueCustom<T> {
    
    /**
     * Classe interna que representa um nó na fila.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node<T> front;
    private Node<T> rear;
    private int size;
    
    /**
     * Constrói uma fila vazia.
     */
    public QueueCustom() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    /**
     * Adiciona um elemento ao final da fila.
     * Complexidade: O(1)
     * 
     * @param element o elemento a ser adicionado
     * @return true se o elemento foi adicionado com sucesso
     */
    public boolean enqueue(T element) {
        Node<T> newNode = new Node<>(element);
        
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        return true;
    }
    
    /**
     * Remove e retorna o elemento no início da fila.
     * Complexidade: O(1)
     * 
     * @return o elemento removido
     * @throws IllegalStateException se a fila estiver vazia
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        
        T data = front.data;
        front = front.next;
        
        if (front == null) {
            rear = null;
        }
        
        size--;
        return data;
    }
    
    /**
     * Retorna o elemento no início da fila sem removê-lo.
     * Complexidade: O(1)
     * 
     * @return o elemento no início da fila
     * @throws IllegalStateException se a fila estiver vazia
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        return front.data;
    }
    
    /**
     * Verifica se a fila está vazia.
     * Complexidade: O(1)
     * 
     * @return true se a fila não contém elementos
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Retorna o número de elementos na fila.
     * Complexidade: O(1)
     * 
     * @return o número de elementos na fila
     */
    public int size() {
        return size;
    }
    
    /**
     * Remove todos os elementos da fila.
     * Complexidade: O(1)
     */
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }
}

