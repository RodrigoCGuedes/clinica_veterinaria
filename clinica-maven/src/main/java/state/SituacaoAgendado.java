package state;

import model.Atendimento;

public class SituacaoAgendado extends SituacaoAtendimento {
    @Override
    public void avancar(Atendimento a) { a.setSituacao(new SituacaoEmAtendimento()); }

    @Override
    public void cancelar(Atendimento a) { a.setSituacao(new SituacaoCancelado()); }
}
