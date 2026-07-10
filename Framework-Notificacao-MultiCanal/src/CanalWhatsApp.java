/**
 * Canal de WhatsApp. Só imprime; exige telefone em formato internacional (com +).
 */
public class CanalWhatsApp extends CanalBase {

    @Override
    protected boolean validar(String destinatario) { return destinatario.matches("\\+[0-9]{8,15}"); }

    @Override
    protected String formatar(Notificacao n) {
        return "[" + n.getDestinatario() + "] " + n.getTitulo() + ": " + n.getMensagem();
    }

    @Override
    protected String descricaoErro() { return "nao e telefone internacional"; }

    @Override
    public String getNome() { return "WHATSAPP"; }

    @Override
    public TipoCanal getTipo() { return TipoCanal.WHATSAPP; }
}
