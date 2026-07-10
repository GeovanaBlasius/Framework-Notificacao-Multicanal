/**
 * Canal de SMS. Também só imprime, mas trunca em 160 caracteres como SMS de verdade.
 */
public class CanalSms extends CanalBase {

    @Override
    protected boolean validar(String destinatario) { return destinatario.matches("[+0-9() -]{8,}"); }

    @Override
    protected String formatar(Notificacao n) {
        String msg = n.getMensagem();
        if (msg.length() > 160) msg = msg.substring(0, 157) + "...";
        return "[" + n.getDestinatario() + "] " + msg;
    }

    @Override
    protected String descricaoErro() { return "nao e telefone"; }

    @Override
    public String getNome() { return "SMS"; }

    @Override
    public TipoCanal getTipo() { return TipoCanal.SMS; }
}
