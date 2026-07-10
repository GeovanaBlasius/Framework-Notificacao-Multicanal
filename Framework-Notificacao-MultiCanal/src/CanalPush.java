/**
 * Canal de push notification. Só imprime; destinatário é um token de dispositivo
 * e a mensagem é truncada em 178 caracteres, como notificação push de verdade.
 */
public class CanalPush extends CanalBase {

    @Override
    protected boolean validar(String destinatario) { return destinatario.matches("[A-Za-z0-9_-]{16,}"); }

    @Override
    protected String formatar(Notificacao n) {
        String msg = n.getMensagem();
        if (msg.length() > 178) msg = msg.substring(0, 175) + "...";
        return "[" + n.getDestinatario() + "] " + n.getTitulo() + ": " + msg;
    }

    @Override
    protected String descricaoErro() { return "nao e token de dispositivo"; }

    @Override
    public String getNome() { return "PUSH"; }

    @Override
    public TipoCanal getTipo() { return TipoCanal.PUSH; }
}
