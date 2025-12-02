package pt.labirinto.structures;

/**
 * Implementação customizada de uma pilha (Stack) usando lista encadeada.
 * Esta classe fornece uma estrutura de dados LIFO (Last In, First Out).
 * 
 * @param <T> o tipo de elementos nesta pilha
 * @author Labirinto da Glória
 * @version 1.0
 */
public class StackCustom<T> {
    
    /**
     * Classe interna que representa um nó na pilha.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node<T> top;
    private int size;
    
    /**
     * Constrói uma pilha vazia.
     */
    public StackCustom() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Adiciona um elemento ao topo da pilha.
     * Complexidade: O(1)
     * 
     * @param element o elemento a ser adicionado
     * @return o elemento adicionado
     */
    public T push(T element) {
        Node<T> newNode = new Node<>(element);
        newNode.next = top;
        top = newNode;
        size++;
        return element;
    }
    
    /**
     * Remove e retorna o elemento no topo da pilha.
     * Complexidade: O(1)
     * 
     * @return o elemento removido
     * @throws IllegalStateException se a pilha estiver vazia
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
        
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }
    
    /**
     * Retorna o elemento no topo da pilha sem removê-lo.
     * Complexidade: O(1)
     * 
     * @return o elemento no topo da pilha
     * @throws IllegalStateException se a pilha estiver vazia
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
        return top.data;
    }
    
    /**
     * Verifica se a pilha está vazia.
     * Complexidade: O(1)
     * 
     * @return true se a pilha não contém elementos
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Retorna o número de elementos na pilha.
     * Complexidade: O(1)
     * 
     * @return o número de elementos na pilha
     */
    public int size() {
        return size;
    }
    
    /**
     * Remove todos os elementos da pilha.
     * Complexidade: O(1)
     */
    public void clear() {
        top = null;
        size = 0;
    }
}

