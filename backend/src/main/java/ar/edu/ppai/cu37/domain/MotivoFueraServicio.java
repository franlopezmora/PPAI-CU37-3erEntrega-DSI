package ar.edu.ppai.cu37.domain;

public class MotivoFueraServicio {
    private MotivoTipo tipo;
    private String comentario;

    public MotivoFueraServicio() {}

    public MotivoFueraServicio(MotivoTipo tipo, String comentario) {
        this.tipo = tipo;
        this.comentario = comentario;
    }

    public MotivoTipo getTipo() { return tipo; }
    public void setTipo(MotivoTipo tipo) { this.tipo = tipo; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
}


