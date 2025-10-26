
package Tipos_archivos;
import java.io.*;

public class Tipos_archivos {
    public static void main(String[] args) {
        try {
            // Escribir en archivo de texto
            FileWriter fw = new FileWriter("datos.txt");
            fw.write("Ana, 25\n");
            fw.write("Luis, 30\n");
            fw.write("Sofía, 28\n");
            fw.close();

            // Leer archivo de texto
            BufferedReader br = new BufferedReader(new FileReader("datos.txt"));
            System.out.println("Contenido del archivo de texto:");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            br.close();

            // Guardar en archivo binario
            DataOutputStream dos = new DataOutputStream(new FileOutputStream("datos.dat"));
            dos.writeUTF("Ana");
            dos.writeInt(25);
            dos.writeUTF("Luis");
            dos.writeInt(30);
            dos.close();

            // Leer archivo binario
            DataInputStream dis = new DataInputStream(new FileInputStream("datos.dat"));
            System.out.println("\nContenido del archivo binario:");
            System.out.println(dis.readUTF() + ", " + dis.readInt());
            System.out.println(dis.readUTF() + ", " + dis.readInt());
            dis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

