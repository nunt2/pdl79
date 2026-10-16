
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class analizador_lexico {

    public static final int MAX_ENTERO = 32767;
    static final int MAX_CADENA = 64;
    private final PrintWriter ficheroTokens;
    public static ArrayList<String> palabras_reservadas = new ArrayList<String>();
    public static ArrayList<Token> lista_tokens = new ArrayList<Token>();

    public analizador_lexico(PrintWriter ficheroTokens) {
        this.ficheroTokens = ficheroTokens;
        //Añadimos las palabras reservadas a la lista
        palabras_reservadas.add("boolean");
        palabras_reservadas.add("echo");
        palabras_reservadas.add("float");
        palabras_reservadas.add("function");
        palabras_reservadas.add("if");
        palabras_reservadas.add("int");
        palabras_reservadas.add("let");
        palabras_reservadas.add("prompt");
        palabras_reservadas.add("return");
        palabras_reservadas.add("string");
        palabras_reservadas.add("void");
        palabras_reservadas.add("while");
        palabras_reservadas.add("true");
        palabras_reservadas.add("false");
        //No se si hay mas palabras reservadas, habría que repasarlas PD:creo que están todas

    }

    private void genToken(Token token) {
        ficheroTokens.println("<" + token.codigo + ", " + (token.atributo == null ? "" : token.atributo) + ">");
    }

    private static boolean esLetra(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }
    
    private static String nombreToken(String simbolo) {
        switch (simbolo) {
            case "=": return "ASIG";
            case "*=": return "ASIGM";
            case ",": return "COMA";
            case ";": return "PCOMA";
            case "+": return "SUMA";
            case "-": return "RESTA";
            case "<": return "MENOR";
            case ">": return "MAYOR";
            case "(": return "PARA";
            case ")": return "PARC";
            case "{": return "LLAVEA";
            case "}": return "LLAVEC";
            case "&&": return "AND";
            case "||": return "OR";
            default: return simbolo;   //Para los ID,REAL,ENTERO o CADENA
        }
    }
    
    public static void crear_token(BufferedReader buffer) {
        //Lee un caracter como un int, -1 si es error
        try {
            int lectura = buffer.read();
            char caracter;
            while (lectura >= 0) {
                String codigo = "";
                caracter = (char) lectura;
                switch (caracter) {
                    case '/':
                        lectura = buffer.read();
                        caracter = (char) lectura;
                        if (caracter == '*') {
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            while (caracter != '*') {
                                lectura = buffer.read();
                                caracter = (char) lectura;
                            }
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            if (caracter != '/') {
                                //es error, porque no han cerrado bien el comentario
                            }
                            //si es / no hace nada, porque es un comentario, así que solo pasamos al sig. caracter

                        } else {
                            //hay que poner que es error, pero no sé como ponerlo exactamente
                        }
                        break;
                    case '*':
                        codigo = codigo + caracter;
                        lectura = buffer.read();
                        caracter = (char) lectura;
                        if (caracter == '=') {
                            codigo = codigo + caracter;
                            lista_tokens.add(new Token(codigo, "-"));
                        } else {
                            //hay que poner que es error, pero no sé como ponerlo exactamente
                        }
                        lectura = buffer.read();
                        break;

                    case '|':
                        codigo = codigo + caracter;
                        lectura = buffer.read();
                        caracter = (char) lectura;
                        if (caracter == '|') {
                            codigo = codigo + caracter;
                            lista_tokens.add(new Token(codigo, "-"));
                        } else {
                            //hay que poner que es error, pero no sé como ponerlo exactamente
                        }
                        lectura = buffer.read();
                        break;

                    case '&':
                        codigo = codigo + caracter;
                        lectura = buffer.read();
                        caracter = (char) lectura;
                        if (caracter == '&') {
                            codigo = codigo + caracter;
                            lista_tokens.add(new Token(codigo, "-"));
                        } else {
                            //hay que poner que es error, pero no sé como ponerlo exactamente
                        }
                        lectura = buffer.read();
                        break;

                    case '=':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case ',':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case ';':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '+':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '-':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '(':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case ')':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '{':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '}':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '<':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;

                    case '>':
                        codigo = codigo + caracter;
                        lista_tokens.add(new Token(codigo, "-"));
                        lectura = buffer.read();
                        break;
                }
            }

        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        }
    }

    public static void main(String[] args) {
        //archivo tiene que ser o la ruta del archivo a leer o el nombre
        File archivo = new File("fuente.txt");
        try {
            FileReader fuente = new FileReader(archivo);
            BufferedReader buffer = new BufferedReader(fuente);
        } catch (Exception e) {
            System.out.println("Error al abrir el archivo");
        }
    }
}

class Token {
    String codigo;
    String atributo;

    Token(String codigo, String atributo) {
        this.codigo = codigo;
        this.atributo = atributo;
    }
}
