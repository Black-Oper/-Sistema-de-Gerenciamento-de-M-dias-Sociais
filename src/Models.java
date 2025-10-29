import java.time.LocalDateTime;
import java.util.*;

class Conteudo {
    private final String texto;
    private final String mediaUrl;
    private final List<String> tags;

    public Conteudo(String texto, String mediaUrl, List<String> tags) {
        this.texto = texto;
        this.mediaUrl = mediaUrl;
        this.tags = tags != null ? tags : new ArrayList<>();
    }

    public String getTexto() { return texto; }
    public String getMediaUrl() { return mediaUrl; }
    public List<String> getTags() { return tags; }
}

class Publicacao {
    private final String id;
    private final String plataforma;
    private final Conteudo conteudo;
    private final LocalDateTime dataPublicacao;

    public Publicacao(String id, String plataforma, Conteudo conteudo, LocalDateTime dataPublicacao) {
        this.id = id;
        this.plataforma = plataforma;
        this.conteudo = conteudo;
        this.dataPublicacao = dataPublicacao;
    }

    public String getId() { return id; }
    public String getPlataforma() { return plataforma; }
    public Conteudo getConteudo() { return conteudo; }
    public LocalDateTime getDataPublicacao() { return dataPublicacao; }

    @Override
    public String toString() {
        return String.format("Publicacao[id=%s, plataforma=%s, data=%s]", 
            id, plataforma, dataPublicacao);
    }
}

class Estatisticas {
    private final int curtidas;
    private final int compartilhamentos;
    private final int comentarios;
    private final int visualizacoes;

    public Estatisticas(int curtidas, int compartilhamentos, int comentarios, int visualizacoes) {
        this.curtidas = curtidas;
        this.compartilhamentos = compartilhamentos;
        this.comentarios = comentarios;
        this.visualizacoes = visualizacoes;
    }

    public int getCurtidas() { return curtidas; }
    public int getCompartilhamentos() { return compartilhamentos; }
    public int getComentarios() { return comentarios; }
    public int getVisualizacoes() { return visualizacoes; }

    @Override
    public String toString() {
        return String.format("Estatisticas[curtidas=%d, compartilhamentos=%d, comentarios=%d, visualizacoes=%d]",
            curtidas, compartilhamentos, comentarios, visualizacoes);
    }
}