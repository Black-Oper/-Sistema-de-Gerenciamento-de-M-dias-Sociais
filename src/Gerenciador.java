import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class GerenciadorMidiaSocial {
    private final Map<String, IMidiaSocial> plataformas;

    public GerenciadorMidiaSocial() {
        this.plataformas = new HashMap<>();
    }

    public void adicionarPlataforma(String nome, IMidiaSocial midiaSocial) {
        plataformas.put(nome, midiaSocial);
    }

    public List<Publicacao> publicarEmTodas(Conteudo conteudo) {
        List<Publicacao> publicacoes = new ArrayList<>();
        for (Map.Entry<String, IMidiaSocial> entry : plataformas.entrySet()) {
            try {
                Publicacao pub = entry.getValue().publicar(conteudo);
                publicacoes.add(pub);
                System.out.println("✓ Publicado em " + entry.getKey() + ": " + pub.getId());
            } catch (Exception e) {
                System.err.println("✗ Erro ao publicar em " + entry.getKey() + ": " + e.getMessage());
            }
        }
        return publicacoes;
    }

    public Publicacao publicarEm(String plataforma, Conteudo conteudo) {
        IMidiaSocial midia = plataformas.get(plataforma);
        if (midia == null) {
            throw new IllegalArgumentException("Plataforma não encontrada: " + plataforma);
        }
        return midia.publicar(conteudo);
    }

    public Estatisticas obterEstatisticas(String plataforma, String publicacaoId) {
        IMidiaSocial midia = plataformas.get(plataforma);
        if (midia == null) {
            throw new IllegalArgumentException("Plataforma não encontrada: " + plataforma);
        }
        return midia.obterEstatisticas(publicacaoId);
    }
}
