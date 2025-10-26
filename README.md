# Unidad 5: Manejo de Archivos en Java

## 1. Tipos de archivos en Java

- **Archivos de texto**: `.txt`, `.csv`, `.xml`, `.json`
- **Archivos binarios**: Datos en formato binario
- **Archivos de propiedades**: `.properties`
- **Archivos de objetos serializados**: `.ser`, `.dat`

---

## 2. Archivos de configuración en Java (`.properties`)

```java
// Ejemplo de uso de Properties
Properties prop = new Properties();
prop.load(new FileInputStream("config.properties"));
String valor = prop.getProperty("clave");
```

**Formato de archivo `.properties`:**
```
database.url=jdbc:mysql://localhost:3306/mydb
database.user=admin
database.password=secret
max.connections=10
```

---

## 3. Archivos para entrada y salida de datos (paquete `java.io`)

**Clases principales:**
- `InputStream` / `OutputStream`: Para datos binarios  
- `Reader` / `Writer`: Para datos de texto  
- `File`: Representación de archivos y directorios  
- `BufferedReader` / `BufferedWriter`: Lectura/escritura eficiente  

**Ejemplo de lectura de archivo de texto:**
```java
try (BufferedReader br = new BufferedReader(new FileReader("archivo.txt"))) {
    String linea;
    while ((linea = br.readLine()) != null) {
        System.out.println(linea);
    }
}
```

**Ejemplo de escritura de archivo de texto:**
```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("salida.txt"))) {
    bw.write("Texto a guardar");
}
```

[Documentación oficial de java.io](https://java.io/)

---

## 4. Serialización de objetos en Java

**Concepto:**
- Convertir objetos Java en secuencias de bytes  
- Permite guardar el estado de objetos en archivos  
- Recuperar objetos desde archivos  

**Implementación:**

```java
// Clase serializable
public class Persona implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int edad;

    // Constructores, getters y setters
}
```

**Serializar objeto:**
```java
try (ObjectOutputStream oos = new ObjectOutputStream(
        new FileOutputStream("persona.ser"))) {
    oos.writeObject(persona);
}
```

**Deserializar objeto:**
```java
try (ObjectInputStream ois = new ObjectInputStream(
        new FileInputStream("persona.ser"))) {
    Persona persona = (Persona) ois.readObject();
}
```

---

## 5. Implementación de la capa de persistencia en Java

**Objetivos:**
- Separar la lógica de negocio del almacenamiento  
- Abstraer el mecanismo de persistencia  
- Facilitar el cambio de tecnología de almacenamiento  

**Componentes típicos:**

```java
public interface Repositorio<T> {
    void guardar(T objeto);
    T buscarPorId(String id);
    List<T> listarTodos();
    void eliminar(String id);
}

public class RepositorioArchivo<T> implements Repositorio<T> {
    // Implementación usando archivos
}
```

---

## 6. Serialización como primera forma de implementar la capa de persistencia

**Ventajas:**
- Sencilla de implementar  
- No requiere configuración adicional  
- Adecuada para prototipos y datos pequeños  

**Desventajas:**
- No escalable para grandes volúmenes  
- Problemas con versionado de clases  
- No permite consultas complejas  

**Ejemplo práctico:**

```java
public class PersistenciaSerializada<T> {
    private String archivo;

    public void guardarLista(List<T> objetos) {
        // Serializar lista completa
    }

    public List<T> cargarLista() {
        // Deserializar lista completa
    }
}
```

---

## 7. Interacción entre la capa lógica y la capa de persistencia

**Arquitectura típica:**
```
Capa de Presentación → Capa Lógica → Capa de Persistencia → Almacenamiento
```

**Flujo de datos:**
```java
// En la capa lógica
public class ServicioPersona {
    private Repositorio<Persona> repositorio;

    public void registrarPersona(Persona persona) {
        // Validaciones de negocio
        validarPersona(persona);

        // Delegar persistencia
        repositorio.guardar(persona);
    }

    public Persona obtenerPersona(String id) {
        return repositorio.buscarPorId(id);
    }
}
```

**Principios de diseño:**
- Bajo acoplamiento entre capas  
- Alta cohesión dentro de cada capa  
- Inversión de dependencias  
- Separación de responsabilidades  

**Consideraciones importantes:**
- Manejo de excepciones en operaciones de archivo  
- Cierre adecuado de recursos (`try-with-resources`)  
- Persistencia de relaciones entre objetos  
- Estrategias de backup y recuperación  
- Consideraciones de rendimiento con grandes volúmenes
