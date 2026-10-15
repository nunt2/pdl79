
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class analizador_lexico {

    static final int MAX_ENTERO = 32767;
    static final int MAX_CADENA = 64;
    private final PrintWriter ficheroTokens;
    ArrayList<String> palabras_reservadas = new ArrayList<String>();

    public analizador_lexico(PrintWriter ficheroTokens) {
        this.ficheroTokens = ficheroTokens;
    }

    private Token genToken(String codigo, String atributo) {
        ficheroTokens.println("<" + codigo + ", " + (atributo == null ? "" : atributo) + ">");
        return new Token(codigo, atributo);
    }

    public static void crear_token(BufferedReader buffer) {
        //Lee un caracter como un int, -1 si es error
        try {
            int lectura = buffer.read();
            char caracter;
            if (lectura >= 0) {
                caracter = (char) lectura;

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
