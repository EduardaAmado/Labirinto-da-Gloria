package pt.labirinto.io;

/**
 * Gerencia a leitura e escrita de puzzles.
 * Responsável por carregar puzzles de ficheiros e salvar
 * puzzles em ficheiros.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class PuzzleIO {
    
    private FileManager fileManager;
    
    /**
     * Constrói um gerenciador de I/O de puzzles.
     */
    public PuzzleIO() {
        this.fileManager = new FileManager();
    }
    
    /**
     * Carrega um puzzle de um ficheiro.
     * 
     * @param filePath o caminho do ficheiro
     * @return os dados do puzzle, ou null se houver erro
     */
    public String loadPuzzle(String filePath) {
        // Implementação será adicionada aqui
        return null;
    }
    
    /**
     * Salva um puzzle em um ficheiro.
     * 
     * @param puzzleData os dados do puzzle
     * @param filePath o caminho do ficheiro
     * @return true se o salvamento foi bem-sucedido
     */
    public boolean savePuzzle(String puzzleData, String filePath) {
        // Implementação será adicionada aqui
        return false;
    }
    
    /**
     * Valida o formato de um ficheiro de puzzle.
     * 
     * @param filePath o caminho do ficheiro
     * @return true se o formato é válido
     */
    public boolean validatePuzzleFile(String filePath) {
        // Implementação será adicionada aqui
        return false;
    }
    
    /**
     * Retorna a lista de puzzles disponíveis.
     * 
     * @param directory o diretório onde procurar puzzles
     * @return um array com os nomes dos puzzles disponíveis
     */
    public String[] listAvailablePuzzles(String directory) {
        // Implementação será adicionada aqui
        return new String[0];
    }
}

