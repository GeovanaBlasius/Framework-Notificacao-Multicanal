/**
 * Canal de e-mail. Não manda e-mail de verdade, só imprime (é um trabalho de faculdade).
 */
public class CanalEmail extends CanalBase {

    @Override
    protected boolean validar(String destinatario) { return destinatario.contains("@"); }

    @Override
    protected String formatar(Notificacao n) { return n.toString(); }

    @Override
    protected String descricaoErro() { return "nao e e-mail"; }

    @Override
    public String getNome() { return "EMAIL"; }

    @Override
    public TipoCanal getTipo() { return TipoCanal.EMAIL; }
}
