
package Atividade2questaoletraB;

/**
 *
 * @author BILSÃ
 */
import java.util.ArrayList;

class Lavajato {
    ArrayList<Atendimento> atendimentos = new ArrayList<>();

    void atender(String servico, Veiculo v) {
        Atendimento a = new Atendimento(servico, v);
        atendimentos.add(a);
    }

    void proximo() {
        if (atendimentos.size() > 0) {
            Atendimento a = atendimentos.remove(0);
            System.out.println("Servico: " + a.servico);
        }
    }
}
