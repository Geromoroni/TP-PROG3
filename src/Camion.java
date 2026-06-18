import java.util.ArrayList;
import java.util.List;

public class Camion {
    private int idCamion;
    private String patente;
    private boolean estaRefrigerado;
    private int capacidadKg;
    private List<Paquete> paquetesAsignados = new ArrayList<>();
    private int cargaActual = 0;

    public Camion(int idCamion, String patente, boolean estaRefrigerado, int capacidadKg) {
        this.idCamion = idCamion;
        this.patente = patente;
        this.estaRefrigerado = estaRefrigerado;
        this.capacidadKg = capacidadKg;
    }

    // Getters y Setters
    public int getIdCamion() {
        return idCamion;
    }

    public void setIdCamion(int idCamion) {
        this.idCamion = idCamion;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public boolean isEstaRefrigerado() {
        return estaRefrigerado;
    }

    public void setEstaRefrigerado(boolean estaRefrigerado) {
        this.estaRefrigerado = estaRefrigerado;
    }

    public int getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(int capacidadKg) {
        this.capacidadKg = capacidadKg;
    }
    public boolean puedeLlevar(Paquete p) {
        // Restricción 1: Ningún camión podrá superar su capacidad máxima
        if (this.cargaActual + p.getPesoKg() > this.capacidadKg) {
            return false;
        }
        // Restricción 2: Paquetes con alimentos sólo a camiones refrigerados
        if (p.isContieneAlimentos() && !this.estaRefrigerado) {
            return false;
        }
        return true;
    }

    public void agregarPaquete(Paquete p) {
        this.paquetesAsignados.add(p);
        this.cargaActual += p.getPesoKg();
    }

    public void quitarPaquete(Paquete p) {
        this.paquetesAsignados.remove(p);
        this.cargaActual -= p.getPesoKg();
    }

    public List<Paquete> getPaquetesAsignados() {
        return paquetesAsignados;
    }
    //metodo para guardar una copia del mejor estado encontrado
    public Camion clonarEstado() {
        Camion copia = new Camion(this.idCamion, this.patente, this.estaRefrigerado, this.capacidadKg);
        copia.paquetesAsignados.addAll(this.paquetesAsignados);
        copia.cargaActual = this.cargaActual;
        return copia;
    }

    @Override
    public String toString() {
        return "Camion{" +
                "idCamion=" + idCamion +
                ", patente='" + patente + '\'' +
                ", estaRefrigerado=" + estaRefrigerado +
                ", capacidadKg=" + capacidadKg +
                '}';
    }
}