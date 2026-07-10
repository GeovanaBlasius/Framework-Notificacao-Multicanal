import java.util.ArrayList;
import java.util.List;

/**
 * O núcleo do framework: guarda os canais e ouvintes registrados, envia por
 * todos os canais e avisa os ouvintes (padrão <b>Observer</b>) sem conhecer
 * quem eles são. Novos canais entram via {@link #adicionarCanal}, sem
 * precisar mudar esta classe.
 */
public class Notificador {

    private final List<Canal> canais = new ArrayList<>();
    private final List<Ouvinte> ouvintes = new ArrayList<>();

    /**
     * Registra um canal.
     * @param canal canal a adicionar
     */
    public void adicionarCanal(Canal canal) {
        canais.add(canal);
    }

    /**
     * Registra um ouvinte (Observer).
     * @param ouvinte quem quer ser avisado dos envios
     */
    public void adicionarOuvinte(Ouvinte ouvinte) {
        ouvintes.add(ouvinte);
    }

    /** @return canais registrados */
    public List<Canal> getCanais() { return canais; }

    /**
     * Envia a notificação por todos os canais registrados e avisa os ouvintes.
     * @param n a notificação
     * @return quantos canais enviaram com sucesso
     */
    public int enviarPorTodos(Notificacao n) {
        int ok = 0;
        for (Canal c : canais) {
            boolean sucesso = c.enviar(n);
            if (sucesso) ok++;
            for (Ouvinte o : ouvintes) {
                o.aposEnvio(n, c, sucesso);
            }
        }
        return ok;
    }
}
