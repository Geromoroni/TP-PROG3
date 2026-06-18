import java.util.List;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos los servicios (leemos los archivos y armamos las estructuras de datos)
        Servicios servicios = new Servicios("dataset/Camiones.csv", "dataset/Paquetes.CSV");

        // --- pruebas de la primera etapa de servicios ---
        System.out.println("--- PROBANDO SERVICIO 1 ---");
        Paquete p1 = servicios.servicio1("P001");
        System.out.println("Buscando P001: " + p1);

        System.out.println("\n--- PROBANDO SERVICIO 2 ---");
        List<Paquete> conAlimentos = servicios.servicio2(true);
        System.out.println("Paquetes CON alimentos: " + conAlimentos.size() + " encontrados.");

        System.out.println("\n--- PROBANDO SERVICIO 3 ---");
        List<Paquete> rangoUrgencia = servicios.servicio3(50, 100);
        System.out.println("Paquetes con urgencia entre 50 y 100: " + rangoUrgencia.size() + " encontrados.");


        // --- pruebas de la segunda etapa de algoritmos de asignacion ---

        System.out.println("\n=======================================");
        System.out.println("--- PROBANDO BACKTRACKING ---");
        // instanciamos la clase pasándole los datos limpios desde Servicios
        Backtracking back = new Backtracking(servicios.getCamiones(), servicios.getTodosLosPaquetes());

        Solucion solucionBack = back.ejecutar();

        if (solucionBack != null) {
            solucionBack.imprimirResultado("Backtracking");
        } else {
            System.out.println("No se encontró ninguna solución válida con Backtracking.");
        }

        System.out.println("\n=======================================");
        System.out.println("--- PROBANDO GREEDY ---");
        // instanciamos la clase pasándole los datos limpios desde Servicios
        Greedy greedy = new Greedy(servicios.getCamiones(), servicios.getTodosLosPaquetes());

        Solucion solucionGreedy = greedy.ejecutar();
        solucionGreedy.imprimirResultado("Greedy");
    }
}