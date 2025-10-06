package ar.edu.ppai.cu37.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Sismografo {
    private String identificadorSismografo;
    private String nroSerie;
    private LocalDateTime fechaAdquisicion;
    private EstacionSismologica estacionSismologica;
    private List<CambioEstado> cambioEstado = new ArrayList<>();

    public String getIdSismografo() { return identificadorSismografo; }

    public String ponerSismografoFueraDeServicio(LocalDateTime fechaHora,
                                                 List<java.util.AbstractMap.SimpleEntry<String, MotivoTipo>> listaMotivosTipoComentario,
                                                 Estado estadoFueraServicio) {
        CambioEstado actual = cambioEstado.stream().filter(CambioEstado::esActual).findFirst().orElse(null);
        if (actual != null) {
            actual.finalizar(fechaHora);
        }
        CambioEstado nuevo = CambioEstado.crear(fechaHora, listaMotivosTipoComentario, estadoFueraServicio);
        cambioEstado.add(nuevo);
        return estadoFueraServicio.getNombreEstado();
    }

    public EstacionSismologica getEstacionSismologica() { return estacionSismologica; }

    public void setEstacionSismologica(EstacionSismologica estacionSismologica) { this.estacionSismologica = estacionSismologica; }

    public void setIdentificadorSismografo(String identificadorSismografo) { this.identificadorSismografo = identificadorSismografo; }

    public void setNroSerie(String nroSerie) { this.nroSerie = nroSerie; }

    public void setFechaAdquisicion(LocalDateTime fechaAdquisicion) { this.fechaAdquisicion = fechaAdquisicion; }
}


