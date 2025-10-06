package ar.edu.ppai.cu37.domain;

public class Rol {
    private String nombreRol;
    private String descripcionRol;

    public String getNombreRol() { return nombreRol; }
    public void setNombreRol(String nombreRol) { this.nombreRol = nombreRol; }

    public String getDescripcionRol() { return descripcionRol; }
    public void setDescripcionRol(String descripcionRol) { this.descripcionRol = descripcionRol; }

    public boolean esResponsableDeReparacion() {
        return "Responsable de Reparaciones".equals(nombreRol);
    }
}


