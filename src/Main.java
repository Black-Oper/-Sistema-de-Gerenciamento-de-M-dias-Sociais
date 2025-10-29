import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criar gerenciador
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();

        // Adicionar plataformas usando a factory
        gerenciador.adicionarPlataforma("TikTok", SocialMediaFactory.criarMidiaSocial("tiktok"));
        gerenciador.adicionarPlataforma("Twitter", SocialMediaFactory.criarMidiaSocial("twitter"));
        gerenciador.adicionarPlataforma("Instagram", SocialMediaFactory.criarMidiaSocial("instagram"));
        gerenciador.adicionarPlataforma("LinkedIn", SocialMediaFactory.criarMidiaSocial("linkedin"));

        // Criar conteúdo
        Conteudo conteudo = new Conteudo(
            "Olá mundo das redes sociais! 🚀",
            "https://example.com/imagem.jpg",
            List.of("tech", "social", "inovacao")
        );

        System.out.println("=== Publicando em todas as plataformas ===");
        List<Publicacao> publicacoes = gerenciador.publicarEmTodas(conteudo);

        System.out.println("\n=== Verificando estatísticas ===");
        for (Publicacao pub : publicacoes) {
            Estatisticas stats = gerenciador.obterEstatisticas(pub.getPlataforma(), pub.getId());
            System.out.println(pub.getPlataforma() + " - " + stats);
        }

        System.out.println("\n=== Publicando apenas no Twitter ===");
        Publicacao tweetPost = gerenciador.publicarEm("Twitter", 
            new Conteudo("Post exclusivo do Twitter!", "url", List.of("twitter")));
        System.out.println("Tweet publicado: " + tweetPost);
    }
}