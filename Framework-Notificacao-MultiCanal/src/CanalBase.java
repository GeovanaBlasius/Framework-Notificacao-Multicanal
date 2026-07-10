/**
 * <b>Padrão TEMPLATE METHOD (comportamental):</b> fixa o algoritmo comum a todo
 * canal — validar o destinatário, formatar a mensagem e "enviar" (imprimir) —
 * e deixa cada canal concreto (e-mail, SMS, WhatsApp, push) definir só as
 * partes que mudam: como validar e como formatar.
 */
public abstract class CanalBase implements Canal {

    /** Executa o algoritmo comum; os canais concretos não sobrescrevem isto. */
    @Override
    public final boolean enviar(Notificacao n) {
        if (!validar(n.getDestinatario())) {
            System.out.println("[" + getNome() + "] falhou: '" + n.getDestinatario() + "' " + descricaoErro());
            return false;
        }
        System.out.println("[" + getNome() + "] " + formatar(n));
        return true;
    }

    /**
     * @param destinatario a validar
     * @return true se é válido para este canal
     */
    protected abstract boolean validar(String destinatario);

    /**
     * @param n notificação
     * @return linha já formatada para "envio"
     */
    protected abstract String formatar(Notificacao n);

    /** @return motivo da rejeição, usado na mensagem de erro */
    protected abstract String descricaoErro();
}
