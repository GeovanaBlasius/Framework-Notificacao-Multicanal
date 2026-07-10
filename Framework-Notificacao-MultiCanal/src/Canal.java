/**
 * Um canal por onde dá pra mandar notificação (e-mail, SMS, push, WhatsApp...).
 * Ponto de extensão do framework: para suportar um novo meio de envio,
 * basta implementar esta interface, sem alterar o {@link Notificador}.
 */
public interface Canal {

    /**
     * Envia a notificação.
     * @param n a notificação
     * @return true se deu certo
     */
    boolean enviar(Notificacao n);

    /** @return nome do canal */
    String getNome();

    /** @return tipo do canal */
    TipoCanal getTipo();
}
