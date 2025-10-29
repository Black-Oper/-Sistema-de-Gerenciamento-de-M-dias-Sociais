import java.time.LocalDateTime;
import java.util.Map;

class TiktokAdapter implements IMidiaSocial {
    private final TiktokApi tiktokApi;

    public TiktokAdapter(TiktokApi tiktokApi) {
        this.tiktokApi = tiktokApi;
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        String videoId = tiktokApi.postVideo(conteudo.getTexto(), 
            conteudo.getMediaUrl(), conteudo.getTags());
        return new Publicacao(videoId, "TikTok", conteudo, LocalDateTime.now());
    }

    @Override
    public Publicacao verPublicacao(String publicacaoId) {
        return tiktokApi.watchVideo(publicacaoId);
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = tiktokApi.seeStatistics(publicacaoId);
        return new Estatisticas(
            stats.get("likes"),
            stats.get("shares"),
            stats.get("comments"),
            stats.get("views")
        );
    }

    @Override
    public boolean curtir(String publicacaoId) {
        tiktokApi.likeVideo(publicacaoId);
        return true;
    }
}

class TwitterAdapter implements IMidiaSocial {
    private final TwitterApi twitterApi;

    public TwitterAdapter(TwitterApi twitterApi) {
        this.twitterApi = twitterApi;
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        String tweetId = twitterApi.tweet(conteudo.getTexto(), conteudo.getMediaUrl());
        return new Publicacao(tweetId, "Twitter", conteudo, LocalDateTime.now());
    }

    @Override
    public Publicacao verPublicacao(String publicacaoId) {
        return twitterApi.seeTweet(publicacaoId);
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = twitterApi.seeStatistics(publicacaoId);
        return new Estatisticas(
            stats.get("likes"),
            stats.get("retweets"),
            stats.get("replies"),
            stats.get("impressions")
        );
    }

    @Override
    public boolean curtir(String publicacaoId) {
        twitterApi.likeTweet(publicacaoId);
        return true;
    }
}

class InstagramAdapter implements IMidiaSocial {
    private final InstagramApi instagramApi;

    public InstagramAdapter(InstagramApi instagramApi) {
        this.instagramApi = instagramApi;
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        String postId = instagramApi.publicarFoto(conteudo.getTexto(), 
            conteudo.getMediaUrl(), "");
        return new Publicacao(postId, "Instagram", conteudo, LocalDateTime.now());
    }

    @Override
    public Publicacao verPublicacao(String publicacaoId) {
        return instagramApi.verPublicacao(publicacaoId);
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = instagramApi.verEstatisticas(publicacaoId);
        return new Estatisticas(
            stats.get("curtidas"),
            stats.get("compartilhamentos"),
            stats.get("comentarios"),
            stats.get("visualizacoes")
        );
    }

    @Override
    public boolean curtir(String publicacaoId) {
        instagramApi.likePublicacao(publicacaoId);
        return true;
    }
}

class LinkedInAdapter implements IMidiaSocial {
    private final LinkedInApi linkedinApi;

    public LinkedInAdapter(LinkedInApi linkedinApi) {
        this.linkedinApi = linkedinApi;
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        String postId = linkedinApi.publicar(conteudo.getTexto(), 
            conteudo.getMediaUrl(), conteudo.getTexto());
        return new Publicacao(postId, "LinkedIn", conteudo, LocalDateTime.now());
    }

    @Override
    public Publicacao verPublicacao(String publicacaoId) {
        return linkedinApi.verPublicacao(publicacaoId);
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = linkedinApi.verEstatisticas(publicacaoId);
        return new Estatisticas(
            stats.get("curtidas"),
            stats.get("compartilhamentos"),
            stats.get("comentarios"),
            stats.get("visualizacoes")
        );
    }

    @Override
    public boolean curtir(String publicacaoId) {
        linkedinApi.likePublicacao(publicacaoId);
        return true;
    }
}
