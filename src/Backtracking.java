import java.util.ArrayList;
import java.util.List;

public class Backtracking {

    private List<Camion> camionesBase;
    private List<Paquete> todosLosPaquetes;

    // Variables globales para trackear el estado durante la recursión
    private List<Camion> camionesActuales;
    private int mejorPesoSinAsignar;
    private Solucion mejorSolucion;
    private int estadosGenerados;

    public Backtracking(List<Camion> camiones, List<Paquete> paquetes) {
        this.camionesBase = camiones;
        this.todosLosPaquetes = paquetes;
    }

    /*
     * Estrategia Backtracking: En cada paso se evalúa un paquete y se generan
     * ramas para intentar asignarlo a cada camión disponible (verificando antes
     * las restricciones de capacidad y refrigeración). También se explora una rama
     * donde el paquete queda "sin asignar". Se utiliza una poda por optimalidad:
     * si el peso sin asignar de la rama actual supera o iguala al de la mejor
     * solución encontrada hasta el momento, se corta la exploración de esa rama
     */
    public Solucion ejecutar() {
        this.mejorPesoSinAsignar = Integer.MAX_VALUE;
        this.mejorSolucion = null;
        this.estadosGenerados = 0;

        // Preparamos los camiones limpios para arrancar la exploración
        this.camionesActuales = new ArrayList<>();
        for (Camion c : this.camionesBase) {
            this.camionesActuales.add(new Camion(c.getIdCamion(), c.getPatente(), c.isEstaRefrigerado(), c.getCapacidadKg()));
        }

        // Arrancamos la recursión desde el paquete 0 y con 0 kg sin asignar
        backtrack(0, 0);

        return this.mejorSolucion;
    }

    private void backtrack(int indicePaquete, int pesoSinAsignarActual) {
        this.estadosGenerados++; // Métrica: cada llamada es un nuevo estado generado

        // PODA: Si el peso sin asignar ya es peor que nuestra mejor marca, abandonamos esta rama
        if (pesoSinAsignarActual >= this.mejorPesoSinAsignar) {
            return;
        }

        // CASO BASE: Llegamos al final (procesamos todos los paquetes)
        if (indicePaquete == this.todosLosPaquetes.size()) {
            if (pesoSinAsignarActual < this.mejorPesoSinAsignar) {
                this.mejorPesoSinAsignar = pesoSinAsignarActual;
                guardarMejorSolucion();
            }
            return;
        }

        // Tomamos el paquete actual
        Paquete p = this.todosLosPaquetes.get(indicePaquete);

        // OPCIONES 1 a N: Intentar meter el paquete en cada camión
        for (Camion c : this.camionesActuales) {
            if (c.puedeLlevar(p)) {
                // AVANZAR (Modificamos el estado)
                c.agregarPaquete(p);
                // LLAMADA RECURSIVA (Pasamos al siguiente paquete)
                backtrack(indicePaquete + 1, pesoSinAsignarActual);
                // RETROCEDER (Deshacemos el estado para explorar la siguiente rama)
                c.quitarPaquete(p);
            }
        }

        // OPCIÓN N+1: La rama donde decidimos dejar el paquete SIN ASIGNAR
        backtrack(indicePaquete + 1, pesoSinAsignarActual + p.getPesoKg());
    }

    private void guardarMejorSolucion() {
        List<Camion> camionesClonados = new ArrayList<>();
        for (Camion c : this.camionesActuales) {
            camionesClonados.add(c.clonarEstado()); // Guardamos la foto exacta de este momento
        }
        this.mejorSolucion = new Solucion(camionesClonados, this.mejorPesoSinAsignar, this.estadosGenerados);
    }
}