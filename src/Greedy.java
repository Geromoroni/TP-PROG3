import java.util.ArrayList;
import java.util.List;

public class Greedy {

    private List<Camion> camionesBase;
    private List<Paquete> todosLosPaquetes;

    public Greedy(List<Camion> camiones, List<Paquete> paquetes) {
        this.camionesBase = camiones;
        this.todosLosPaquetes = paquetes;
    }

    /*
     * Estrategia de resolución Greedy:
     * Heurística elegida: Asignar primero los paquetes más pesados.
     * Justificación: Para minimizar el peso total de los paquetes sin asignar,
     * conviene asegurar primero la ubicación de los mas grandes. Los paquetes
     * más livianos son más flexibles para ser ubicados en los espacios restantes
     * (huecos) de los camiones al final del proceso.
     * En cada paso, se toma el paquete más pesado y se lo asigna al primer camión
     * disponible que cumpla con las restricciones de capacidad y refrigeración.
     */
    public Solucion ejecutar() {
        List<Camion> camionesGreedy = new ArrayList<>();
        for (Camion c : this.camionesBase) {
            camionesGreedy.add(new Camion(c.getIdCamion(), c.getPatente(), c.isEstaRefrigerado(), c.getCapacidadKg()));
        }

        //Copiamos y ordenamos los candidatos (paquetes) de MAYOR a MENOR peso
        List<Paquete> candidatos = new ArrayList<>(this.todosLosPaquetes);
        candidatos.sort((p1, p2) -> Integer.compare(p2.getPesoKg(), p1.getPesoKg()));

        int pesoNoAsignado = 0;
        int candidatosConsiderados = 0; // Métrica de costo solicitada

        //Iteramos sobre los paquetes ordenados (Selección Voraz)
        for (Paquete p : candidatos) {
            candidatosConsiderados++;
            boolean fueAsignado = false;

            // Buscamos el primer camión que lo acepte
            for (Camion c : camionesGreedy) {
                if (c.puedeLlevar(p)) {
                    c.agregarPaquete(p);
                    fueAsignado = true;
                    break; // Decisión tomada, no revisamos más camiones para este paquete
                }
            }

            //Si ningún camión tuvo capacidad/refrigeración para este paquete
            if (!fueAsignado) {
                pesoNoAsignado += p.getPesoKg();
            }
        }

        // Retornamos la solución empaquetada
        return new Solucion(camionesGreedy, pesoNoAsignado, candidatosConsiderados);
    }
}