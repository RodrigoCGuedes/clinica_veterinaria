package state;

import model.Atendimento;

public abstract class SituacaoAtendimento {
    public void avancar(Atendimento a) { throw new RuntimeException("Transição inválida."); }
    public void cancelar(Atendimento a) { throw new RuntimeException("Cancelamento inválido."); }
}
