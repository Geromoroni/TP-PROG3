public class Paquete {
    private int idPaquete;
    private String codigoPaquete;
    private int pesoKg;
    private boolean contieneAlimentos;
    private int nivelUrgencia;

    public Paquete(int idPaquete, String codigoPaquete, int pesoKg, boolean contieneAlimentos, int nivelUrgencia) {
        this.idPaquete = idPaquete;
        this.codigoPaquete = codigoPaquete;
        this.pesoKg = pesoKg;
        this.contieneAlimentos = contieneAlimentos;
        this.nivelUrgencia = nivelUrgencia;
    }

    // Getters y Setters
    public int getIdPaquete() {
        return idPaquete;
    }

    public void setIdPaquete(int idPaquete) {
        this.idPaquete = idPaquete;
    }

    public String getCodigoPaquete() {
        return codigoPaquete;
    }

    public void setCodigoPaquete(String codigoPaquete) {
        this.codigoPaquete = codigoPaquete;
    }

    public int getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(int pesoKg) {
        this.pesoKg = pesoKg;
    }

    public boolean isContieneAlimentos() {
        return contieneAlimentos;
    }

    public void setContieneAlimentos(boolean contieneAlimentos) {
        this.contieneAlimentos = contieneAlimentos;
    }

    public int getNivelUrgencia() {
        return nivelUrgencia;
    }

    public void setNivelUrgencia(int nivelUrgencia) {
        this.nivelUrgencia = nivelUrgencia;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "idPaquete=" + idPaquete +
                ", codigoPaquete='" + codigoPaquete + '\'' +
                ", pesoKg=" + pesoKg +
                ", contieneAlimentos=" + contieneAlimentos +
                ", nivelUrgencia=" + nivelUrgencia +
                '}';
    }
}