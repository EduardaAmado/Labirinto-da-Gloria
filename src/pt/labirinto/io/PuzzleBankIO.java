package pt.labirinto.io;

import pt.labirinto.model.Puzzle;
import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Gerencia a leitura do banco de enigmas (puzzles) em formato JSON.
 * Garante sorteio sem repetição até esgotar todos os puzzles disponíveis.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class PuzzleBankIO {
    
    private FileManager fileManager;
    private ArrayListCustom<Puzzle> allPuzzles;
    private ArrayListCustom<Puzzle> availablePuzzles;
    
    /**
     * Constrói um gerenciador de banco de puzzles.
     */
    public PuzzleBankIO() {
        this.fileManager = new FileManager();
        this.allPuzzles = new ArrayListCustom<>();
        this.availablePuzzles = new ArrayListCustom<>();
    }
    
    /**
     * Carrega o banco de puzzles de um ficheiro JSON.
     * 
     * @param filePath o caminho do ficheiro JSON
     * @return true se o carregamento foi bem-sucedido
     */
    public boolean loadPuzzleBank(String filePath) {
        allPuzzles.clear();
        availablePuzzles.clear();
        
        if (!fileManager.fileExists(filePath)) {
            return false;
        }
        
        String jsonContent = fileManager.readFile(filePath);
        if (jsonContent == null || jsonContent.trim().isEmpty()) {
            return false;
        }
        
        JSONParser parser = new JSONParser(jsonContent);
        HashMapCustom<String, Object> bankData = parser.parseObject();
        
        Object puzzlesObj = bankData.get("puzzles");
        if (puzzlesObj instanceof ArrayListCustom) {
            @SuppressWarnings("unchecked")
            ArrayListCustom<Object> puzzlesArray = (ArrayListCustom<Object>) puzzlesObj;
            loadPuzzles(puzzlesArray);
        }
        
        // Inicializar lista de puzzles disponíveis
        resetAvailablePuzzles();
        
        return !allPuzzles.isEmpty();
    }
    
    /**
     * Carrega os puzzles do array JSON.
     */
    @SuppressWarnings("unchecked")
    private void loadPuzzles(ArrayListCustom<Object> puzzlesArray) {
        for (int i = 0; i < puzzlesArray.size(); i++) {
            Object puzzleObj = puzzlesArray.get(i);
            if (puzzleObj instanceof HashMapCustom) {
                HashMapCustom<String, Object> puzzleData = (HashMapCustom<String, Object>) puzzleObj;
                
                int id = getInt(puzzleData, "id", i);
                String name = getString(puzzleData, "name", "Puzzle " + id);
                String description = getString(puzzleData, "description", "");
                String question = getString(puzzleData, "question", "");
                String solution = getString(puzzleData, "solution", "");
                int rewardPoints = getInt(puzzleData, "rewardPoints", 0);
                String hint = getString(puzzleData, "hint", "");
                
                Puzzle puzzle = new Puzzle(id, name, description);
                puzzle.setQuestion(question);
                puzzle.setSolution(solution);
                puzzle.setRewardPoints(rewardPoints);
                puzzle.setHint(hint);
                
                allPuzzles.add(puzzle);
            }
        }
    }
    
    /**
     * Sorteia um puzzle aleatório sem repetição.
     * Quando todos os puzzles foram sorteados, a lista é resetada automaticamente.
     * 
     * @return um puzzle aleatório, ou null se não houver puzzles disponíveis
     */
    public Puzzle drawRandomPuzzle() {
        if (availablePuzzles.isEmpty()) {
            // Resetar se todos foram usados
            resetAvailablePuzzles();
        }
        
        if (availablePuzzles.isEmpty()) {
            return null;
        }
        
        // Sorteio simples usando índice aleatório
        int randomIndex = (int) (Math.random() * availablePuzzles.size());
        Puzzle puzzle = availablePuzzles.get(randomIndex);
        availablePuzzles.remove(randomIndex);
        
        return puzzle;
    }
    
    /**
     * Reseta a lista de puzzles disponíveis para incluir todos novamente.
     */
    public void resetAvailablePuzzles() {
        availablePuzzles.clear();
        for (int i = 0; i < allPuzzles.size(); i++) {
            Puzzle puzzle = allPuzzles.get(i);
            Puzzle copy = new Puzzle(puzzle.getId(), puzzle.getName(), puzzle.getDescription());
            copy.setQuestion(puzzle.getQuestion());
            copy.setSolution(puzzle.getSolution());
            copy.setRewardPoints(puzzle.getRewardPoints());
            copy.setHint(puzzle.getHint());
            availablePuzzles.add(copy);
        }
    }
    
    /**
     * Retorna o número de puzzles disponíveis no banco.
     * 
     * @return o número de puzzles disponíveis
     */
    public int getAvailablePuzzleCount() {
        return availablePuzzles.size();
    }
    
    /**
     * Retorna o número total de puzzles no banco.
     * 
     * @return o número total de puzzles
     */
    public int getTotalPuzzleCount() {
        return allPuzzles.size();
    }
    
    /**
     * Verifica se há puzzles disponíveis.
     * 
     * @return true se há puzzles disponíveis
     */
    public boolean hasAvailablePuzzles() {
        return !availablePuzzles.isEmpty();
    }
    
    // Métodos auxiliares
    private String getString(HashMapCustom<String, Object> map, String key, String defaultValue) {
        Object value = map.get(key);
        return value != null ? value.toString() : defaultValue;
    }
    
    private int getInt(HashMapCustom<String, Object> map, String key, int defaultValue) {
        Object value = map.get(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }
}

