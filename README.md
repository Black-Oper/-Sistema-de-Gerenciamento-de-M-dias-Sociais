# 🌐 Sistema de Gerenciamento de Mídias Sociais

Sistema unificado para gerenciar publicações em múltiplas plataformas de redes sociais utilizando o **padrão de projeto Adapter**.

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Padrão de Projeto](#padrão-de-projeto)
- [Arquitetura](#arquitetura)
- [Estrutura do Código](#estrutura-do-código)
- [Como Usar](#como-usar)
- [Funcionalidades](#funcionalidades)
- [Exemplos](#exemplos)
- [Diagrama UML](#diagrama-uml)
- [Requisitos](#requisitos)
- [Contribuindo](#contribuindo)

## 🎯 Sobre o Projeto

Este sistema permite gerenciar publicações em diferentes plataformas de redes sociais (TikTok, Twitter, Instagram e LinkedIn) através de uma interface unificada. O projeto resolve o problema de trabalhar com APIs incompatíveis, fornecendo uma camada de abstração consistente.

### Problemas Resolvidos

- ✅ Integração com múltiplas APIs com interfaces diferentes
- ✅ Publicação simultânea em várias plataformas
- ✅ Gerenciamento centralizado de conteúdo
- ✅ Obtenção de estatísticas de forma padronizada
- ✅ Fácil adição de novas plataformas

## 🔧 Padrão de Projeto

### Adapter Pattern

O **padrão Adapter** é utilizado para converter a interface de uma classe em outra interface esperada pelos clientes. Permite que classes com interfaces incompatíveis trabalhem juntas.

**No contexto deste projeto:**
- **Target (Alvo):** `IMidiaSocial` - interface comum desejada
- **Adaptee (Adaptado):** APIs específicas (TikTokApi, TwitterApi, etc.)
- **Adapter (Adaptador):** Classes que implementam `IMidiaSocial` e encapsulam as APIs

### Factory Pattern

O **padrão Factory** é usado para criar instâncias de adaptadores sem expor a lógica de criação ao cliente.

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────┐
│     GerenciadorMidiaSocial              │
│  (Gerencia múltiplas plataformas)       │
└──────────────┬──────────────────────────┘
               │
               │ usa
               ▼
┌─────────────────────────────────────────┐
│          IMidiaSocial                    │
│         <<interface>>                    │
└──────────────┬──────────────────────────┘
               │
               │ implementada por
               │
    ┌──────────┴──────────┬───────────┬──────────┐
    ▼                     ▼           ▼          ▼
┌─────────┐      ┌──────────┐  ┌──────────┐  ┌──────────┐
│ TikTok  │      │ Twitter  │  │Instagram │  │LinkedIn  │
│ Adapter │      │ Adapter  │  │ Adapter  │  │ Adapter  │
└────┬────┘      └────┬─────┘  └────┬─────┘  └────┬─────┘
     │                │             │             │
     │ usa            │ usa         │ usa         │ usa
     ▼                ▼             ▼             ▼
┌─────────┐      ┌──────────┐  ┌──────────┐  ┌──────────┐
│ TikTok  │      │ Twitter  │  │Instagram │  │LinkedIn  │
│   API   │      │   API    │  │   API    │  │   API    │
└─────────┘      └──────────┘  └──────────┘  └──────────┘
```

## 📁 Estrutura do Código

### Classes de Modelo

**`Conteudo`**
- Representa o conteúdo a ser publicado
- Atributos: `texto`, `mediaUrl`, `tags`

**`Publicacao`**
- Representa uma publicação realizada
- Atributos: `id`, `plataforma`, `conteudo`, `dataPublicacao`

**`Estatisticas`**
- Armazena métricas de uma publicação
- Atributos: `curtidas`, `compartilhamentos`, `comentarios`, `visualizacoes`

### Interface

**`IMidiaSocial`**
```java
interface IMidiaSocial {
    Publicacao publicar(Conteudo conteudo);
    Publicacao verPublicacao(String publicacaoId);
    Estatisticas obterEstatisticas(String publicacaoId);
    boolean curtir(String publicacaoId);
}
```

### APIs Externas (Simuladas)

- `TiktokApi` - API original do TikTok
- `TwitterApi` - API original do Twitter
- `InstagramApi` - API original do Instagram
- `LinkedInApi` - API original do LinkedIn

*Nota: As APIs estão simuladas para fins de demonstração*

### Adapters

Cada adapter implementa `IMidiaSocial` e traduz as chamadas para a API específica:

- `TiktokAdapter`
- `TwitterAdapter`
- `InstagramAdapter`
- `LinkedInAdapter`

### Factory

**`SocialMediaFactory`**
- Cria instâncias de adaptadores baseado no nome da plataforma
- Centraliza a lógica de criação

### Gerenciador

**`GerenciadorMidiaSocial`**
- Gerencia múltiplas plataformas
- Permite publicação em massa
- Centraliza operações

## 🚀 Como Usar

### 1. Configuração Básica

```java
// Criar gerenciador
GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();

// Adicionar plataformas
gerenciador.adicionarPlataforma("TikTok", 
    SocialMediaFactory.criarMidiaSocial("tiktok"));
gerenciador.adicionarPlataforma("Twitter", 
    SocialMediaFactory.criarMidiaSocial("twitter"));
gerenciador.adicionarPlataforma("Instagram", 
    SocialMediaFactory.criarMidiaSocial("instagram"));
gerenciador.adicionarPlataforma("LinkedIn", 
    SocialMediaFactory.criarMidiaSocial("linkedin"));
```

### 2. Criar Conteúdo

```java
Conteudo conteudo = new Conteudo(
    "Olá mundo das redes sociais! 🚀",
    "https://example.com/imagem.jpg",
    List.of("tech", "social", "inovacao")
);
```

### 3. Publicar em Todas as Plataformas

```java
List<Publicacao> publicacoes = gerenciador.publicarEmTodas(conteudo);
```

### 4. Publicar em Plataforma Específica

```java
Publicacao tweet = gerenciador.publicarEm("Twitter", conteudo);
```

### 5. Obter Estatísticas

```java
Estatisticas stats = gerenciador.obterEstatisticas(
    "Twitter", 
    tweet.getId()
);
System.out.println(stats);
```

## ✨ Funcionalidades

### Operações Principais

| Funcionalidade | Descrição |
|---------------|-----------|
| `publicar()` | Publica conteúdo em uma plataforma |
| `publicarEmTodas()` | Publica em todas as plataformas configuradas |
| `verPublicacao()` | Recupera informações de uma publicação |
| `obterEstatisticas()` | Obtém métricas de engajamento |
| `curtir()` | Curte uma publicação |

### Plataformas Suportadas

- 🎵 **TikTok** - Vídeos curtos
- 🐦 **Twitter** - Tweets e threads
- 📸 **Instagram** - Fotos e stories
- 💼 **LinkedIn** - Posts profissionais

## 💡 Exemplos

### Exemplo 1: Campanha Multi-Plataforma

```java
GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();

// Configurar plataformas
gerenciador.adicionarPlataforma("TikTok", 
    SocialMediaFactory.criarMidiaSocial("tiktok"));
gerenciador.adicionarPlataforma("Instagram", 
    SocialMediaFactory.criarMidiaSocial("instagram"));

// Criar conteúdo da campanha
Conteudo campanha = new Conteudo(
    "🎉 Lançamento do novo produto! #NovoProduto",
    "https://exemplo.com/produto.jpg",
    List.of("lancamento", "novidade", "produto")
);

// Publicar em todas
List<Publicacao> posts = gerenciador.publicarEmTodas(campanha);
System.out.println("Publicado em " + posts.size() + " plataformas!");
```

### Exemplo 2: Análise de Engajamento

```java
// Publicar conteúdo
Publicacao post = gerenciador.publicarEm("Instagram", conteudo);

// Aguardar engajamento...
Thread.sleep(5000);

// Verificar estatísticas
Estatisticas stats = gerenciador.obterEstatisticas(
    "Instagram", 
    post.getId()
);

System.out.println("Curtidas: " + stats.getCurtidas());
System.out.println("Comentários: " + stats.getComentarios());
System.out.println("Compartilhamentos: " + stats.getCompartilhamentos());
System.out.println("Visualizações: " + stats.getVisualizacoes());
```

### Exemplo 3: Post Específico por Plataforma

```java
// Criar conteúdo específico para Twitter
Conteudo tweetContent = new Conteudo(
    "Breaking news! 🔥 #Trending",
    null,  // Sem mídia
    List.of("news", "breaking", "trending")
);

// Publicar apenas no Twitter
Publicacao tweet = gerenciador.publicarEm("Twitter", tweetContent);
System.out.println("Tweet ID: " + tweet.getId());
```

## 📊 Diagrama UML

O projeto segue o diagrama UML fornecido, implementando:

- **4 APIs externas** com interfaces incompatíveis
- **4 Adapters** para padronização
- **1 Interface comum** (`IMidiaSocial`)
- **1 Factory** para criação de instâncias
- **1 Gerenciador** para orquestração
- **3 Classes de modelo** (Conteudo, Publicacao, Estatisticas)

## 📋 Requisitos

- **Java 11** ou superior
- Bibliotecas padrão do Java (java.time, java.util)

### Compilação

```bash
javac Main.java
```

### Execução

```bash
java Main
```

## 🎓 Conceitos Demonstrados

### Design Patterns

1. **Adapter Pattern** - Conversão de interfaces incompatíveis
2. **Factory Pattern** - Criação centralizada de objetos
3. **Facade Pattern** - Simplificação de subsistemas complexos (GerenciadorMidiaSocial)

### Princípios SOLID

- ✅ **Single Responsibility** - Cada classe tem uma responsabilidade única
- ✅ **Open/Closed** - Aberto para extensão, fechado para modificação
- ✅ **Liskov Substitution** - Adapters podem substituir a interface
- ✅ **Interface Segregation** - Interface enxuta e focada
- ✅ **Dependency Inversion** - Dependência de abstrações, não de implementações

## 🔄 Extensibilidade

### Adicionar Nova Plataforma

1. Criar a classe API (ex: `FacebookApi`)
2. Criar o Adapter (ex: `FacebookAdapter implements IMidiaSocial`)
3. Adicionar ao Factory:
```java
case "facebook":
    return new FacebookAdapter(new FacebookApi());
```
4. Registrar no gerenciador:
```java
gerenciador.adicionarPlataforma("Facebook", 
    SocialMediaFactory.criarMidiaSocial("facebook"));
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaPlataforma`)
3. Commit suas mudanças (`git commit -m 'Adiciona suporte ao Facebook'`)
4. Push para a branch (`git push origin feature/NovaPlataforma`)
5. Abra um Pull Request

## 📝 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

## 👥 Autores

Desenvolvido como exemplo de implementação do padrão Adapter em Java.

## 📧 Contato

Para dúvidas ou sugestões, abra uma issue no repositório.

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

**Happy Coding!** 🚀