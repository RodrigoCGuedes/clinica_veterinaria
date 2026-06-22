package observer;

import model.Atendimento;
import state.SituacaoCancelado;

public class ObservadorVeterinario implements Observador {
    @Override
    public void atualizar(Atendimento atendimento) {
        if (atendimento.getSituacao() instanceof SituacaoCancelado) {
            System.out.println("Veterinário avisado: atendimento cancelado.");
        }
    }
}
