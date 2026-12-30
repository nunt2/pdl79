
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Stack;

public class analizador_SS {

    public static ArrayList<String> terminales = new ArrayList<>();
    public static ArrayList<String> no_terminales = new ArrayList<>();

    public static Stack<Simb_c> pila = new Stack<>();
    public static Stack<Simb_c> aux = new Stack<>();

    public static LinkedList<String> fila = new LinkedList<>();

    public static HashMap<String, Integer> mapa = new HashMap<>();

    private static final java.util.Set<String> TRAS_OPERANDO = new java.util.HashSet<>(Arrays.asList("U", "J1", "H1", "G1", "E1"));
    private static final java.util.Set<String> EXIGE_OPERANDO = new java.util.HashSet<>(Arrays.asList("E", "G", "H", "J", "A"));
    private static final java.util.Set<String> OPERANDOS = new java.util.HashSet<>(Arrays.asList("ID", "ENTERO", "REAL", "CADENA", "TRUE", "FALSE"));

    private final ArrayList<Token> tokens;
    private int posToken = 0;
    private Token tokA = new Token("$", null);
    private Token tokAnt = new Token("$", null);
    String mensajeError = "";
    private String tipoActual = null;

    public static final String[] producciones = {
        "", // 0 caso error
        "B S {1}", // 1
        "F S {2}", // 2
        "", // 3
        "IF ( E ) {4.1} C {4}", // 4
        "WHILE ( E ) {5.1} { D } {5}", // 5
        "LET ID T ; {6}", // 6
        "C {7}", // 7
        "ID {8.1} R ; {8}", // 8
        "ECHO E ; {9}", // 9
        "PROMPT ID ; {10}", // 10
        "RETURN N ; {11}", // 11
        "= E {12}", // 12
        "( L ) {13}", // 13
        "*= E {14}", // 14
        "B D {15}", // 15
        "", // 16
        "G E1 {17}", // 17
        "|| G E1 {18}", // 18
        "", // 19
        "H G1 {20}", // 20
        "&& H G1 {21}", // 21
        "", // 22
        "J H1 {23}", // 23
        "< J H1 {24}", // 24
        "> J H1 {25}", // 25
        "", // 26
        "A J1 {27}", // 27
        "+ A J1 {28}", // 28
        "- A J1 {29}", // 29
        "", // 30
        "ID {31.1} U {31}", // 31
        "( E ) {32}", // 32
        "CADENA {33}", // 33
        "ENTERO {34}", // 34
        "REAL {35}", // 35
        "TRUE {36}", // 36
        "FALSE {37}", // 37
        "( L ) {38}", // 38
        "", // 39
        "E M {40}", // 40
        "", // 41
        ", E M {42}", // 42
        "", // 43
        "E {44}", // 44
        "", // 45
        "FUNCTION ID {46.1} O {46.2} ( P ) {46.3} { D } {46}", // 46
        "T {47}", // 47
        "VOID {48}", // 48
        "ID T {49.1} Q {49}", // 49
        "VOID {50}", // 50
        ", ID T {51.1} Q {51}", // 51
        "", // 52
        "INT {53}", // 53
        "FLOAT {54}", // 54
        "BOOLEAN {55}", // 55
        "STRING {56}", // 56
    };

    private final PrintWriter ficheroParse;
    private final PrintWriter ficheroTS;

    String parse = "Descendente ";

    public static final int[][] tabla = new int[23][33];

    public analizador_SS(PrintWriter ficheroParse, PrintWriter ficheroTS, ArrayList<Token> tokens) {
        this.ficheroParse = ficheroParse;
        this.ficheroTS = ficheroTS;

        this.tokens = tokens;
        pila.push(new Simb_c("$"));
        pila.push(new Simb_c("S"));
        inicializar();
    }

    private void inicializar() {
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

    private void avanzar() {
        tokAnt = tokA;
        if (posToken < tokens.size()) {
            tokA = tokens.get(posToken++);
        } else {
            tokA = new Token("$", null);
            tokA.linea = tokens.isEmpty() ? 1 : tokens.get(tokens.size() - 1).linea;
        }
    }

    private String lexema(Token t) {
        switch (t.codigo) {
            case "$":
                return "fin del programa";
            case "ID":
                return t.lexema;
            case "ENTERO":
            case "REAL":
            case "CADENA":
                return t.atributo;
            default:
                String s = nombreToken(t.codigo);
                return Character.isLetter(s.charAt(0)) ? s.toLowerCase() : s;
        }
    }

    private String operando(Token t) {
        if (t.codigo.equals("PARA") || t.codigo.equals("PARC")) {
            return "una expresión entre paréntesis";
        }
        return lexema(t);
    }

    private static String desc(String sim) {
        switch (sim) {
            case "ID":
                return "un identificador";
            case "ENTERO":
                return "un número entero";
            case "REAL":
                return "un número real";
            case "CADENA":
                return "una cadena";
            case "$":
                return "el final del programa";
            default:
                return Character.isLetter(sim.charAt(0)) ? "'" + sim.toLowerCase() + "'" : "'" + sim + "'";
        }
    }

    private static String nombreOperador(String codigo) {
        switch (codigo) {
            case "SUMA":
                return "suma";
            case "RESTA":
                return "resta";
            case "AND":
                return "Y lógico (&&)";
            case "OR":
                return "O lógico (||)";
            case "MENOR":
                return "menor (<)";
            case "MAYOR":
                return "mayor (>)";
            default:
                return null;
        }
    }

    private String esperados(String X) {
        ArrayList<String> lista = new ArrayList<>();
        for (String t : terminales) {
            if (tabla[mapa.get(X)][mapa.get(t)] != 0) {
                lista.add(desc(t));
            }
        }
        if (tabla[mapa.get(X)][mapa.get("$")] != 0) {
            lista.add(desc("$"));
        }
        return String.join(", ", lista);
    }

    private String describirError(String X) {
        String a = tokA.codigo;
        boolean empiezaOperando = OPERANDOS.contains(a) || a.equals("PARA");
        boolean terminaOperando = OPERANDOS.contains(tokAnt.codigo) || tokAnt.codigo.equals("PARC");
        if (TRAS_OPERANDO.contains(X) && empiezaOperando && terminaOperando) {
            return "Hay una expresión con dos operandos, pero sin operador. El primer operando es "
                    + operando(tokAnt) + " y el segundo operando es " + operando(tokA);
        }
        if (EXIGE_OPERANDO.contains(X)) {
            String op = nombreOperador(tokAnt.codigo);
            if (op == null) {
                op = nombreOperador(a);
            }
            if (op != null) {
                return "El operador binario " + op + " requiere dos operandos, pero solo tiene uno";
            }
            return "Falta una expresión después de " + lexema(tokAnt) + " (se ha encontrado " + lexema(tokA) + ")";
        }
        if (TRAS_OPERANDO.contains(X)) {
            return "Se esperaba un operador o el final de la sentencia (';'), pero se ha encontrado " + lexema(tokA);
        }
        return "Se ha encontrado " + lexema(tokA) + " y se esperaba: " + esperados(X);
    }

    private void error(String mensaje) {
        mensajeError = "Error sintáctico (línea " + tokA.linea + "): " + mensaje;
        System.out.println(mensajeError);
    }

    private boolean esAccion(String simbolo) {
        return simbolo != null && simbolo.startsWith("{") && simbolo.endsWith("}");
    }

    public boolean analizar() {
        avanzar();
        Simb_c X = pila.pop();
        String a = tokA.codigo;
        while (!"$".equals(X.nombre)) {
            if (terminales.contains(X.nombre)) {
                String esperado = simboloToken(X.nombre);
                if (!esperado.equals(a)) {
                    error("Se esperaba " + desc(X.nombre) + " pero se ha encontrado " + lexema(tokA));
                    return false;
                }
                X = pila.pop();
                avanzar();
                a = tokA.codigo;
            } else if (esAccion(X.nombre)) {
                /*Switch */
                X = pila.pop();
                avanzar();
            } else {
                Integer col = mapa.get(nombreToken(a));
                Integer fil = mapa.get(X.nombre);
                if (col == null || fil == null) {
                    error("símbolo desconocido (" + X.nombre + ", " + a + ")");
                    return false;
                }
                int caso = tabla[fil][col];
                if (caso != 0) {
                    String produc = producciones[caso];
                    if (!produc.isEmpty()) {
                        String[] simbolos = produc.split(" ");
                        for (int i = simbolos.length - 1; i >= 0; i--) {
                            pila.push(new Simb_c(simbolos[i]));
                        }
                    }
                    X = pila.pop();
                    parse = parse + caso + " ";
                } else {
                    error(describirError(X.nombre));
                    return false;
                }
            }
        }
        if (!a.equals("$")) {
            error("hay tokens después del final del programa");
            return false;
        }
        return true;
    }

    private int ejecutar(String accion) {
        if (accion.contains(".")) {
            return -1;
        }
        int regla = Integer.parseInt(accion.replace("{", "").replace("}", ""));
        switch (regla) {
            case 1: 
                break;
            case 2:
                break;         
            case 3:
                break;
            case 4:
                break; 
            case 5:
                break;
            case 6:
                break; 
            case 7:
                break; 
            case 8:
                break; 
            case 9:
                break; 
            case 10:
                break; 
            case 11:
                break;
            case 12:
                break; 
            case 13:
                break; 
            case 14:
                break;
            case 15:
                break; 
            case 16:
                break;
            case 17:
                break;
            case 18:
                break; 
            case 19:
                break;
            case 20:
                break; 
            case 21:
                break; 
            case 22:
                break;
            case 23:
                break; 
            case 24:
                break; 
            case 25:
                break; 
            case 26:
                break;
            case 27:
                break; 
            case 28:
                break; 
            case 29:
                break; 
            case 30:
                break;
            case 31:
                break; 
            case 32:
                break; 
            case 33:
                break; 
            case 34:
                break; 
            case 35:
                break; 
            case 36:
                break; 
            case 37:
                break;
            case 38:
                break; 
            case 39:
                break; 
            case 40:
                break; 
            case 41:
                break; 
            case 42:
                break; 
            case 43:
                break; 
            case 44:
                break; 
            case 45:
                break;
            case 46:
                break; 
            case 47:
                break; 
            case 48:
                break; 
            case 49:
                break; 
            case 50:
                break; 
            case 51:
                break; 
            case 52:
                break;
            case 53: tipoActual = "int";
                break; 
            case 54: tipoActual = "float";
                break; 
            case 55: tipoActual = "boolean";
                break; 
            case 56: tipoActual = "string";
                break;
            default:
            error("Acción semántica no reconocida: " + accion);
            break;
        }
    }

    public class Simb_c {

        final String nombre;
        String tipo;
        int Despl;
        int TipoParamXX;
        int ModoParamXX;
        String TipoRetorno;
        String EtiqFuncion;
        boolean Param;

        public Simb_c(String nombre) {
            this.nombre = nombre;
        }

    }
}
