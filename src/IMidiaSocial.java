interface IMidiaSocial {
    Publicacao publicar(Conteudo conteudo);
    Publicacao verPublicacao(String publicacaoId);
    Estatisticas obterEstatisticas(String publicacaoId);
    boolean curtir(String publicacaoId);
}