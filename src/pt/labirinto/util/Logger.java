package pt.labirinto.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe utilitária para logging de eventos do jogo.
 * Fornece métodos para registrar mensagens de log em diferentes níveis.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class Logger {
    
    /**
     * Níveis de log disponíveis.
     */
    public enum LogLevel {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }
    
    private static Logger instance;
    private PrintWriter logWriter;
    private boolean consoleOutput;
    private LogLevel minLevel;
    
    /**
     * Constrói um logger com configurações padrão.
     */
    private Logger() {
        this.consoleOutput = true;
        this.minLevel = LogLevel.INFO;
        this.logWriter = null;
    }
    
    /**
     * Retorna a instância singleton do logger.
     * 
     * @return a instância do logger
     */
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    /**
     * Configura o ficheiro de log.
     * 
     * @param filePath o caminho do ficheiro de log
     * @return true se a configuração foi bem-sucedida
     */
    public boolean setLogFile(String filePath) {
        try {
            if (logWriter != null) {
                logWriter.close();
            }
            logWriter = new PrintWriter(new FileWriter(filePath, true));
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    
    /**
     * Registra uma mensagem de log.
     * 
     * @param level o nível do log
     * @param message a mensagem a ser registrada
     */
    public void log(LogLevel level, String message) {
        if (level.ordinal() < minLevel.ordinal()) {
            return;
        }
        
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String logMessage = String.format("[%s] [%s] %s", timestamp, level, message);
        
        if (consoleOutput) {
            System.out.println(logMessage);
        }
        
        if (logWriter != null) {
            logWriter.println(logMessage);
            logWriter.flush();
        }
    }
    
    /**
     * Registra uma mensagem de debug.
     * 
     * @param message a mensagem de debug
     */
    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }
    
    /**
     * Registra uma mensagem informativa.
     * 
     * @param message a mensagem informativa
     */
    public void info(String message) {
        log(LogLevel.INFO, message);
    }
    
    /**
     * Registra uma mensagem de aviso.
     * 
     * @param message a mensagem de aviso
     */
    public void warning(String message) {
        log(LogLevel.WARNING, message);
    }
    
    /**
     * Registra uma mensagem de erro.
     * 
     * @param message a mensagem de erro
     */
    public void error(String message) {
        log(LogLevel.ERROR, message);
    }
    
    /**
     * Define se o output no console está habilitado.
     * 
     * @param consoleOutput true para habilitar output no console
     */
    public void setConsoleOutput(boolean consoleOutput) {
        this.consoleOutput = consoleOutput;
    }
    
    /**
     * Define o nível mínimo de log.
     * 
     * @param minLevel o nível mínimo de log
     */
    public void setMinLevel(LogLevel minLevel) {
        this.minLevel = minLevel;
    }
    
    /**
     * Fecha o logger e libera recursos.
     */
    public void close() {
        if (logWriter != null) {
            logWriter.close();
            logWriter = null;
        }
    }
}

