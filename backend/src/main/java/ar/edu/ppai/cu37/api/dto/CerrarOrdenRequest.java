package ar.edu.ppai.cu37.api.dto;

import java.util.List;

public class CerrarOrdenRequest {
    private String observacion;
    private List<MotivoDTO> motivos;
    private boolean notificarMail;
    private boolean notificarCCRS;

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public List<MotivoDTO> getMotivos() { return motivos; }
    public void setMotivos(List<MotivoDTO> motivos) { this.motivos = motivos; }
    public boolean isNotificarMail() { return notificarMail; }
    public void setNotificarMail(boolean notificarMail) { this.notificarMail = notificarMail; }
    public boolean isNotificarCCRS() { return notificarCCRS; }
    public void setNotificarCCRS(boolean notificarCCRS) { this.notificarCCRS = notificarCCRS; }

    public static class MotivoDTO {
        private int idTipo;
        private String comentario;
        public int getIdTipo() { return idTipo; }
        public void setIdTipo(int idTipo) { this.idTipo = idTipo; }
        public String getComentario() { return comentario; }
        public void setComentario(String comentario) { this.comentario = comentario; }
    }
}


