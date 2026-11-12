
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;



      public static void main(String[] args) {
        //archivo tiene que ser o la ruta del archivo a leer o el nombre
        System.out.println("Escriba el nombre del archivo a compilar");
        Scanner escan = new Scanner(System.in);
        String nombre = escan.nextLine();
        File archivo = new File(nombre);
        escan.close();
        try {
            //Parte analizador léxico
            FileReader fuente = new FileReader(archivo);
            BufferedReader buffer = new BufferedReader(fuente);
            PrintWriter fichero_tokens = new PrintWriter(nombre + "_tokens.txt");
            PrintWriter fichero_ts = new PrintWriter(nombre + "_ts.txt");
            analizador_lexico AL = new analizador_lexico(fichero_tokens, fichero_ts);
            AL.analizar(buffer);
            AL.genToken();
            AL.genTS();
            fichero_ts.close();
            fichero_tokens.close();
            buffer.close();
            for (String e : AL.errores) {
                System.out.println(e);
            }

            //Parte analizador sintáctico
            FileReader token = new FileReader(nombre + "_tokens.txt");
            BufferedReader lect_tok = new BufferedReader(token);
            PrintWriter fichero_parse = new PrintWriter(nombre + "_parse.txt");
            analizador_sintactico AS = new analizador_sintactico(fichero_parse, lect_tok);
            AS.analizar();
            AS.genParse();
            fichero_parse.close();
            lect_tok.close();

        } catch (Exception e) {
            System.err.println("Error al abrir el archivo" + e.getMessage());
            e.getStackTrace();
        }
    }
