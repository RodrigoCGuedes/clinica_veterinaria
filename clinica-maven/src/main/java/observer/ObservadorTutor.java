package observer;

import model.Atendimento;
import state.SituacaoEmAtendimento;

public class ObservadorTutor implements Observador {
    @Override
    public void atualizar(Atendimento atendimento) {
        if (atendimento.getSituacao() instanceof SituacaoEmAtendimento) {
            System.out.println("Tutor avisado: atendimento iniciado.");
        }
    }
}
