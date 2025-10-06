package ar.edu.ppai.cu37.domain;

public class MotivoTipo {
    private int idTipo;
    private String descripcion;

    public MotivoTipo() {}
    public MotivoTipo(int idTipo, String descripcion) {
        this.idTipo = idTipo;
        this.descripcion = descripcion;
    }

    public int getIdTipo() { return idTipo; }
    public void setIdTipo(int idTipo) { this.idTipo = idTipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() { return descripcion; }

    public MotivoTipo buscarMotivoTipo() { return this; }
}


