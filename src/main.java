
      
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
            PrintWriter fichero_tokens = new PrintWriter(nombre + "_tokens.txt");
            PrintWriter fichero_ts = new PrintWriter(nombre + "_ts.txt");
            analizador_lexico PDL = new analizador_lexico(fichero_tokens, fichero_ts);
            PDL.analizar(buffer);
            PDL.genToken();
            PDL.genTS();
            fichero_ts.close();
            fichero_tokens.close();
            buffer.close();
            for (String e : PDL.errores) {
                System.out.println(e);
            }

        } catch (Exception e) {
            System.err.println("Error al abrir el archivo");
        }
    }
