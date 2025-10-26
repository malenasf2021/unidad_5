
package Serialización;
import java.io.*;
import java.util.*;

/**
 *
 * @author Malena
 */
public class SerializacionSimple {
    public static void main(String[] args) {
        List<Serialización> personas = new ArrayList<>();
        personas.add(new Serialización("Ana", 25));
        personas.add(new Serialización("Luis", 30));
        personas.add(new Serialización("Sofía", 28));

        try {
            // Serializar
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("personas.ser"));
            oos.writeObject(personas);
            oos.close();

            // Deserializar
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("personas.ser"));
            List<Serialización> leidas = (List<Serialización>) ois.readObject();
            ois.close();

            System.out.println("Personas leídas del archivo:");
            for (Serialización p : leidas) {
                System.out.println(p);
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
