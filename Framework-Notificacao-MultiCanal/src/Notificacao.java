/**
 * Uma notificação: quem recebe, título e mensagem.
 *
 * <p><b>Padrão BUILDER (criacional):</b> em vez de um construtor com vários
 * parâmetros na ordem certa, monta-se o objeto passo a passo:</p>
 * <pre>{@code
 * Notificacao n = new Notificacao.Builder("a@b.com")
 *     .titulo("Oi").mensagem("Tudo bem?").build();
 * }</pre>
 */
public class Notificacao {

    private final String destinatario;
    private final String titulo;
    private final String mensagem;

    private Notificacao(Builder b) {
        this.destinatario = b.destinatario;
        this.titulo = b.titulo;
        this.mensagem = b.mensagem;
    }

    /** @return destinatário */
    public String getDestinatario() { return destinatario; }

    /** @return título */
    public String getTitulo() { return titulo; }

    /** @return mensagem */
    public String getMensagem() { return mensagem; }

    @Override
    public String toString() {
        return "[" + destinatario + "] " + titulo + ": " + mensagem;
    }

    /** Builder da notificação (padrão Builder). */
    public static class Builder {
        private final String destinatario;
        private String titulo = "";
        private String mensagem = "";

        /**
         * Começa o builder com o único campo obrigatório.
         * @param destinatario e-mail, telefone ou token, dependendo do canal
         */
        public Builder(String destinatario) {
            if (destinatario == null || destinatario.isBlank())
                throw new IllegalArgumentException("destinatario obrigatorio");
            this.destinatario = destinatario;
        }

        /**
         * Define o título.
         * @param t título
         * @return o builder
         */
        public Builder titulo(String t) { this.titulo = t; return this; }

        /**
         * Define a mensagem.
         * @param m mensagem
         * @return o builder
         */
        public Builder mensagem(String m) { this.mensagem = m; return this; }

        /** @return a notificação montada */
        public Notificacao build() { return new Notificacao(this); }
    }
}
