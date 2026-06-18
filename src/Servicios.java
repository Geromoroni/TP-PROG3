import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Servicios {

    // Estructuras para los servicios
    private List<Camion> camiones;
    private HashMap<String, Paquete> mapaPaquetes;
    private List<Paquete> paquetesConAlimentos;
    private List<Paquete> paquetesSinAlimentos;
    private List<Paquete>[] urgencias;
    private List<Paquete> todosLosPaquetes;

    /*
     * Complejidad temporal del constructor: O(C + P)
     * Donde C es la cantidad de camiones y P es la cantidad de paquetes.
     * Se recorre cada archivo una sola vez leyendo línea por línea (O(1) por línea)
     * y las inserciones en el ArrayList y HashMap toman tiempo constante O(1).
     */
    public Servicios(String pathCamiones, String pathPaquetes) {
        this.camiones = new ArrayList<>();
        this.mapaPaquetes = new HashMap<>();
        this.paquetesConAlimentos = new ArrayList<>();
        this.paquetesSinAlimentos = new ArrayList<>();
        this.urgencias = new ArrayList[101];
        for (int i = 0; i < 101; i++) {
            this.urgencias[i] = new ArrayList<>();
        }
        this.todosLosPaquetes = new ArrayList<>();
        cargarCamiones(pathCamiones);
        cargarPaquetes(pathPaquetes);
    }

    private void cargarCamiones(String path) {
        // Usamos try-with-resources para asegurar que el archivo se cierre automáticamente
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            // Leemos y descartamos la primera línea (el total de camiones)
            String linea = br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                // Verificamos que la línea tenga los 4 datos esperados
                if (datos.length == 4) {
                    int id = Integer.parseInt(datos[0].trim());
                    String patente = datos[1].trim();
                    boolean refrigerado = datos[2].trim().equals("1");
                    int capacidad = Integer.parseInt(datos[3].trim());

                    this.camiones.add(new Camion(id, patente, refrigerado, capacidad));
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo el archivo de Camiones: " + e.getMessage());
        }
    }

    private void cargarPaquetes(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            // Leemos y descartamos la primera línea (el total de paquetes)
            String linea = br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                // Verificamos que la línea tenga los 5 datos esperados
                if (datos.length == 5) {
                    int id = Integer.parseInt(datos[0].trim());
                    String codigo = datos[1].trim();
                    int peso = Integer.parseInt(datos[2].trim());
                    boolean alimentos = datos[3].trim().equals("1");
                    int urgencia = Integer.parseInt(datos[4].trim());

                    Paquete nuevoPaquete = new Paquete(id, codigo, peso, alimentos, urgencia);

                    // Guardamos en el HashMap usando el codigo como clave para el Servicio 1
                    this.mapaPaquetes.put(codigo, nuevoPaquete);
                    // listas precalculadas para el Servicio 2
                    if (alimentos) {
                        this.paquetesConAlimentos.add(nuevoPaquete);
                    } else {
                        this.paquetesSinAlimentos.add(nuevoPaquete);
                    }
                    //agrupamos por urgencia para el Servicio 3
                    this.urgencias[urgencia].add(nuevoPaquete);
                    this.todosLosPaquetes.add(nuevoPaquete);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo el archivo de Paquetes: " + e.getMessage());
        }
    }

    /*
     * Complejidad temporal del servicio 1: O(1)
     * Justificación: Utilizar un HashMap permite acceder directamente al objeto Paquete
     * calculando el hash de su código, sin necesidad de iterar sobre los elementos.
     * El caso promedio de acceso en un HashMap es constante.
     */
    public Paquete servicio1(String codigoPaquete) {
        return this.mapaPaquetes.get(codigoPaquete);
    }

    /*
     * Complejidad temporal del servicio 2: O(1)
     * Justificación: Al precalcular y separar los paquetes en dos listas distintas
     * durante la lectura del archivo en el constructor, el servicio
     * se reduce a retornar la referencia en memoria de la lista correspondiente,
     * sin necesidad de iterar ni filtrar datos.
     */
    public List<Paquete> servicio2(boolean contieneAlimentos) {
        if (contieneAlimentos) {
            return this.paquetesConAlimentos;
        } else {
            return this.paquetesSinAlimentos;
        }
    }

    /*
     * Complejidad temporal del servicio 3: O(K)
     * Donde K es la cantidad total de paquetes que caen dentro del rango solicitado.
     * Justificación: Como la urgencia está acotada entre 1 y 100, iterar el rango de índices
     * toma un máximo de 100 operaciones (O(1)). El tiempo lo determina únicamente la acción
     * de agregar los elementos encontrados a la lista de resultado (O(K)).
     */
    public List<Paquete> servicio3(int urgenciaMinima, int urgenciaMaxima) {
        List<Paquete> resultado = new ArrayList<>();

        // para no pasarnos del limite del arreglo
        int min = Math.max(1, urgenciaMinima);
        int max = Math.min(100, urgenciaMaxima);

        for (int i = min; i <= max; i++) {
            resultado.addAll(this.urgencias[i]);
        }

        return resultado;
    }

    public List<Camion> getCamiones() {
        return this.camiones;
    }

    public List<Paquete> getTodosLosPaquetes() {
        return this.todosLosPaquetes;
    }
}