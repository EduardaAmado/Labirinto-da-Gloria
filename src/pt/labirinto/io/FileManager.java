package pt.labirinto.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Gerencia operações básicas de ficheiros.
 * Fornece métodos utilitários para leitura e escrita de ficheiros.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class FileManager {
    
    /**
     * Lê o conteúdo completo de um ficheiro de texto.
     * 
     * @param filePath o caminho do ficheiro
     * @return o conteúdo do ficheiro, ou null se houver erro
     */
    public String readFile(String filePath) {
        StringBuilder content = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            return content.toString();
        } catch (IOException e) {
            // Tratamento de erro será implementado aqui
            return null;
        }
    }
    
    /**
     * Escreve conteúdo em um ficheiro de texto.
     * 
     * @param filePath o caminho do ficheiro
     * @param content o conteúdo a ser escrito
     * @return true se a escrita foi bem-sucedida
     */
    public boolean writeFile(String filePath, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(content);
            return true;
        } catch (IOException e) {
            // Tratamento de erro será implementado aqui
            return false;
        }
    }
    
    /**
     * Verifica se um ficheiro existe.
     * 
     * @param filePath o caminho do ficheiro
     * @return true se o ficheiro existe
     */
    public boolean fileExists(String filePath) {
        java.io.File file = new java.io.File(filePath);
        return file.exists() && file.isFile();
    }
    
    /**
     * Verifica se um diretório existe.
     * 
     * @param directoryPath o caminho do diretório
     * @return true se o diretório existe
     */
    public boolean directoryExists(String directoryPath) {
        java.io.File directory = new java.io.File(directoryPath);
        return directory.exists() && directory.isDirectory();
    }
    
    /**
     * Cria um diretório se ele não existir.
     * 
     * @param directoryPath o caminho do diretório
     * @return true se o diretório foi criado ou já existia
     */
    public boolean createDirectory(String directoryPath) {
        java.io.File directory = new java.io.File(directoryPath);
        if (!directory.exists()) {
            return directory.mkdirs();
        }
        return true;
    }
}

