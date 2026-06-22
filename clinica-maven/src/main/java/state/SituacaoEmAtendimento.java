package state;

import model.Atendimento;

public class SituacaoEmAtendimento extends SituacaoAtendimento {
    @Override
    public void avancar(Atendimento a) { a.setSituacao(new SituacaoFinalizado()); }
}
