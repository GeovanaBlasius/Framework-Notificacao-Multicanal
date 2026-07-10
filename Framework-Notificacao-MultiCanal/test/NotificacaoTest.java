import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes JUnit dos 5 padrões (Builder, Factory Method, Template Method,
 * Decorator, Observer) e dos canais.
 */
class NotificacaoTest {

    private Notificacao nova(String dest) {
        return new Notificacao.Builder(dest).titulo("T").mensagem("M").build();
    }

    // ---------- BUILDER ----------

    @Test
    void builderGuardaOsDados() {
        Notificacao n = nova("a@b.com");
        assertEquals("a@b.com", n.getDestinatario());
        assertEquals("T", n.getTitulo());
        assertEquals("M", n.getMensagem());
    }

    @Test
    void builderNaoAceitaDestinatarioVazio() {
        assertThrows(IllegalArgumentException.class,
            () -> new Notificacao.Builder("  "));
    }

    @Test
    void builderTemCamposOpcionais() {
        Notificacao n = new Notificacao.Builder("a@b.com").build();
        assertEquals("", n.getTitulo());
        assertEquals("", n.getMensagem());
    }

    // ---------- FACTORY METHOD ----------

    @Test
    void factoryCriaCanalDoTipoCorreto() {
        assertEquals(TipoCanal.EMAIL, CanalFactory.criar(TipoCanal.EMAIL).getTipo());
        assertEquals(TipoCanal.SMS, CanalFactory.criar(TipoCanal.SMS).getTipo());
        assertEquals(TipoCanal.WHATSAPP, CanalFactory.criar(TipoCanal.WHATSAPP).getTipo());
        assertEquals(TipoCanal.PUSH, CanalFactory.criar(TipoCanal.PUSH).getTipo());
    }

    // ---------- CANAIS (TEMPLATE METHOD) ----------

    @Test
    void emailAceitaEmailValido() {
        assertTrue(new CanalEmail().enviar(nova("a@b.com")));
    }

    @Test
    void emailRejeitaEmailInvalido() {
        assertFalse(new CanalEmail().enviar(nova("sem-arroba")));
    }

    @Test
    void smsAceitaTelefone() {
        assertTrue(new CanalSms().enviar(nova("+55 11 99999-9999")));
    }

    @Test
    void smsRejeitaTelefoneInvalido() {
        assertFalse(new CanalSms().enviar(nova("a@b.com")));
    }

    @Test
    void whatsAppAceitaTelefoneInternacional() {
        assertTrue(new CanalWhatsApp().enviar(nova("+5511999999999")));
    }

    @Test
    void whatsAppRejeitaTelefoneSemMaisNoInicio() {
        assertFalse(new CanalWhatsApp().enviar(nova("5511999999999")));
    }

    @Test
    void pushAceitaTokenDeDispositivo() {
        assertTrue(new CanalPush().enviar(nova("dispositivo-token-abc123456789")));
    }

    @Test
    void pushRejeitaTokenCurto() {
        assertFalse(new CanalPush().enviar(nova("tok123")));
    }

    // ---------- DECORATOR ----------

    @Test
    void decoratorMantemOResultadoDoCanal() {
        Canal decorado = new CanalComLog(new CanalEmail());
        assertTrue(decorado.enviar(nova("a@b.com")));
        assertFalse(decorado.enviar(nova("invalido")));
    }

    @Test
    void decoratorMantemONomeETipoDoCanal() {
        Canal decorado = new CanalComLog(new CanalEmail());
        assertEquals("EMAIL", decorado.getNome());
        assertEquals(TipoCanal.EMAIL, decorado.getTipo());
    }

    // ---------- OBSERVER ----------

    @Test
    void ouvinteEhAvisadoAposEnvio() {
        Notificador nf = new Notificador();
        nf.adicionarCanal(new CanalEmail());
        List<String> avisos = new ArrayList<>();
        nf.adicionarOuvinte((n, canal, ok) -> avisos.add(canal.getNome() + ":" + ok));

        nf.enviarPorTodos(nova("a@b.com"));

        assertEquals(1, avisos.size());
        assertEquals("EMAIL:true", avisos.get(0));
    }

    @Test
    void variosOuvintesSaoAvisados() {
        Notificador nf = new Notificador();
        nf.adicionarCanal(new CanalEmail());
        List<String> avisos = new ArrayList<>();
        nf.adicionarOuvinte((n, c, ok) -> avisos.add("ouvinte1"));
        nf.adicionarOuvinte((n, c, ok) -> avisos.add("ouvinte2"));

        nf.enviarPorTodos(nova("a@b.com"));

        assertEquals(2, avisos.size());
    }

    // ---------- NOTIFICADOR ----------

    @Test
    void notificadorContaSucessos() {
        Notificador nf = new Notificador();
        nf.adicionarCanal(new CanalEmail());
        nf.adicionarCanal(new CanalSms());
        // e-mail passa no canal de e-mail e falha no SMS -> 1 sucesso
        assertEquals(1, nf.enviarPorTodos(nova("a@b.com")));
    }

    @Test
    void notificadorSemCanalNaoEnviaNada() {
        assertEquals(0, new Notificador().enviarPorTodos(nova("a@b.com")));
    }
}
