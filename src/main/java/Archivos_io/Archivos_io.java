
package Archivos_io;
import java.io.*;

/**
 * Archivos de entrada y salida en Java (paquete java.io)
 * Este programa copia el contenido de un archivo de texto llamado "origen.txt"
 * a otro archivo llamado "copia.txt". Si el archivo origen no existe, lo crea automáticamente.
 */

public class Archivos_io {

    public static void main(String[] args) {
        try {
            // 1️⃣ Verificar si el archivo origen existe
            File archivo = new File("origen.txt");
            if (!archivo.exists()) {
                // Si no existe, se crea con contenido inicial
                FileWriter fw = new FileWriter(archivo);
                fw.write("Este es un archivo creado automáticamente.\n");
                fw.write("Contiene texto de ejemplo para la copia.\n");
                fw.close();
                System.out.println("El archivo 'origen.txt' no existía y fue creado automáticamente.\n");
            }

            // 2️⃣ Leer desde el archivo origen y escribir en una copia
            FileReader origen = new FileReader(archivo);
            FileWriter copia = new FileWriter("copia.txt");

            int c;
            while ((c = origen.read()) != -1) {
                copia.write(c);
            }

            origen.close();
            copia.close();
            System.out.println("Archivo copiado exitosamente.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
