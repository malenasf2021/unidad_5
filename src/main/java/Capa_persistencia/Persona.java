package Capa_persistencia;
import java.io.*;
import java.util.*;

/**
 *
 * @author Malena
 */
class Persona implements Serializable {
    private String nombre;
    private int edad;

    public Persona(String n, int e) {
        this.nombre = n;
        this.edad = e;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}
