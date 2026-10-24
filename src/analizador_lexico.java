
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class analizador_lexico {

    public static final int MAX_ENTERO = 32767;
    static final int MAX_CADENA = 64;
    private final PrintWriter ficheroTokens;
    private final PrintWriter fichero_ts;
    public static ArrayList<String> palabras_reservadas = new ArrayList<String>();
    public static ArrayList<Token> lista_tokens = new ArrayList<Token>();
    public static ArrayList<String> tabla_simbolos = new ArrayList<String>();
    static int linea = 1;
    static int cont_ts;
    public static ArrayList<String> errores = new ArrayList<String>();

    public analizador_lexico(PrintWriter ficheroTokens, PrintWriter fichero_ts) {
        this.ficheroTokens = ficheroTokens;
        this.fichero_ts = fichero_ts;
        cont_ts = 0;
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
        //No se si hay mas palabras reservadas, habría que repasarlas
    }

    private void genToken() {
        Iterator<Token> it = lista_tokens.iterator();
        Token token;
        while (it.hasNext()) {
            token = it.next();
            ficheroTokens.println("< " + token.codigo + " , " + (token.atributo == null || token.atributo.equals("-") ? "-" : token.atributo) + " >");
        }
    }

    private void genTS() {
        Iterator<String> it = tabla_simbolos.iterator();
        String palabra;
        fichero_ts.println("Tabla #1 :");
        fichero_ts.println();
        while (it.hasNext()) {
            palabra = it.next();
            fichero_ts.println("* LEXEMA : '" + palabra + "'");
        }
    }

    private static boolean esLetra(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    private static String nombreToken(String simbolo) {
        switch (simbolo) {
            case "=":
                return "ASIG";
            case "*=":
                return "ASIGM";
            case ",":
                return "COMA";
            case ";":
                return "PCOMA";
            case "+":
                return "SUMA";
            case "-":
                return "RESTA";
            case "<":
                return "MENOR";
            case ">":
                return "MAYOR";
            case "(":
                return "PARA";
            case ")":
                return "PARC";
            case "{":
                return "LLAVEA";
            case "}":
                return "LLAVEC";
            case "&&":
                return "AND";
            case "||":
                return "OR";
            default:
                return simbolo;   //Para los ID,REAL,ENTERO o CADENA
        }
    }

    private static void error(int codigo, int lineaError, String mensaje) {
        throw new Token.ErrorLexico(codigo, lineaError, mensaje);
    }

    public static void print(PrintWriter ficheroTokens) {

    }

    public void analizar(BufferedReader buffer) {
        //Lee un caracter como un int, -1 si es error
        try {
            int lectura = buffer.read();
            char caracter;
            while (lectura >= 0) {
                try {
                    String codigo = "";
                    caracter = (char) lectura;
                    switch (caracter) {
                        case '/':
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            if (caracter == '*') {
                                int lineaComentario = linea;
                                boolean cerrado = false;
                                lectura = buffer.read();
                                caracter = (char) lectura;
                                while (!cerrado) {
                                    if (lectura < 0) {
                                        //es error,porque no han cerrado bien el comentario
                                        error(9, lineaComentario, "Comentario sin cerrar");
                                    }
                                    if (caracter == '\n') {
                                        linea++;
                                    }
                                    if (caracter == '*') {
                                        lectura = buffer.read();
                                        caracter = (char) lectura;
                                        if (caracter == '/') {
                                            cerrado = true;
                                        }
                                        //si no es /,vuelve a mirar por si es otro *,un salto de línea o el final
                                    } else {
                                        lectura = buffer.read();
                                        caracter = (char) lectura;
                                    }
                                }
                                //si es / no hace nada,porque es un comentario,así que pasa al siguinete
                                lectura = buffer.read();

                            } else {
                                error(8, linea, "Se esperaba un '*' después del '/'");
                            }
                            break;
                        case '*':
                            codigo = codigo + caracter;
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            if (caracter == '=') {
                                codigo = codigo + caracter;
                                lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            } else {
                                error(4, linea, "Se esperaba un '=' después del '*'");
                            }
                            lectura = buffer.read();
                            break;

                        case '|':
                            codigo = codigo + caracter;
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            if (caracter == '|') {
                                codigo = codigo + caracter;
                                lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            } else {
                                error(5, linea, "Se esperaba un '|' después del '|'");
                            }
                            lectura = buffer.read();
                            break;

                        case '&':
                            codigo = codigo + caracter;
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            if (caracter == '&') {
                                codigo = codigo + caracter;
                                lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            } else {
                                error(5, linea, "Se esperaba un '&' después del '&'");
                            }
                            lectura = buffer.read();
                            break;

                        case '=':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case ',':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case ';':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '+':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '-':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '(':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case ')':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '{':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '}':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '<':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        case '>':
                            codigo = codigo + caracter;
                            lista_tokens.addLast(new Token(nombreToken(codigo), "-"));
                            lectura = buffer.read();
                            break;

                        //Delimitadores (Del)
                        case ' ':
                        case '\n':
                        case '\r':
                        case '\t':
                            if (caracter == '\n') {
                                linea++;
                            }
                            lectura = buffer.read();
                            break;

                        //Cadenas: lo identifica entre comillas simples,y en el fichero de tokens lo escribe con comillas dobles 
                        case '\'': {
                            int lineaCadena = linea;
                            String cadena = "";
                            int cont = 0;
                            lectura = buffer.read();
                            caracter = (char) lectura;
                            while (lectura >= 0 && caracter != '\'') {
                                if (caracter == '\n') {
                                    linea++;
                                }
                                cadena = cadena + caracter;
                                cont++;
                                lectura = buffer.read();
                                caracter = (char) lectura;
                            }
                            if (lectura < 0) {
                                error(3, lineaCadena, "Cadena sin cerrar");
                            }
                            if (cont > MAX_CADENA) {
                                lectura = buffer.read();
                                error(7, lineaCadena, "Cadena fuera de rango (máximo " + MAX_CADENA + " caracteres)");
                            }
                            lista_tokens.addLast(new Token("CADENA", "\"" + cadena + "\""));
                            lectura = buffer.read();
                            break;
                        }

                        default:
                            if (esLetra(caracter) || caracter == '_') {
                                String lexema = "";
                                while (esLetra(caracter) || esDigito(caracter) || caracter == '_') {
                                    lexema = lexema + caracter;
                                    lectura = buffer.read();
                                    caracter = (char) lectura;
                                }
                                // Si es palabra reservada no debería lanzar error?
                                if (palabras_reservadas.contains(lexema)) {
                                    lista_tokens.addLast(new Token(lexema.toUpperCase(), null));
                                } else {
                                    if (tabla_simbolos.contains(lexema)) {
                                        lista_tokens.addLast(new Token("ID", "" + tabla_simbolos.indexOf(lexema)));
                                    } else {
                                        lista_tokens.addLast(new Token("ID", "" + cont_ts));
                                        tabla_simbolos.addLast(lexema);
                                        cont_ts++;
                                    }
                                }
                            } else if (esDigito(caracter)) {
                                int numero = 0;
                                String lexema = "";
                                while (esDigito(caracter)) {
                                    if (numero <= MAX_ENTERO) {
                                        numero = numero * 10 + (caracter - '0');
                                    }
                                    lexema = lexema + caracter;
                                    lectura = buffer.read();
                                    caracter = (char) lectura;
                                }
                                if (caracter == '.') {
                                    lexema = lexema + caracter;
                                    lectura = buffer.read();
                                    caracter = (char) lectura;
                                    if (!esDigito(caracter)) {
                                        error(2, linea, "Faltan los digitos del decimal para que sea un real");
                                    }
                                    while (esDigito(caracter)) {
                                        lexema = lexema + caracter;
                                        lectura = buffer.read();
                                        caracter = (char) lectura;
                                    }
                                    lista_tokens.addLast(new Token("REAL", lexema));
                                } else {
                                    if (numero > MAX_ENTERO) {
                                        error(6, linea, "Entero fuera de rango (máximo " + MAX_ENTERO + ")");
                                    }
                                    lista_tokens.addLast(new Token("ENTERO", String.valueOf(numero)));
                                }
                            } else {
                                error(1, linea, "Carácter no válido: '" + caracter + "'");
                            }
                            break;
                    }
                } catch (Token.ErrorLexico e) {
                    errores.addLast("Error léxico " + e.codigo + " (línea " + e.linea + "): " + e.getMessage());
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        //archivo tiene que ser o la ruta del archivo a leer o el nombre
        System.out.println("Escriba el nombre del archivo a compilar");
        Scanner escan = new Scanner(System.in);
        String nombre = escan.nextLine();
        File archivo = new File(nombre);
        escan.close();
        try {
            FileReader fuente = new FileReader(archivo);
            BufferedReader buffer = new BufferedReader(fuente);
            PrintWriter fichero_tokens = new PrintWriter("fichero_tokens.txt");
            PrintWriter fichero_ts = new PrintWriter("fichero_ts.txt");
            analizador_lexico PDL = new analizador_lexico(fichero_tokens, fichero_ts);
            PDL.analizar(buffer);
            /*Esto es un bucle para ver la lista de tokens que se crea, porque no se imprime nada en el archivo fichero_tokens
            Iterator<Token> it = PDL.lista_tokens.iterator();
            while (it.hasNext()) {
                Token prueba = it.next();
                System.out.println("" + prueba.codigo + "," + prueba.atributo);
            }
             */
            PDL.genToken();
            PDL.genTS();
            fichero_ts.close();
            fichero_tokens.close();
            buffer.close();
            for (String e : errores) {
                System.out.println(e);
            }

        } catch (Exception e) {
            System.err.println("Error al abrir el archivo");
        }
    }
}

class Token {

    String codigo;
    String atributo;

    Token(String cod, String atrib) {
        codigo = cod;
        atributo = atrib;
    }

    static class ErrorLexico extends RuntimeException {

        int codigo;
        int linea;
//Muestra error según el criterio

        ErrorLexico(int cod, int line, String mensaje) {
            super(mensaje);
            codigo = cod;
            linea = line;
        }
    }
}
