package ar.edu.ppai.cu37.api.dto;

import java.util.List;

public class CerrarOrdenRequest {
    private String observacion;
    private List<MotivoDTO> motivos;

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public List<MotivoDTO> getMotivos() { return motivos; }
    public void setMotivos(List<MotivoDTO> motivos) { this.motivos = motivos; }

    public static class MotivoDTO {
        private int idTipo;
        private String comentario;
        public int getIdTipo() { return idTipo; }
        public void setIdTipo(int idTipo) { this.idTipo = idTipo; }
        public String getComentario() { return comentario; }
        public void setComentario(String comentario) { this.comentario = comentario; }
    }
}


