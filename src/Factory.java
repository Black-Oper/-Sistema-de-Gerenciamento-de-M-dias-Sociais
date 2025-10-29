class SocialMediaFactory {
    public static IMidiaSocial criarMidiaSocial(String plataforma) {
        switch (plataforma.toLowerCase()) {
            case "tiktok" -> {
                return new TiktokAdapter(new TiktokApi());
            }
            case "twitter" -> {
                return new TwitterAdapter(new TwitterApi());
            }
            case "instagram" -> {
                return new InstagramAdapter(new InstagramApi());
            }
            case "linkedin" -> {
                return new LinkedInAdapter(new LinkedInApi());
            }
            default -> throw new IllegalArgumentException("Plataforma não suportada: " + plataforma);
        }
    }
}