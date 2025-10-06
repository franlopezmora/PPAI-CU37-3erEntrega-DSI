package ar.edu.ppai.cu37.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CambioEstado {
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin; // null = actual
    private List<MotivoFueraServicio> motivoFueraServicio;
    private Estado estado;

    private CambioEstado() {
        this.motivoFueraServicio = new ArrayList<>();
    }

    public static CambioEstado crear(LocalDateTime fechaHoraInicio,
                                     List<java.util.AbstractMap.SimpleEntry<String, MotivoTipo>> listaMotivosTipoComentario,
                                     Estado estado) {
        CambioEstado cambio = new CambioEstado();
        cambio.fechaHoraInicio = fechaHoraInicio;
        cambio.estado = estado;
        List<java.util.AbstractMap.SimpleEntry<String, MotivoTipo>> lista =
                (listaMotivosTipoComentario != null) ? listaMotivosTipoComentario : new ArrayList<>();
        for (var entry : lista) {
            MotivoFueraServicio motivo = new MotivoFueraServicio(entry.getValue(), entry.getKey());
            cambio.motivoFueraServicio.add(motivo);
        }
        return cambio;
    }

    public boolean esActual() { return fechaHoraFin == null; }

    public void setMotivo(MotivoFueraServicio motivo) {
        if (motivo != null) {
            this.motivoFueraServicio.add(motivo);
        }
    }

    public void setFechaHora(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }

    public void finalizar(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }

    public Estado getEstado() { return estado; }
}


