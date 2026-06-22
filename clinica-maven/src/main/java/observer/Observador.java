package observer;

import model.Atendimento;

public interface Observador {
    void atualizar(Atendimento atendimento);
}
