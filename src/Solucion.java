import java.util.List;

public class Solucion {
    private List<Camion> camiones;
    private int pesoNoAsignado;
    private int metricaCosto; // Estados generados para Backtracking o Candidatos para Greedy

    public Solucion(List<Camion> camiones, int pesoNoAsignado, int metricaCosto) {
        this.camiones = camiones;
        this.pesoNoAsignado = pesoNoAsignado;
        this.metricaCosto = metricaCosto;
    }

    public void imprimirResultado(String algoritmo) {
        System.out.println("--- RESULTADOS " + algoritmo.toUpperCase() + " ---");
        for (Camion c : camiones) {
            System.out.println("Camión " + c.getIdCamion() + " (Patente: " + c.getPatente() + "): ");
            for (Paquete p : c.getPaquetesAsignados()) {
                System.out.println("   -> " + p.getCodigoPaquete() + " (" + p.getPesoKg() + "kg)");
            }
        }
        System.out.println("Peso no asignado: " + pesoNoAsignado + " kg.");
        System.out.println("Métrica para analizar el costo de la solución: " + metricaCosto);
    }
}