/**
 * <b>Padrão OBSERVER (comportamental):</b> quem quiser reagir a envios
 * (gravar log, contar falhas, disparar retry...) se registra no
 * {@link Notificador} com {@code adicionarOuvinte} e é avisado após cada
 * envio — o Notificador não precisa conhecer ninguém.
 */
public interface Ouvinte {

    /**
     * Chamado depois de cada tentativa de envio.
     * @param n       notificação enviada
     * @param canal   canal usado
     * @param sucesso se deu certo
     */
    void aposEnvio(Notificacao n, Canal canal, boolean sucesso);
}
