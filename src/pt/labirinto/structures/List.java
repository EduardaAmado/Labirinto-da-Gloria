package pt.labirinto.structures;

/**
 * Interface que define o contrato para uma estrutura de dados do tipo lista.
 * Uma lista é uma coleção ordenada de elementos que permite acesso por índice.
 * 
 * @param <T> o tipo de elementos nesta lista
 * @author Labirinto da Glória
 * @version 1.0
 */
public interface List<T> {
    
    /**
     * Adiciona um elemento ao final da lista.
     * Complexidade: O(1) amortizado
     * 
     * @param element o elemento a ser adicionado
     * @return true se o elemento foi adicionado com sucesso
     */
    boolean add(T element);
    
    /**
     * Adiciona um elemento na posição especificada.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param index o índice onde o elemento será inserido
     * @param element o elemento a ser adicionado
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    void add(int index, T element);
    
    /**
     * Retorna o elemento na posição especificada.
     * Complexidade: O(1) para ArrayList, O(n) para LinkedList
     * 
     * @param index o índice do elemento a retornar
     * @return o elemento na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    T get(int index);
    
    /**
     * Remove o elemento na posição especificada.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param index o índice do elemento a remover
     * @return o elemento que foi removido
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    T remove(int index);
    
    /**
     * Remove a primeira ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser removido
     * @return true se o elemento foi removido
     */
    boolean remove(T element);
    
    /**
     * Retorna o número de elementos na lista.
     * Complexidade: O(1)
     * 
     * @return o número de elementos na lista
     */
    int size();
    
    /**
     * Verifica se a lista está vazia.
     * Complexidade: O(1)
     * 
     * @return true se a lista não contém elementos
     */
    boolean isEmpty();
    
    /**
     * Remove todos os elementos da lista.
     * Complexidade: O(n) onde n é o tamanho da lista
     */
    void clear();
    
    /**
     * Verifica se a lista contém o elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser verificado
     * @return true se a lista contém o elemento
     */
    boolean contains(T element);
    
    /**
     * Retorna o índice da primeira ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser procurado
     * @return o índice do elemento, ou -1 se não encontrado
     */
    int indexOf(T element);
    
    /**
     * Retorna o índice da última ocorrência do elemento especificado.
     * Complexidade: O(n) onde n é o tamanho da lista
     * 
     * @param element o elemento a ser procurado
     * @return o índice do elemento, ou -1 se não encontrado
     */
    int lastIndexOf(T element);
    
    /**
     * Substitui o elemento na posição especificada.
     * Complexidade: O(1) para ArrayList, O(n) para LinkedList
     * 
     * @param index o índice do elemento a substituir
     * @param element o novo elemento
     * @return o elemento anterior na posição especificada
     * @throws IndexOutOfBoundsException se o índice estiver fora dos limites
     */
    T set(int index, T element);
}

