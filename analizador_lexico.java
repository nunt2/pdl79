import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class analizador_lexico{
  static final int    MAX_ENTERO = 32767;
  static final int    MAX_CADENA = 64;
  //archivo tiene que ser o la ruta del archivo a leer o el nombre
  File archivo = new File("fuente.txt");
  try{
    FileReader fuente = new FileReader(archivo);
  BufferedReader buffer = new BufferedReader(fuente);
  //Lee un caracter como un int, -1 si es error
  int lectura = buffer.read();
  char caracter; 
  if (lectura >= 0)
    caracter = (char) lectura;
  }
  catch (Exception e){
    System.out.println("Error al abrir el archivo");
  }
}
