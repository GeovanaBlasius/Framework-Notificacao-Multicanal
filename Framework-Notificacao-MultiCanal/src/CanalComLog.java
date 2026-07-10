/**
 * <b>Padrão DECORATOR (estrutural):</b> envolve qualquer {@link Canal} e
 * adiciona log antes/depois do envio, sem mexer no canal original e sem
 * criar subclasse. Dá pra decorar e-mail, SMS, WhatsApp, push ou qualquer
 * canal futuro criado pela {@link CanalFactory}:
 * <pre>{@code new CanalComLog(CanalFactory.criar(TipoCanal.EMAIL))}</pre>
 */
public class CanalComLog implements Canal {

    private final Canal interno;

    /**
     * Decora o canal recebido.
     * @param interno canal que vai ganhar log
     */
    public CanalComLog(Canal interno) {
        this.interno = interno;
    }

    /** Loga, delega ao canal interno e loga o resultado. */
    @Override
    public boolean enviar(Notificacao n) {
        System.out.println("[LOG] enviando por " + interno.getNome() + "...");
        boolean ok = interno.enviar(n);
        System.out.println("[LOG] resultado: " + (ok ? "sucesso" : "falha"));
        return ok;
    }

    @Override
    public String getNome() { return interno.getNome(); }

    @Override
    public TipoCanal getTipo() { return interno.getTipo(); }
}
