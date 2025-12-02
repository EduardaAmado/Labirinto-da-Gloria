package pt.labirinto.io;

import pt.labirinto.structures.ArrayListCustom;
import pt.labirinto.structures.HashMapCustom;

/**
 * Parser JSON básico para o projeto.
 * Implementa funcionalidades essenciais de parsing JSON sem dependências externas.
 * 
 * @author Labirinto da Glória
 * @version 1.0
 */
public class JSONParser {
    
    private String json;
    private int position;
    
    /**
     * Constrói um parser JSON.
     * 
     * @param json o texto JSON a ser parseado
     */
    public JSONParser(String json) {
        this.json = json != null ? json.trim() : "";
        this.position = 0;
    }
    
    /**
     * Parseia um objeto JSON.
     * 
     * @return um mapa com as chaves e valores do objeto
     */
    public HashMapCustom<String, Object> parseObject() {
        HashMapCustom<String, Object> obj = new HashMapCustom<>();
        skipWhitespace();
        
        if (position >= json.length() || json.charAt(position) != '{') {
            return obj;
        }
        
        position++; // Skip '{'
        skipWhitespace();
        
        while (position < json.length() && json.charAt(position) != '}') {
            skipWhitespace();
            String key = parseString();
            skipWhitespace();
            
            if (position < json.length() && json.charAt(position) == ':') {
                position++; // Skip ':'
                skipWhitespace();
                Object value = parseValue();
                obj.put(key, value);
            }
            
            skipWhitespace();
            if (position < json.length() && json.charAt(position) == ',') {
                position++; // Skip ','
            }
            skipWhitespace();
        }
        
        if (position < json.length() && json.charAt(position) == '}') {
            position++; // Skip '}'
        }
        
        return obj;
    }
    
    /**
     * Parseia um array JSON.
     * 
     * @return uma lista com os valores do array
     */
    public ArrayListCustom<Object> parseArray() {
        ArrayListCustom<Object> array = new ArrayListCustom<>();
        skipWhitespace();
        
        if (position >= json.length() || json.charAt(position) != '[') {
            return array;
        }
        
        position++; // Skip '['
        skipWhitespace();
        
        while (position < json.length() && json.charAt(position) != ']') {
            skipWhitespace();
            Object value = parseValue();
            array.add(value);
            skipWhitespace();
            
            if (position < json.length() && json.charAt(position) == ',') {
                position++; // Skip ','
            }
            skipWhitespace();
        }
        
        if (position < json.length() && json.charAt(position) == ']') {
            position++; // Skip ']'
        }
        
        return array;
    }
    
    /**
     * Parseia um valor JSON (string, número, boolean, null, objeto ou array).
     * 
     * @return o valor parseado
     */
    private Object parseValue() {
        skipWhitespace();
        
        if (position >= json.length()) {
            return null;
        }
        
        char c = json.charAt(position);
        
        if (c == '"') {
            return parseString();
        } else if (c == '{') {
            return parseObject();
        } else if (c == '[') {
            return parseArray();
        } else if (c == 't' && json.substring(position).startsWith("true")) {
            position += 4;
            return true;
        } else if (c == 'f' && json.substring(position).startsWith("false")) {
            position += 5;
            return false;
        } else if (c == 'n' && json.substring(position).startsWith("null")) {
            position += 4;
            return null;
        } else if (c == '-' || (c >= '0' && c <= '9')) {
            return parseNumber();
        }
        
        return null;
    }
    
    /**
     * Parseia uma string JSON.
     * 
     * @return a string parseada
     */
    private String parseString() {
        skipWhitespace();
        
        if (position >= json.length() || json.charAt(position) != '"') {
            return "";
        }
        
        position++; // Skip opening quote
        StringBuilder sb = new StringBuilder();
        
        while (position < json.length() && json.charAt(position) != '"') {
            if (json.charAt(position) == '\\' && position + 1 < json.length()) {
                position++; // Skip escape
                char escaped = json.charAt(position);
                switch (escaped) {
                    case 'n': sb.append('\n'); break;
                    case 't': sb.append('\t'); break;
                    case 'r': sb.append('\r'); break;
                    case '\\': sb.append('\\'); break;
                    case '"': sb.append('"'); break;
                    default: sb.append(escaped); break;
                }
            } else {
                sb.append(json.charAt(position));
            }
            position++;
        }
        
        if (position < json.length() && json.charAt(position) == '"') {
            position++; // Skip closing quote
        }
        
        return sb.toString();
    }
    
    /**
     * Parseia um número JSON.
     * 
     * @return o número parseado (Integer ou Double)
     */
    private Object parseNumber() {
        skipWhitespace();
        int start = position;
        
        if (position < json.length() && json.charAt(position) == '-') {
            position++;
        }
        
        while (position < json.length() && Character.isDigit(json.charAt(position))) {
            position++;
        }
        
        if (position < json.length() && json.charAt(position) == '.') {
            position++;
            while (position < json.length() && Character.isDigit(json.charAt(position))) {
                position++;
            }
            String numStr = json.substring(start, position);
            try {
                return Double.parseDouble(numStr);
            } catch (NumberFormatException e) {
                return 0;
            }
        } else {
            String numStr = json.substring(start, position);
            try {
                return Integer.parseInt(numStr);
            } catch (NumberFormatException e) {
                return 0;
            }
        }
    }
    
    /**
     * Pula espaços em branco.
     */
    private void skipWhitespace() {
        while (position < json.length() && Character.isWhitespace(json.charAt(position))) {
            position++;
        }
    }
}

