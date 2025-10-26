
package Properties;
import java.io.*;
import java.util.Properties;

/**
 *
 * @author Malena
 */
public class Properties_ej{
public static void main(String[] args) {
        Properties config = new Properties();
        try {
            // Crear archivo de configuración
            config.setProperty("usuario", "admin");
            config.setProperty("idioma", "es");
            config.setProperty("tema", "oscuro");
            config.store(new FileOutputStream("config.properties"), "Configuración inicial");

            // Leer el archivo
            config.load(new FileInputStream("config.properties"));
            System.out.println("Idioma actual: " + config.getProperty("idioma"));

            // Modificar el idioma y guardar
            config.setProperty("idioma", "en");
            config.store(new FileOutputStream("config.properties"), "Idioma modificado");
            System.out.println("Idioma actualizado a: " + config.getProperty("idioma"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

