package ar.edu.ppai.cu37.domain;

public class Estado {
    private String nombreEstado;
    private String ambito;

    public String getNombreEstado() { return nombreEstado; }
    public void setNombreEstado(String nombreEstado) { this.nombreEstado = nombreEstado; }

    public String getAmbito() { return ambito; }
    public void setAmbito(String ambito) { this.ambito = ambito; }

    public boolean esCompletamenteRealizada() {
        return "Completamente Realizada".equals(nombreEstado);
    }

    public boolean esCerrado() { return "Cerrada".equals(nombreEstado); }

    public boolean esFueraDeServicio() { return "Fuera de Servicio".equals(nombreEstado); }

    public boolean esAmbitoOrden() { return "OrdenInspeccion".equals(ambito); }

    public boolean esAmbitoSismografo() { return "Sismografo".equals(ambito); }

    @Override
    public String toString() { return nombreEstado; }
}


