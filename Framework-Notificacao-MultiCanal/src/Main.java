/**
 * Demonstração do framework: Builder, Factory Method, Template Method,
 * Decorator e Observer em ação.
 */
public class Main {

    /**
     * Roda a demo.
     * @param args ignorado
     */
    public static void main(String[] args) {
        Notificador notificador = new Notificador();

        // FACTORY METHOD: cria os canais sem conhecer as classes concretas
        Canal email = CanalFactory.criar(TipoCanal.EMAIL);
        Canal sms = CanalFactory.criar(TipoCanal.SMS);
        Canal whatsapp = CanalFactory.criar(TipoCanal.WHATSAPP);
        Canal push = CanalFactory.criar(TipoCanal.PUSH);

        // DECORATOR: e-mail ganha log sem mudar a classe CanalEmail
        notificador.adicionarCanal(new CanalComLog(email));
        notificador.adicionarCanal(sms);
        notificador.adicionarCanal(whatsapp);
        notificador.adicionarCanal(push);

        // OBSERVER: ouvinte registrado, avisado após cada envio
        notificador.adicionarOuvinte((n, canal, sucesso) ->
                System.out.println("[OUVINTE] " + canal.getNome()
                        + (sucesso ? " entregou" : " falhou") + ": " + n.getTitulo()));

        // BUILDER: monta cada notificação passo a passo
        // (TEMPLATE METHOD roda por baixo dos panos dentro de cada Canal.enviar)
        Notificacao n1 = new Notificacao.Builder("geovana@exemplo.com")
                .titulo("Oi")
                .mensagem("Notificacao por e-mail.")
                .build();

        Notificacao n2 = new Notificacao.Builder("+5511999999999")
                .titulo("Oi de novo")
                .mensagem("Mesma coisa, por SMS ou WhatsApp.")
                .build();

        Notificacao n3 = new Notificacao.Builder("dispositivo-token-abc123456789")
                .titulo("Novidade")
                .mensagem("Notificacao por push.")
                .build();

        System.out.println("== notificacao 1 (e-mail) ==");
        notificador.enviarPorTodos(n1);

        System.out.println("\n== notificacao 2 (telefone) ==");
        notificador.enviarPorTodos(n2);

        System.out.println("\n== notificacao 3 (push) ==");
        notificador.enviarPorTodos(n3);
    }
}
