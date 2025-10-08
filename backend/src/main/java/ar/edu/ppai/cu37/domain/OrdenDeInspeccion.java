package ar.edu.ppai.cu37.domain;

import java.time.LocalDateTime;
import java.util.List;

public class OrdenDeInspeccion {
    private int numeroOrden;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFinalizacion;
    private LocalDateTime fechaHoraCierre;
    private String observacionCierre;
    private Estado estado;
    private Empleado empleado;
    private EstacionSismologica estacionSismologica;

    public boolean esDeEmpleado(Empleado empleadoLogueado) { return empleado == empleadoLogueado; }
    public boolean esCompletamenteRealizada() { return estado != null && estado.esCompletamenteRealizada(); }

    public String[] getInfoOrdenInspeccion(List<Sismografo> sismografos) {
        String nombreEstacion = estacionSismologica.getNombre();
        String idSismografo = estacionSismologica.buscarIdSismografo(sismografos);
        String fechaFinStr = fechaHoraFinalizacion != null ? fechaHoraFinalizacion.toString() : "No finalizada";
        return new String[] { String.valueOf(numeroOrden), nombreEstacion, idSismografo, fechaFinStr };
    }

    public void registrarCierreOrden(LocalDateTime fechaHoraCierre, String observacion, Estado estadoCerrado) {
        this.fechaHoraCierre = fechaHoraCierre;
        this.observacionCierre = observacion;
        this.estado = estadoCerrado;
    }

    public String ponerSismografoFueraDeServicio(LocalDateTime fechaHora,
                                                 List<java.util.AbstractMap.SimpleEntry<String, MotivoTipo>> listaMotivosTipoComentario,
                                                 Estado estadoFueraServicio,
                                                 List<Sismografo> sismografos) {
        return estacionSismologica.ponerSismografoFueraDeServicio(fechaHora, listaMotivosTipoComentario, estadoFueraServicio, sismografos);
    }

    public int getNumeroOrden() { return numeroOrden; }
    public void setNumeroOrden(int numeroOrden) { this.numeroOrden = numeroOrden; }
    public LocalDateTime getFechaHoraFinalizacion() { return fechaHoraFinalizacion; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }
    public void setFechaHoraFinalizacion(LocalDateTime fechaHoraFinalizacion) { this.fechaHoraFinalizacion = fechaHoraFinalizacion; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    public EstacionSismologica getEstacionSismologica() { return estacionSismologica; }
    public void setEstacionSismologica(EstacionSismologica estacionSismologica) { this.estacionSismologica = estacionSismologica; }
}


