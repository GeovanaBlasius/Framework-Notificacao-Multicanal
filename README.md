# Framework Notificação Multi-Canal

Framework Java para envio de notificações por múltiplos canais (e-mail, SMS, WhatsApp e push), desenvolvido para a disciplina de POO2.

## Padrões de projeto aplicados

- **Factory Method** (`CanalFactory`) — cria canais sem acoplar o código cliente às classes concretas.
- **Template Method** (`CanalBase`) — define o algoritmo de envio, deixando etapas específicas para cada canal.
- **Decorator** (`CanalComLog`) — adiciona comportamento (log) a um canal existente sem alterá-lo.
- **Builder** (`Notificacao.Builder`) — monta notificações passo a passo.
- **Observer** (`Ouvinte`) — notifica interessados sobre o resultado de cada envio.

## Estrutura

```
Framework-Notificacao-MultiCanal/
├── src/        # código-fonte
├── test/       # testes (JUnit 5)
├── doc/        # javadoc gerado
└── diagrama/   # diagrama de classes
```

## Como executar

Compile e rode `Main.java` a partir de `Framework-Notificacao-MultiCanal/src` para ver uma demonstração do framework enviando notificações pelos quatro canais.

## Testes

Os testes usam JUnit 5 e estão em `Framework-Notificacao-MultiCanal/test/NotificacaoTest.java`.
