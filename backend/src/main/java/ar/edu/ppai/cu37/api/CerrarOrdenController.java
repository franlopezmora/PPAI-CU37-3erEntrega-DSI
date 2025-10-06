package ar.edu.ppai.cu37.api;

import ar.edu.ppai.cu37.api.dto.CerrarOrdenRequest;
import ar.edu.ppai.cu37.domain.MotivoTipo;
import ar.edu.ppai.cu37.service.CerrarOrdenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CerrarOrdenController {
    private final CerrarOrdenService service;

    public CerrarOrdenController(CerrarOrdenService service) { this.service = service; }

    @GetMapping("/ordenes/eligibles")
    public List<Map<String, String>> ordenesElegibles() { return service.listarOrdenesElegibles(); }

    @GetMapping("/motivos")
    public List<MotivoTipo> motivos() { return service.listarTiposMotivo(); }

    @PostMapping("/ordenes/{numero}/cerrar")
    public ResponseEntity<?> cerrarOrden(@PathVariable("numero") int numero, @RequestBody CerrarOrdenRequest request) {
        java.util.List<java.util.Map<String, Object>> motivos = new java.util.ArrayList<>();
        if (request.getMotivos() != null) {
            for (var m : request.getMotivos()) {
                java.util.Map<String, Object> map = new java.util.HashMap<>();
                map.put("idTipo", m.getIdTipo());
                map.put("comentario", m.getComentario());
                motivos.add(map);
            }
        }
        boolean ok = service.cerrarOrden(numero, request.getObservacion(), motivos);
        if (!ok) return ResponseEntity.badRequest().body(java.util.Map.of("ok", false));
        return ResponseEntity.ok(java.util.Map.of("ok", true));
    }
}


