package ar.edu.ppai.cu37.domain;

import java.time.LocalDateTime;
import java.util.List;

public class EstacionSismologica {
    private String codigoEstacion;
    private String nombreEstacion;
    private double latitud;
    private double longitud;

    public String ponerSismografoFueraDeServicio(LocalDateTime fechaHora,
                                                 List<java.util.AbstractMap.SimpleEntry<String, MotivoTipo>> listaMotivosTipoComentario,
                                                 Estado estadoFueraServicio,
                                                 List<Sismografo> sismografos) {
        Sismografo asociado = buscarSismografo(sismografos);
        return asociado.ponerSismografoFueraDeServicio(fechaHora, listaMotivosTipoComentario, estadoFueraServicio);
    }

    public EstacionSismologica(){}

    public String getNombre() { return nombreEstacion; }

    public String buscarIdSismografo(List<Sismografo> sismografos) {
        Sismografo s = buscarSismografo(sismografos);
        return s != null ? s.getIdSismografo() : null;
    }

    public Sismografo buscarSismografo(List<Sismografo> sismografos) {
        for (Sismografo s : sismografos) {
            if (this.equals(s.getEstacionSismologica())) return s;
        }
        return null;
    }

    public String getCodigoEstacion() { return codigoEstacion; }
    public void setCodigoEstacion(String codigoEstacion) { this.codigoEstacion = codigoEstacion; }
    public String getNombreEstacion() { return nombreEstacion; }
    public void setNombreEstacion(String nombreEstacion) { this.nombreEstacion = nombreEstacion; }
    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }
    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }
}


