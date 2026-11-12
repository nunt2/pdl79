
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;

public class analizador_sintactico {

    public static ArrayList<String> terminales = new ArrayList<String>();
    public static ArrayList<String> no_terminales = new ArrayList<String>();

    public static Stack<String> pila = new Stack<>();
    public static LinkedList<String> fila = new LinkedList<String>();

    private final PrintWriter ficheroParse;

    String parse = "descendente ";

    public static final int S = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int R = 3;
    public static final int D = 4;
    public static final int E = 5;
    public static final int E1 = 6;
    public static final int G = 7;
    public static final int G1 = 8;
    public static final int H = 9;
    public static final int H1 = 10;
    public static final int J = 11;
    public static final int J1 = 12;
    public static final int A = 13;
    public static final int U = 14;
    public static final int L = 15;
    public static final int M = 16;
    public static final int N = 17;
    public static final int F = 18;
    public static final int O = 19;
    public static final int P = 20;
    public static final int Q = 21;
    public static final int T = 22;

    public static final int FUNCTION = 0;
    public static final int ID = 1;
    public static final int INT = 2;
    public static final int ENTERO = 3;
    public static final int FLOAT = 4;
    public static final int REAL = 5;
    public static final int BOOLEAN = 6;
    public static final int STRING = 7;
    public static final int CADENA = 8;
    public static final int VOID = 9;
    public static final int ECHO = 10;
    public static final int IF = 11;
    public static final int WHILE = 12;
    public static final int LET = 13;
    public static final int PROMPT = 14;
    public static final int RETURN = 15;
    public static final int PCOMA = 16;
    public static final int COMA = 17;
    public static final int PARA = 18;
    public static final int PARC = 19;
    public static final int LLAVEA = 20;
    public static final int LLAVEC = 21;
    public static final int ASIG = 22;
    public static final int ASIGM = 23;
    public static final int SUMA = 24;
    public static final int RESTA = 25;
    public static final int OR = 26;
    public static final int AND = 27;
    public static final int MENOR = 28;
    public static final int MAYOR = 29;
    public static final int TRUE = 30;
    public static final int FALSE = 31;
    public static final int DOLAR = 32;

    public static final String[][] tabla = new String[23][33];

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

        for (String[] fila : tabla) {
            Arrays.fill(fila, "error");
        }

        tabla[S][FUNCTION] = "2";
        tabla[S][ID] = "1";
        tabla[S][ECHO] = "1";
        tabla[S][IF] = "1";
        tabla[S][WHILE] = "1";
        tabla[S][LET] = "1";
        tabla[S][PROMPT] = "1";
        tabla[S][RETURN] = "1";
        tabla[S][DOLAR] = "3";

        tabla[B][ID] = "0";

    }

    public void genParse() {
        ficheroParse.println(parse);
    }

    public void analizar() {
        String X = pila.pop();
        String a = fila.remove();
        while (!"$".equals(X)) {
            if (terminales.contains(X)) {
                if (X.equals(a)) {
                    X = pila.pop();
                    a = fila.remove();
                } else {
                    //error
                }
            } else {
                string regla = tabla[X][a];
                if (!regla.equals("error")) {

                } else {
                    //error
                }
            }
        }
    }

}
