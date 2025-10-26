
package Serialización;
import java.io.*;


/**
 *
 * @author Malena
 */
public class Serialización implements Serializable {

    private String nombre;
    private int edad;

    public Serialización(String n, int e) {
        this.nombre = n;
        this.edad = e;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}

