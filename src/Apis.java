import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

class TiktokApi {
    public String postVideo(String description, String videoUrl, List<String> tags) {
        return "tiktok_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public Publicacao watchVideo(String videoId) {
        return new Publicacao(videoId, "TikTok", 
            new Conteudo("Video TikTok", "url", List.of()), LocalDateTime.now());
    }

    public Publicacao likeVideo(String videoId) {
        return watchVideo(videoId);
    }

    public Map<String, Integer> seeStatistics(String videoId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("likes", 1500);
        stats.put("shares", 200);
        stats.put("comments", 80);
        stats.put("views", 50000);
        return stats;
    }
}

class TwitterApi {
    public String tweet(String content, String mediaUrl) {
        return "tweet_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public Publicacao seeTweet(String tweetId) {
        return new Publicacao(tweetId, "Twitter", 
            new Conteudo("Tweet", "url", List.of()), LocalDateTime.now());
    }

    public Publicacao likeTweet(String tweetId) {
        return seeTweet(tweetId);
    }

    public Map<String, Integer> seeStatistics(String tweetId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("likes", 850);
        stats.put("retweets", 120);
        stats.put("replies", 45);
        stats.put("impressions", 15000);
        return stats;
    }
}

class InstagramApi {
    public String publicarFoto(String legenda, String fotoUrl, String nomeMusica) {
        return "insta_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public Publicacao verPublicacao(String publicacaoId) {
        return new Publicacao(publicacaoId, "Instagram", 
            new Conteudo("Foto Instagram", "url", List.of()), LocalDateTime.now());
    }

    public Publicacao likePublicacao(String publicacaoId) {
        return verPublicacao(publicacaoId);
    }

    public Map<String, Integer> verEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("curtidas", 2300);
        stats.put("compartilhamentos", 150);
        stats.put("comentarios", 95);
        stats.put("visualizacoes", 25000);
        return stats;
    }
}

class LinkedInApi {
    public String publicar(String legenda, String fotoUrl, String texto) {
        return "linkedin_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public Publicacao verPublicacao(String publicacaoId) {
        return new Publicacao(publicacaoId, "LinkedIn", 
            new Conteudo("Post LinkedIn", "url", List.of()), LocalDateTime.now());
    }

    public Publicacao likePublicacao(String publicacaoId) {
        return verPublicacao(publicacaoId);
    }

    public Map<String, Integer> verEstatisticas(String publicacaoId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("curtidas", 420);
        stats.put("compartilhamentos", 65);
        stats.put("comentarios", 38);
        stats.put("visualizacoes", 8500);
        return stats;
    }
}