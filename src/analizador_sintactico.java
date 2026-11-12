
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Map;
import java.util.HashMap;

public class analizador_sintactico {

    public static ArrayList<String> terminales = new ArrayList<String>();
    public static ArrayList<String> no_terminales = new ArrayList<String>();

    public static Stack<String> pila = new Stack<>();
    public static LinkedList<String> fila = new LinkedList<String>();

    public static HashMap<String, Integer> mapa = new HashMap<>();

    private final PrintWriter ficheroParse;

    String parse = "descendente ";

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
        no_terminales.add(
                "C");
        no_terminales.add(
                "R");
        no_terminales.add(
                "D");
        no_terminales.add(
                "E");
        no_terminales.add(
                "E1");
        no_terminales.add(
                "G");
        no_terminales.add(
                "G1");
        no_terminales.add(
                "H");
        no_terminales.add(
                "H1");
        no_terminales.add(
                "J");
        no_terminales.add(
                "J1");
        no_terminales.add(
                "A");
        no_terminales.add(
                "U");
        no_terminales.add(
                "L");
        no_terminales.add(
                "M");
        no_terminales.add(
                "N");
        no_terminales.add(
                "F");
        no_terminales.add(
                "O");
        no_terminales.add(
                "P");
        no_terminales.add(
                "Q");
        no_terminales.add(
                "T");

        terminales.add(
                "FUNCTION");
        terminales.add(
                "ID");
        terminales.add(
                "INT");
        terminales.add(
                "ENTERO");
        terminales.add(
                "FLOAT");
        terminales.add(
                "REAL");
        terminales.add(
                "BOOLEAN");
        terminales.add(
                "STRING");
        terminales.add(
                "CADENA");
        terminales.add(
                "VOID");
        terminales.add(
                "ECHO");
        terminales.add(
                "IF");
        terminales.add(
                "WHILE");
        terminales.add(
                "LET");
        terminales.add(
                "PROMPT");
        terminales.add(
                "RETURN");
        terminales.add(
                ";");
        terminales.add(
                ",");
        terminales.add(
                "(");
        terminales.add(
                ")");
        terminales.add(
                "{");
        terminales.add(
                "}");
        terminales.add(
                "=");
        terminales.add(
                "*=");
        terminales.add(
                "+");
        terminales.add(
                "-");
        terminales.add(
                "||");
        terminales.add(
                "&&");
        terminales.add(
                "<");
        terminales.add(
                ">");
        terminales.add(
                "TRUE");
        terminales.add(
                "FALSE");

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
