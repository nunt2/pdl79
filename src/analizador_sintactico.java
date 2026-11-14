
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Stack;

public class analizador_sintactico {

    public static ArrayList<String> terminales = new ArrayList<>();
    public static ArrayList<String> no_terminales = new ArrayList<>();

    public static Stack<String> pila = new Stack<>();
    public static LinkedList<String> fila = new LinkedList<>();

    public static HashMap<String, Integer> mapa = new HashMap<>();

    private static final java.util.Set<String> TRAS_OPERANDO = new java.util.HashSet<>(Arrays.asList("U", "J1", "H1", "G1", "E1"));
    private static final java.util.Set<String> EXIGE_OPERANDO = new java.util.HashSet<>(Arrays.asList("E", "G", "H", "J", "A"));
    private static final java.util.Set<String> OPERANDOS = new java.util.HashSet<>(Arrays.asList("ID", "ENTERO", "REAL", "CADENA", "TRUE", "FALSE"));

    public static final String[] producciones = {
        "", // 0 caso error
        "B S", // 1
        "F S", // 2
        "", // 3
        "IF ( E ) C", // 4
        "WHILE ( E ) { D }",// 5
        "LET ID T ;", // 6
        "C", // 7
        "ID R ;", // 8
        "ECHO E ;", // 9
        "PROMPT ID ;", // 10
        "RETURN N ;", // 11
        "= E", // 12
        "( L )", // 13
        "*= E", // 14
        "B D", // 15
        "", // 16
        "G E1", // 17
        "|| G E1", // 18
        "", // 19
        "H G1", // 20
        "&& H G1", // 21
        "", // 22
        "J H1", // 23
        "< J H1", // 24
        "> J H1", // 25
        "", // 26
        "A J1", // 27
        "+ A J1", // 28
        "- A J1", // 29
        "", // 30
        "ID U", // 31
        "( E )", // 32
        "CADENA", // 33
        "ENTERO", // 34
        "REAL", // 35
        "TRUE", // 36
        "FALSE", // 37
        "( L )", // 38
        "", // 39
        "E M", // 40
        "", // 41
        ", E M", // 42
        "", // 43
        "E", // 44
        "", // 45
        "FUNCTION ID O ( P ) { D }", // 46
        "T", // 47
        "VOID", // 48
        "ID T Q", // 49
        "VOID", // 50
        ", ID T Q", // 51
        "", // 52
        "INT", // 53
        "FLOAT", // 54
        "BOOLEAN", // 55
        "STRING", // 56
    };

    private final PrintWriter ficheroParse;

    String parse = "Descendente ";

    public static final int[][] tabla = new int[23][33];

    public analizador_sintactico(PrintWriter ficheroParse, BufferedReader buffer) {
        this.ficheroParse = ficheroParse;

        pila.push("$");
        pila.push("S");

        try {
            String token = buffer.readLine();
            while (token != null) {
                String[] arr = token.split(" ");
                fila.addLast(arr[1]);
                token = buffer.readLine();
            }
            fila.addLast("$");
        } catch (java.io.IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        mapa.put("S", 0);
        mapa.put("B", 1);
        mapa.put("C", 2);
        mapa.put("R", 3);
        mapa.put("D", 4);
        mapa.put("E", 5);
        mapa.put("E1", 6);
        mapa.put("G", 7);
        mapa.put("G1", 8);
        mapa.put("H", 9);
        mapa.put("H1", 10);
        mapa.put("J", 11);
        mapa.put("J1", 12);
        mapa.put("A", 13);
        mapa.put("U", 14);
        mapa.put("L", 15);
        mapa.put("M", 16);
        mapa.put("N", 17);
        mapa.put("F", 18);
        mapa.put("O", 19);
        mapa.put("P", 20);
        mapa.put("Q", 21);
        mapa.put("T", 22);

        mapa.put("FUNCTION", 0);
        mapa.put("ID", 1);
        mapa.put("INT", 2);
        mapa.put("ENTERO", 3);
        mapa.put("FLOAT", 4);
        mapa.put("REAL", 5);
        mapa.put("BOOLEAN", 6);
        mapa.put("STRING", 7);
        mapa.put("CADENA", 8);
        mapa.put("VOID", 9);
        mapa.put("ECHO", 10);
        mapa.put("IF", 11);
        mapa.put("WHILE", 12);
        mapa.put("LET", 13);
        mapa.put("PROMPT", 14);
        mapa.put("RETURN", 15);
        mapa.put(";", 16);
        mapa.put(",", 17);
        mapa.put("(", 18);
        mapa.put(")", 19);
        mapa.put("{", 20);
        mapa.put("}", 21);
        mapa.put("=", 22);
        mapa.put("*=", 23);
        mapa.put("+", 24);
        mapa.put("-", 25);
        mapa.put("||", 26);
        mapa.put("&&", 27);
        mapa.put("<", 28);
        mapa.put(">", 29);
        mapa.put("TRUE", 30);
        mapa.put("FALSE", 31);
        mapa.put("$", 32);

        no_terminales.add("S");
        no_terminales.add("B");
        no_terminales.add("C");
        no_terminales.add("R");
        no_terminales.add("D");
        no_terminales.add("E");
        no_terminales.add("E1");
        no_terminales.add("G");
        no_terminales.add("G1");
        no_terminales.add("H");
        no_terminales.add("H1");
        no_terminales.add("J");
        no_terminales.add("J1");
        no_terminales.add("A");
        no_terminales.add("U");
        no_terminales.add("L");
        no_terminales.add("M");
        no_terminales.add("N");
        no_terminales.add("F");
        no_terminales.add("O");
        no_terminales.add("P");
        no_terminales.add("Q");
        no_terminales.add("T");

        terminales.add("FUNCTION");
        terminales.add("ID");
        terminales.add("INT");
        terminales.add("ENTERO");
        terminales.add("FLOAT");
        terminales.add("REAL");
        terminales.add("BOOLEAN");
        terminales.add("STRING");
        terminales.add("CADENA");
        terminales.add("VOID");
        terminales.add("ECHO");
        terminales.add("IF");
        terminales.add("WHILE");
        terminales.add("LET");
        terminales.add("PROMPT");
        terminales.add("RETURN");
        terminales.add(";");
        terminales.add(",");
        terminales.add("(");
        terminales.add(")");
        terminales.add("{");
        terminales.add("}");
        terminales.add("=");
        terminales.add("*=");
        terminales.add("+");
        terminales.add("-");
        terminales.add("||");
        terminales.add("&&");
        terminales.add("<");
        terminales.add(">");
        terminales.add("TRUE");
        terminales.add("FALSE");

        for (int[] filaTabla : tabla) {
            Arrays.fill(filaTabla, 0);
        }

        tabla[mapa.get("S")][mapa.get("FUNCTION")] = 2;
        tabla[mapa.get("S")][mapa.get("ID")] = 1;
        tabla[mapa.get("S")][mapa.get("ECHO")] = 1;
        tabla[mapa.get("S")][mapa.get("IF")] = 1;
        tabla[mapa.get("S")][mapa.get("WHILE")] = 1;
        tabla[mapa.get("S")][mapa.get("LET")] = 1;
        tabla[mapa.get("S")][mapa.get("PROMPT")] = 1;
        tabla[mapa.get("S")][mapa.get("RETURN")] = 1;
        tabla[mapa.get("S")][mapa.get("$")] = 3;

        tabla[mapa.get("B")][mapa.get("ID")] = 7;
        tabla[mapa.get("B")][mapa.get("ECHO")] = 7;
        tabla[mapa.get("B")][mapa.get("IF")] = 4;
        tabla[mapa.get("B")][mapa.get("WHILE")] = 5;
        tabla[mapa.get("B")][mapa.get("LET")] = 6;
        tabla[mapa.get("B")][mapa.get("PROMPT")] = 7;
        tabla[mapa.get("B")][mapa.get("RETURN")] = 7;

        tabla[mapa.get("C")][mapa.get("ID")] = 8;
        tabla[mapa.get("C")][mapa.get("ECHO")] = 9;
        tabla[mapa.get("C")][mapa.get("PROMPT")] = 10;
        tabla[mapa.get("C")][mapa.get("RETURN")] = 11;

        tabla[mapa.get("R")][mapa.get("(")] = 13;
        tabla[mapa.get("R")][mapa.get("=")] = 12;
        tabla[mapa.get("R")][mapa.get("*=")] = 14;

        tabla[mapa.get("D")][mapa.get("ID")] = 15;
        tabla[mapa.get("D")][mapa.get("ECHO")] = 15;
        tabla[mapa.get("D")][mapa.get("IF")] = 15;
        tabla[mapa.get("D")][mapa.get("WHILE")] = 15;
        tabla[mapa.get("D")][mapa.get("LET")] = 15;
        tabla[mapa.get("D")][mapa.get("PROMPT")] = 15;
        tabla[mapa.get("D")][mapa.get("RETURN")] = 15;
        tabla[mapa.get("D")][mapa.get("}")] = 16;

        tabla[mapa.get("E")][mapa.get("ID")] = 17;
        tabla[mapa.get("E")][mapa.get("ENTERO")] = 17;
        tabla[mapa.get("E")][mapa.get("REAL")] = 17;
        tabla[mapa.get("E")][mapa.get("CADENA")] = 17;
        tabla[mapa.get("E")][mapa.get("(")] = 17;
        tabla[mapa.get("E")][mapa.get("TRUE")] = 17;
        tabla[mapa.get("E")][mapa.get("FALSE")] = 17;

        tabla[mapa.get("E1")][mapa.get(";")] = 19;
        tabla[mapa.get("E1")][mapa.get(",")] = 19;
        tabla[mapa.get("E1")][mapa.get(")")] = 19;
        tabla[mapa.get("E1")][mapa.get("||")] = 18;

        tabla[mapa.get("G")][mapa.get("ID")] = 20;
        tabla[mapa.get("G")][mapa.get("ENTERO")] = 20;
        tabla[mapa.get("G")][mapa.get("REAL")] = 20;
        tabla[mapa.get("G")][mapa.get("CADENA")] = 20;
        tabla[mapa.get("G")][mapa.get("(")] = 20;
        tabla[mapa.get("G")][mapa.get("TRUE")] = 20;
        tabla[mapa.get("G")][mapa.get("FALSE")] = 20;

        tabla[mapa.get("G1")][mapa.get(";")] = 22;
        tabla[mapa.get("G1")][mapa.get(",")] = 22;
        tabla[mapa.get("G1")][mapa.get(")")] = 22;
        tabla[mapa.get("G1")][mapa.get("||")] = 22;
        tabla[mapa.get("G1")][mapa.get("&&")] = 21;

        tabla[mapa.get("H")][mapa.get("ID")] = 23;
        tabla[mapa.get("H")][mapa.get("ENTERO")] = 23;
        tabla[mapa.get("H")][mapa.get("REAL")] = 23;
        tabla[mapa.get("H")][mapa.get("CADENA")] = 23;
        tabla[mapa.get("H")][mapa.get("(")] = 23;
        tabla[mapa.get("H")][mapa.get("TRUE")] = 23;
        tabla[mapa.get("H")][mapa.get("FALSE")] = 23;

        tabla[mapa.get("H1")][mapa.get(";")] = 26;
        tabla[mapa.get("H1")][mapa.get(",")] = 26;
        tabla[mapa.get("H1")][mapa.get(")")] = 26;
        tabla[mapa.get("H1")][mapa.get("||")] = 26;
        tabla[mapa.get("H1")][mapa.get("&&")] = 26;
        tabla[mapa.get("H1")][mapa.get("<")] = 24;
        tabla[mapa.get("H1")][mapa.get(">")] = 25;

        tabla[mapa.get("J")][mapa.get("ID")] = 27;
        tabla[mapa.get("J")][mapa.get("ENTERO")] = 27;
        tabla[mapa.get("J")][mapa.get("REAL")] = 27;
        tabla[mapa.get("J")][mapa.get("CADENA")] = 27;
        tabla[mapa.get("J")][mapa.get("(")] = 27;
        tabla[mapa.get("J")][mapa.get("TRUE")] = 27;
        tabla[mapa.get("J")][mapa.get("FALSE")] = 27;

        tabla[mapa.get("J1")][mapa.get(";")] = 30;
        tabla[mapa.get("J1")][mapa.get(",")] = 30;
        tabla[mapa.get("J1")][mapa.get(")")] = 30;
        tabla[mapa.get("J1")][mapa.get("+")] = 28;
        tabla[mapa.get("J1")][mapa.get("-")] = 29;
        tabla[mapa.get("J1")][mapa.get("||")] = 30;
        tabla[mapa.get("J1")][mapa.get("&&")] = 30;
        tabla[mapa.get("J1")][mapa.get("<")] = 30;
        tabla[mapa.get("J1")][mapa.get(">")] = 30;

        tabla[mapa.get("A")][mapa.get("ID")] = 31;
        tabla[mapa.get("A")][mapa.get("ENTERO")] = 34;
        tabla[mapa.get("A")][mapa.get("REAL")] = 35;
        tabla[mapa.get("A")][mapa.get("CADENA")] = 33;
        tabla[mapa.get("A")][mapa.get("(")] = 32;
        tabla[mapa.get("A")][mapa.get("TRUE")] = 36;
        tabla[mapa.get("A")][mapa.get("FALSE")] = 37;

        tabla[mapa.get("U")][mapa.get(";")] = 39;
        tabla[mapa.get("U")][mapa.get(",")] = 39;
        tabla[mapa.get("U")][mapa.get("(")] = 38;
        tabla[mapa.get("U")][mapa.get(")")] = 39;
        tabla[mapa.get("U")][mapa.get("+")] = 39;
        tabla[mapa.get("U")][mapa.get("-")] = 39;
        tabla[mapa.get("U")][mapa.get("||")] = 39;
        tabla[mapa.get("U")][mapa.get("&&")] = 39;
        tabla[mapa.get("U")][mapa.get("<")] = 39;
        tabla[mapa.get("U")][mapa.get(">")] = 39;

        tabla[mapa.get("L")][mapa.get("ID")] = 40;
        tabla[mapa.get("L")][mapa.get("ENTERO")] = 40;
        tabla[mapa.get("L")][mapa.get("REAL")] = 40;
        tabla[mapa.get("L")][mapa.get("CADENA")] = 40;
        tabla[mapa.get("L")][mapa.get("(")] = 40;
        tabla[mapa.get("L")][mapa.get(")")] = 41;
        tabla[mapa.get("L")][mapa.get("TRUE")] = 40;
        tabla[mapa.get("L")][mapa.get("FALSE")] = 40;

        tabla[mapa.get("M")][mapa.get(",")] = 42;
        tabla[mapa.get("M")][mapa.get(")")] = 43;

        tabla[mapa.get("N")][mapa.get("ID")] = 44;
        tabla[mapa.get("N")][mapa.get("ENTERO")] = 44;
        tabla[mapa.get("N")][mapa.get("REAL")] = 44;
        tabla[mapa.get("N")][mapa.get("CADENA")] = 44;
        tabla[mapa.get("N")][mapa.get(";")] = 45;
        tabla[mapa.get("N")][mapa.get("(")] = 44;
        tabla[mapa.get("N")][mapa.get("TRUE")] = 44;
        tabla[mapa.get("N")][mapa.get("FALSE")] = 44;

        tabla[mapa.get("F")][mapa.get("FUNCTION")] = 46;

        tabla[mapa.get("O")][mapa.get("INT")] = 47;
        tabla[mapa.get("O")][mapa.get("FLOAT")] = 47;
        tabla[mapa.get("O")][mapa.get("BOOLEAN")] = 47;
        tabla[mapa.get("O")][mapa.get("STRING")] = 47;
        tabla[mapa.get("O")][mapa.get("VOID")] = 48;

        tabla[mapa.get("P")][mapa.get("ID")] = 49;
        tabla[mapa.get("P")][mapa.get("VOID")] = 50;

        tabla[mapa.get("Q")][mapa.get(",")] = 51;
        tabla[mapa.get("Q")][mapa.get(")")] = 52;

        tabla[mapa.get("T")][mapa.get("INT")] = 53;
        tabla[mapa.get("T")][mapa.get("FLOAT")] = 54;
        tabla[mapa.get("T")][mapa.get("BOOLEAN")] = 55;
        tabla[mapa.get("T")][mapa.get("STRING")] = 56;

    }

    public void genParse() {
        ficheroParse.println(parse);
    }

    private static String nombreToken(String simbolo) {
        switch (simbolo) {
            case "ASIG":
                return "=";
            case "ASIGM":
                return "*=";
            case "COMA":
                return ",";
            case "PCOMA":
                return ";";
            case "SUMA":
                return "+";
            case "RESTA":
                return "-";
            case "MENOR":
                return "<";
            case "MAYOR":
                return ">";
            case "PARA":
                return "(";
            case "PARC":
                return ")";
            case "LLAVEA":
                return "{";
            case "LLAVEC":
                return "}";
            case "AND":
                return "&&";
            case "OR":
                return "||";
            default:
                return simbolo;   //Para los ID,REAL,ENTERO o CADENA
        }
    }

    private static String simboloToken(String simbolo) {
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

    private static String describirError(String X, String a) {
        if (TRAS_OPERANDO.contains(X) && OPERANDOS.contains(a)) {
            return "No pueden aparecer dos operandos consecutivos: falta un operador antes de " + a;
        }
        if (EXIGE_OPERANDO.contains(X)) {
            return "Falta un operando: se esperaba un operando y ha llegado " + a;
        }
        return "Token inesperado " + a;
    }

    public boolean analizar() {
        String X = pila.pop();
            String a = fila.remove();
        while (!"$".equals(X)) {
            if (terminales.contains(X)) {
                String esperado = simboloToken(X);
                if (!esperado.equals(a)) {
                    System.out.println("Error sintáctico: se esperaba " + esperado + " y ha llegado " + a);
                    return false;
                }
                X = pila.pop();
                a = fila.remove();
            } else {
                Integer col = mapa.get(nombreToken(a));
                Integer fil = mapa.get(X);
                if (col == null || fil == null) {
                    System.out.println("Error sintáctico: símbolo desconocido (" + X + ", " + a + ")");
                    return false;
                }
                int caso = tabla[fil][col];
                if (caso != 0) {
                    String produc = producciones[caso];
                    if (!produc.isEmpty()) {
                        String[] simbolos = produc.split(" ");
                        for (int i = simbolos.length - 1; i >= 0; i--) {
                            pila.push(simbolos[i]);
                        }
                    }
                    X = pila.pop();
                    parse = parse + caso + " ";
                } else {
                    System.out.println("Error sintáctico: " + describirError(X, a));
                    return false;
                }
            }
        }
        if (!a.equals("$")) {
            System.out.println("Error sintáctico: hay tokens extra");
            return false;
        }
        return true;
    }

}
