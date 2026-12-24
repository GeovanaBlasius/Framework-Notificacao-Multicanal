# Framework Notificação Multi-Canal

Framework Java para envio de notificações por vários canais (e-mail, SMS, WhatsApp e push), construído para praticar cinco padrões de projeto.

![Java](https://img.shields.io/badge/Java-17%2B-orange) ![JUnit 5](https://img.shields.io/badge/testes-JUnit%205-25A162) ![Status](https://img.shields.io/badge/status-acad%C3%AAmico-lightgrey)

## Contexto

Trabalho da disciplina de **Programação Orientada a Objetos II (POO2)** do curso de Ciência da Computação do IFC Campus Rio do Sul. Os envios são **simulados** (impressos no console): o foco é a arquitetura, não a integração com provedores reais.

## Padrões de projeto aplicados

| Padrão | Onde | Para quê |
|---|---|---|
| **Builder** (criacional) | `Notificacao.Builder` | Monta a notificação passo a passo; destinatário obrigatório, título e mensagem opcionais. |
| **Factory Method** (criacional) | `CanalFactory` + `TipoCanal` | Cria canais sem acoplar o cliente às classes concretas. |
| **Template Method** (comportamental) | `CanalBase` | `enviar()` é `final`: valida o destinatário, formata e imprime; cada canal só implementa `validar`, `formatar` e `descricaoErro`. |
| **Decorator** (estrutural) | `CanalComLog` | Adiciona log antes/depois do envio sem mudar o canal decorado. |
| **Observer** (comportamental) | `Ouvinte` + `Notificador` | Avisa os interessados do resultado de cada envio. |

## Funcionalidades

- `Notificador` envia uma notificação por todos os canais cadastrados e devolve quantos tiveram sucesso.
- Validação do destinatário por canal:
  - **E-mail:** precisa conter `@`.
  - **SMS:** telefone (dígitos, `+`, espaços, parênteses e hífen, 8+ caracteres); mensagem cortada em 160 caracteres.
  - **WhatsApp:** telefone internacional (`+` seguido de 8 a 15 dígitos).
  - **Push:** token de dispositivo (16+ caracteres alfanuméricos, `_` ou `-`); mensagem cortada em 178 caracteres.
- Ouvintes são registrados com lambda (`Ouvinte` é uma interface funcional).

## Exemplo de uso

```java
Notificador notificador = new Notificador();
notificador.adicionarCanal(new CanalComLog(CanalFactory.criar(TipoCanal.EMAIL)));
notificador.adicionarCanal(CanalFactory.criar(TipoCanal.SMS));
notificador.adicionarOuvinte((n, canal, ok) ->
        System.out.println(canal.getNome() + (ok ? " entregou" : " falhou")));

Notificacao n = new Notificacao.Builder("pessoa@exemplo.com")
        .titulo("Oi")
        .mensagem("Notificação por e-mail.")
        .build();

notificador.enviarPorTodos(n);
```

## Pré-requisitos

- JDK 17 ou mais novo (testado com JDK 21)
- Para os testes: JUnit 5 (pela IDE ou pelo `junit-platform-console-standalone`)

## Como rodar

A demonstração está em `Main.java` e envia três notificações (e-mail, telefone e push) pelos quatro canais:

```bash
cd Framework-Notificacao-MultiCanal
javac -d bin src/*.java
java -cp bin Main
```

A pasta `bin/` é ignorada pelo Git.

## Testes

Os testes (JUnit 5) estão em `Framework-Notificacao-MultiCanal/test/NotificacaoTest.java` e cobrem os cinco padrões e as regras de cada canal. O jeito mais simples é rodar pela IDE (IntelliJ ou VS Code com a extensão Java), marcando `src` como código e `test` como testes. Pelo terminal, com o `junit-platform-console-standalone` baixado:

```bash
cd Framework-Notificacao-MultiCanal
javac -d bin -cp junit-platform-console-standalone.jar src/*.java test/*.java
java -jar junit-platform-console-standalone.jar -cp bin --scan-classpath
```

## Documentação

- **Javadoc:** gerado em [`Framework-Notificacao-MultiCanal/doc/`](Framework-Notificacao-MultiCanal/doc/index.html) (abra o `index.html` no navegador). Para regerar: `javadoc -d doc src/*.java`.
- **Diagrama de classes:** [`diagrama/diagrama-classes.png`](Framework-Notificacao-MultiCanal/diagrama/diagrama-classes.png), com o fonte PlantUML em `diagrama-classes.puml`.

## Estrutura

```
Framework-Notificacao-MultiCanal/
├── src/
│   ├── Canal.java            # interface dos canais
│   ├── CanalBase.java        # Template Method
│   ├── CanalEmail.java, CanalSms.java, CanalWhatsApp.java, CanalPush.java
│   ├── CanalComLog.java      # Decorator
│   ├── CanalFactory.java     # Factory Method
│   ├── TipoCanal.java
│   ├── Notificacao.java      # Builder
│   ├── Notificador.java      # dispara envios e avisa ouvintes
│   ├── Ouvinte.java          # Observer
│   └── Main.java             # demonstração
├── test/NotificacaoTest.java # JUnit 5
├── doc/                      # Javadoc gerado
└── diagrama/                 # diagrama de classes (PNG + PlantUML)
```

## Status e próximos passos

Trabalho concluído para a disciplina. Ideias para evoluir:

- Organizar em pacotes e adicionar Maven ou Gradle (com JUnit declarado), para compilar e testar com um comando.
- Rodar os testes no GitHub Actions.
- Publicar o Javadoc no GitHub Pages.

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul.
