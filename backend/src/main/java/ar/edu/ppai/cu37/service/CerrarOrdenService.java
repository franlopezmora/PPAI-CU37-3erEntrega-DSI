package ar.edu.ppai.cu37.service;

import ar.edu.ppai.cu37.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CerrarOrdenService {
    private final List<Estado> estados = new ArrayList<>();
    private final List<MotivoTipo> tiposMotivo = new ArrayList<>();
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Sismografo> sismografos = new ArrayList<>();
    private final List<OrdenDeInspeccion> ordenes = new ArrayList<>();

    public CerrarOrdenService() {
        // Estados
        Estado estadoPendiente = new Estado(); estadoPendiente.setNombreEstado("Pendiente de Inspección"); estadoPendiente.setAmbito("OrdenInspeccion");
        Estado estadoRealizada = new Estado(); estadoRealizada.setNombreEstado("Completamente Realizada"); estadoRealizada.setAmbito("OrdenInspeccion");
        Estado estadoCerrada = new Estado(); estadoCerrada.setNombreEstado("Cerrada"); estadoCerrada.setAmbito("OrdenInspeccion");
        Estado estadoFueraServicio = new Estado(); estadoFueraServicio.setNombreEstado("Fuera de Servicio"); estadoFueraServicio.setAmbito("Sismografo");
        Estado estadoOperativo = new Estado(); estadoOperativo.setNombreEstado("Operativo"); estadoOperativo.setAmbito("Sismografo");
        estados.addAll(Arrays.asList(estadoPendiente, estadoRealizada, estadoCerrada, estadoFueraServicio, estadoOperativo));

        // Motivos
        tiposMotivo.add(new MotivoTipo(1, "Falla de sensor"));
        tiposMotivo.add(new MotivoTipo(2, "Problema de alimentación"));
        tiposMotivo.add(new MotivoTipo(3, "Mantenimiento programado"));
        tiposMotivo.add(new MotivoTipo(4, "Otro"));

        // Empleados y roles
        Rol rolReparador = new Rol(); rolReparador.setNombreRol("Responsable de Reparaciones"); rolReparador.setDescripcionRol("Repara sismógrafos");
        Empleado empleado1 = new Empleado(); empleado1.setNombre("Juan"); empleado1.setApellido("Perez"); empleado1.setMail("juan.perez@example.com"); empleado1.setTelefono("123456"); empleado1.setRol(rolReparador);
        empleados.add(empleado1);

        // Estación y sismógrafos
        EstacionSismologica est1 = new EstacionSismologica();
        est1.setCodigoEstacion("EST001"); est1.setNombreEstacion("Central Cordoba");
        Sismografo s1 = new Sismografo(); s1.setIdentificadorSismografo("SISM001"); s1.setNroSerie("SN111"); s1.setFechaAdquisicion(LocalDateTime.now().minusYears(2)); s1.setEstacionSismologica(est1);
        Sismografo s2 = new Sismografo(); s2.setIdentificadorSismografo("SISM002"); s2.setNroSerie("SN222"); s2.setFechaAdquisicion(LocalDateTime.now().minusYears(1)); s2.setEstacionSismologica(est1);
        sismografos.addAll(Arrays.asList(s1, s2));

        // Estado inicial operativo para sismógrafos
        s1.ponerSismografoFueraDeServicio(LocalDateTime.now().minusYears(2), Collections.emptyList(), estadoOperativo);
        s2.ponerSismografoFueraDeServicio(LocalDateTime.now().minusYears(1), Collections.emptyList(), estadoOperativo);

        // Órdenes
        ordenes.add(crearOrden(101, LocalDateTime.now().minusDays(10), LocalDateTime.now().minusDays(8), estadoRealizada, empleado1, est1, "Muy mal"));
        ordenes.add(crearOrden(102, LocalDateTime.now().minusDays(5), LocalDateTime.now().minusDays(3), estadoRealizada, empleado1, est1, null));
        ordenes.add(crearOrden(103, LocalDateTime.now().minusDays(2), null, estadoPendiente, empleado1, est1, null));
        ordenes.add(crearOrden(104, LocalDateTime.now().minusDays(15), LocalDateTime.now().minusDays(12), estadoRealizada, empleado1, est1, null));
    }

    private OrdenDeInspeccion crearOrden(int numero, LocalDateTime ini, LocalDateTime fin, Estado estado, Empleado emp, EstacionSismologica est, String obs) {
        OrdenDeInspeccion o = new OrdenDeInspeccion();
        o.setNumeroOrden(numero);
        o.setFechaHoraInicio(ini);
        o.setFechaHoraFinalizacion(fin);
        o.setEstado(estado);
        o.setEmpleado(emp);
        o.setEstacionSismologica(est);
        if (obs != null) o.registrarCierreOrden(fin, obs, estado);
        return o;
    }

    public List<Map<String, String>> listarOrdenesElegibles() {
        // Consideramos "elegibles" las completamente realizadas
        return ordenes.stream()
                .filter(OrdenDeInspeccion::esCompletamenteRealizada)
                .sorted(Comparator.comparingInt(OrdenDeInspeccion::getNumeroOrden))
                .map(o -> {
                    String[] info = o.getInfoOrdenInspeccion(sismografos);
                    return Map.of(
                            "numeroOrden", info[0],
                            "estacion", info[1],
                            "idSismografo", info[2],
                            "fechaFinalizacion", info[3]
                    );
                })
                .collect(Collectors.toList());
    }

    public List<MotivoTipo> listarTiposMotivo() { return new ArrayList<>(tiposMotivo); }

    public boolean cerrarOrden(int numeroOrden, String observacion, List<Map<String, Object>> motivosEntrada) {
        OrdenDeInspeccion orden = ordenes.stream().filter(o -> o.getNumeroOrden() == numeroOrden).findFirst().orElse(null);
        if (orden == null) return false;
        if (observacion == null || observacion.trim().isEmpty()) return false;
        if (motivosEntrada == null || motivosEntrada.isEmpty()) return false;

        Estado estadoCerrado = estados.stream().filter(e -> e.esAmbitoOrden() && e.esCerrado()).findFirst().orElse(null);
        Estado estadoFDS = estados.stream().filter(e -> e.esAmbitoSismografo() && e.esFueraDeServicio()).findFirst().orElse(null);
        if (estadoCerrado == null || estadoFDS == null) return false;

        LocalDateTime ahora = LocalDateTime.now();
        orden.registrarCierreOrden(ahora, observacion, estadoCerrado);

        List<AbstractMap.SimpleEntry<String, MotivoTipo>> motivos = new ArrayList<>();
        for (Map<String, Object> m : motivosEntrada) {
            Integer id = (Integer) m.get("idTipo");
            String comentario = Objects.toString(m.get("comentario"), "");
            MotivoTipo tipo = tiposMotivo.stream().filter(t -> t.getIdTipo() == id).findFirst().orElse(null);
            if (tipo != null) motivos.add(new AbstractMap.SimpleEntry<>(comentario, tipo));
        }

        orden.ponerSismografoFueraDeServicio(ahora, motivos, estadoFDS, sismografos);
        return true;
    }
}


