/**
 * <b>Padrão FACTORY METHOD (criacional):</b> centraliza a criação dos canais
 * concretos num único ponto. Quem usa o framework pede um {@link TipoCanal}
 * e recebe um {@link Canal} pronto, sem precisar conhecer CanalEmail,
 * CanalSms, CanalWhatsApp ou CanalPush.
 */
public class CanalFactory {

    private CanalFactory() {}

    /**
     * Cria o canal correspondente ao tipo informado.
     * @param tipo tipo do canal desejado
     * @return instância do canal
     */
    public static Canal criar(TipoCanal tipo) {
        switch (tipo) {
            case EMAIL: return new CanalEmail();
            case SMS: return new CanalSms();
            case WHATSAPP: return new CanalWhatsApp();
            case PUSH: return new CanalPush();
            default: throw new IllegalArgumentException("tipo de canal desconhecido: " + tipo);
        }
    }
}
