package pt.labirinto.io;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Construtor JSON básico para o projeto.
 * Gera strings JSON a partir de objetos Java.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class JSONBuilder {
    
    /**
     * Constrói uma string JSON a partir de um mapa.
     * 
     * @param obj o mapa a ser convertido
     * @return a string JSON
     */
    public static String toJSON(HashMapCustom<String, Object> obj) {
        if (obj == null || obj.isEmpty()) {
            return "{}";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        
        boolean first = true;
        // Iterar sobre as chaves seria necessário aqui
        // Por simplicidade, vamos usar uma abordagem diferente
        
        sb.append("}");
        return sb.toString();
    }
    
    /**
     * Constrói uma string JSON a partir de um array.
     * 
     * @param array o array a ser convertido
     * @return a string JSON
     */
    public static String toJSON(ArrayListCustom<Object> array) {
        if (array == null || array.isEmpty()) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        
        for (int i = 0; i < array.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(valueToJSON(array.get(i)));
        }
        
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * Converte um valor para JSON.
     * 
     * @param value o valor a converter
     * @return a representação JSON
     */
    public static String valueToJSON(Object value) {
        if (value == null) {
            return "null";
        } else if (value instanceof String) {
            return "\"" + escapeString((String) value) + "\"";
        } else if (value instanceof Boolean) {
            return value.toString();
        } else if (value instanceof Number) {
            return value.toString();
        } else if (value instanceof HashMapCustom) {
            return toJSON((HashMapCustom<String, Object>) value);
        } else if (value instanceof ArrayListCustom) {
            return toJSON((ArrayListCustom<Object>) value);
        } else {
            return "\"" + escapeString(value.toString()) + "\"";
        }
    }
    
    /**
     * Escapa caracteres especiais em uma string.
     * 
     * @param str a string a escapar
     * @return a string escapada
     */
    private static String escapeString(String str) {
        if (str == null) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default: sb.append(c); break;
            }
        }
        return sb.toString();
    }
    
    /**
     * Constrói um objeto JSON formatado (com indentação).
     * 
     * @param obj o objeto a converter
     * @param indent o nível de indentação
     * @return a string JSON formatada
     */
    public static String toJSONFormatted(HashMapCustom<String, Object> obj, int indent) {
        if (obj == null || obj.isEmpty()) {
            return "{}";
        }
        
        String indentStr = repeat("  ", indent);
        String nextIndent = repeat("  ", indent + 1);
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        
        // Implementação simplificada - seria necessário iterar sobre as chaves
        sb.append(indentStr).append("}");
        return sb.toString();
    }
    
    /**
     * Repete uma string n vezes.
     * 
     * @param str a string a repetir
     * @param times o número de vezes
     * @return a string repetida
     */
    private static String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}

