import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class analizador_lexico{
  static final int    MAX_ENTERO = 32767;
  static final int    MAX_CADENA = 64;
  //archivo tiene que ser o la ruta del archivo a leer o el nombre
  String ruta_archivo;
  File fuente = new File(ruta_archivo);
  BufferedReader buffer = new BufferedReader(new FileReader(fuente));
  //Lee un caracter como un int, -1 si es error
  int lectura = buffer.read();
  char caracter;
  if(lectura >= 0)
    caracter = char() lectura;
}
