package pt.labirinto.structures;

/**
 * Implementação customizada de um grafo não direcionado.
 * Esta classe fornece uma estrutura de dados para representar
 * relações entre vértices usando listas de adjacência.
 * 
 * @param <T> o tipo de dados armazenados nos vértices
 * @author Labirinto da Glória
 * @version 1.0
 */
public class GraphCustom<T> {
    
    /**
     * Classe interna que representa um vértice no grafo.
     */
    private static class Vertex<T> {
        T data;
        ArrayListCustom<Edge> edges;
        
        Vertex(T data) {
            this.data = data;
            this.edges = new ArrayListCustom<>();
        }
    }
    
    /**
     * Classe interna que representa uma aresta no grafo.
     */
    private static class Edge {
        int toVertex;
        int weight;
        
        Edge(int toVertex, int weight) {
            this.toVertex = toVertex;
            this.weight = weight;
        }
    }
    
    private ArrayListCustom<Vertex<T>> vertices;
    private int edgeCount;
    
    /**
     * Constrói um grafo vazio.
     */
    public GraphCustom() {
        this.vertices = new ArrayListCustom<>();
        this.edgeCount = 0;
    }
    
    /**
     * Adiciona um vértice ao grafo.
     * Complexidade: O(1) amortizado
     * 
     * @param data os dados a serem armazenados no vértice
     * @return o índice do vértice adicionado
     */
    public int addVertex(T data) {
        Vertex<T> vertex = new Vertex<>(data);
        vertices.add(vertex);
        return vertices.size() - 1;
    }
    
    /**
     * Adiciona uma aresta entre dois vértices.
     * Complexidade: O(1) amortizado
     * 
     * @param from o índice do vértice de origem
     * @param to o índice do vértice de destino
     * @param weight o peso da aresta
     * @throws IndexOutOfBoundsException se os índices forem inválidos
     */
    public void addEdge(int from, int to, int weight) {
        if (from < 0 || from >= vertices.size() || to < 0 || to >= vertices.size()) {
            throw new IndexOutOfBoundsException("Índices de vértices inválidos");
        }
        
        // Verifica se a aresta já existe para evitar duplicatas
        if (hasEdge(from, to)) {
            return;
        }
        
        Vertex<T> fromVertex = vertices.get(from);
        Vertex<T> toVertex = vertices.get(to);
        
        fromVertex.edges.add(new Edge(to, weight));
        toVertex.edges.add(new Edge(from, weight));
        
        edgeCount++;
    }
    
    /**
     * Adiciona uma aresta não ponderada entre dois vértices.
     * Complexidade: O(1) amortizado
     * 
     * @param from o índice do vértice de origem
     * @param to o índice do vértice de destino
     */
    public void addEdge(int from, int to) {
        addEdge(from, to, 1);
    }
    
    /**
     * Remove uma aresta entre dois vértices.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param from o índice do vértice de origem
     * @param to o índice do vértice de destino
     * @return true se a aresta foi removida
     */
    public boolean removeEdge(int from, int to) {
        if (from < 0 || from >= vertices.size() || to < 0 || to >= vertices.size()) {
            return false;
        }
        
        Vertex<T> fromVertex = vertices.get(from);
        Vertex<T> toVertex = vertices.get(to);
        boolean removed = false;
        
        // Remove aresta da lista de adjacência do vértice from
        for (int i = 0; i < fromVertex.edges.size(); i++) {
            Edge edge = fromVertex.edges.get(i);
            if (edge.toVertex == to) {
                fromVertex.edges.remove(i);
                removed = true;
                break;
            }
        }
        
        // Remove aresta da lista de adjacência do vértice to
        if (removed) {
            for (int i = 0; i < toVertex.edges.size(); i++) {
                Edge edge = toVertex.edges.get(i);
                if (edge.toVertex == from) {
                    toVertex.edges.remove(i);
                    break;
                }
            }
            edgeCount--;
        }
        
        return removed;
    }
    
    /**
     * Retorna os dados armazenados em um vértice.
     * Complexidade: O(1)
     * 
     * @param vertexIndex o índice do vértice
     * @return os dados do vértice
     * @throws IndexOutOfBoundsException se o índice for inválido
     */
    public T getVertexData(int vertexIndex) {
        if (vertexIndex < 0 || vertexIndex >= vertices.size()) {
            throw new IndexOutOfBoundsException("Índice de vértice inválido");
        }
        return vertices.get(vertexIndex).data;
    }
    
    /**
     * Define os dados armazenados em um vértice.
     * Complexidade: O(1)
     * 
     * @param vertexIndex o índice do vértice
     * @param data os novos dados do vértice
     * @throws IndexOutOfBoundsException se o índice for inválido
     */
    public void setVertexData(int vertexIndex, T data) {
        if (vertexIndex < 0 || vertexIndex >= vertices.size()) {
            throw new IndexOutOfBoundsException("Índice de vértice inválido");
        }
        vertices.get(vertexIndex).data = data;
    }
    
    /**
     * Retorna o número de vértices no grafo.
     * Complexidade: O(1)
     * 
     * @return o número de vértices
     */
    public int getVertexCount() {
        return vertices.size();
    }
    
    /**
     * Retorna o número de arestas no grafo.
     * Complexidade: O(1)
     * 
     * @return o número de arestas
     */
    public int getEdgeCount() {
        return edgeCount;
    }
    
    /**
     * Retorna os índices dos vértices adjacentes a um vértice.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param vertexIndex o índice do vértice
     * @return uma lista com os índices dos vértices adjacentes
     * @throws IndexOutOfBoundsException se o índice for inválido
     */
    public ArrayListCustom<Integer> getAdjacentVertices(int vertexIndex) {
        if (vertexIndex < 0 || vertexIndex >= vertices.size()) {
            throw new IndexOutOfBoundsException("Índice de vértice inválido");
        }
        
        ArrayListCustom<Integer> adjacent = new ArrayListCustom<>();
        Vertex<T> vertex = vertices.get(vertexIndex);
        
        for (int i = 0; i < vertex.edges.size(); i++) {
            Edge edge = vertex.edges.get(i);
            adjacent.add(edge.toVertex);
        }
        
        return adjacent;
    }
    
    /**
     * Retorna o peso de uma aresta entre dois vértices.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param from o índice do vértice de origem
     * @param to o índice do vértice de destino
     * @return o peso da aresta, ou -1 se a aresta não existe
     */
    public int getEdgeWeight(int from, int to) {
        if (from < 0 || from >= vertices.size() || to < 0 || to >= vertices.size()) {
            return -1;
        }
        
        Vertex<T> vertex = vertices.get(from);
        for (int i = 0; i < vertex.edges.size(); i++) {
            Edge edge = vertex.edges.get(i);
            if (edge.toVertex == to) {
                return edge.weight;
            }
        }
        
        return -1;
    }
    
    /**
     * Retorna o grau (número de arestas) de um vértice.
     * Complexidade: O(1)
     * 
     * @param vertexIndex o índice do vértice
     * @return o grau do vértice
     * @throws IndexOutOfBoundsException se o índice for inválido
     */
    public int getDegree(int vertexIndex) {
        if (vertexIndex < 0 || vertexIndex >= vertices.size()) {
            throw new IndexOutOfBoundsException("Índice de vértice inválido");
        }
        return vertices.get(vertexIndex).edges.size();
    }
    
    /**
     * Verifica se existe uma aresta entre dois vértices.
     * Complexidade: O(deg(v)) onde deg(v) é o grau do vértice
     * 
     * @param from o índice do vértice de origem
     * @param to o índice do vértice de destino
     * @return true se existe uma aresta entre os vértices
     */
    public boolean hasEdge(int from, int to) {
        if (from < 0 || from >= vertices.size() || to < 0 || to >= vertices.size()) {
            return false;
        }
        
        Vertex<T> vertex = vertices.get(from);
        for (int i = 0; i < vertex.edges.size(); i++) {
            Edge edge = vertex.edges.get(i);
            if (edge.toVertex == to) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Remove todos os vértices e arestas do grafo.
     * Complexidade: O(V + E) onde V é o número de vértices e E o número de arestas
     */
    public void clear() {
        vertices.clear();
        edgeCount = 0;
    }
}

