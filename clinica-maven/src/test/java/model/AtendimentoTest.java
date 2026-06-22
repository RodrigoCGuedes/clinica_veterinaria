package model;

import decorator.Consulta;
import decorator.DescontoAdotado;
import decorator.TaxaDomicilio;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import state.SituacaoAgendado;
import state.SituacaoEmAtendimento;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Atendimento - Integração geral")
class AtendimentoTest {

    private Atendimento criarAtendimentoPadrao() {
        return new Atendimento(
                new Tutor("João"),
                new Animal("Rex", "Cão"),
                new Consulta()
        );
    }

    @Test
    @DisplayName("Atendimento armazena tutor corretamente")
    void tutorCorreto() {
        Atendimento a = criarAtendimentoPadrao();
        assertEquals("João", a.getTutor().getNome());
    }

    @Test
    @DisplayName("Atendimento armazena animal corretamente")
    void animalCorreto() {
        Atendimento a = criarAtendimentoPadrao();
        assertEquals("Rex", a.getAnimal().getNome());
        assertEquals("Cão", a.getAnimal().getEspecie());
    }

    @Test
    @DisplayName("Valor do serviço é calculado corretamente via decorators")
    void valorServicoComDecorators() {
        Atendimento a = new Atendimento(
                new Tutor("Ana"),
                new Animal("Fifi", "Gato"),
                new DescontoAdotado(new TaxaDomicilio(new Consulta()))
        );
        assertEquals(135.0f, a.getServico().getValor(), 0.001f);
    }

    @Test
    @DisplayName("Fluxo completo: Agendado → EmAtendimento → Finalizado")
    void fluxoCompletoFeliz() {
        Atendimento a = criarAtendimentoPadrao();
        assertInstanceOf(state.SituacaoAgendado.class, a.getSituacao());

        a.avancar();
        assertInstanceOf(state.SituacaoEmAtendimento.class, a.getSituacao());

        a.avancar();
        assertInstanceOf(state.SituacaoFinalizado.class, a.getSituacao());
    }

    @Test
    @DisplayName("Fluxo de cancelamento: Agendado → Cancelado")
    void fluxoCancelamento() {
        Atendimento a = criarAtendimentoPadrao();
        a.cancelar();
        assertInstanceOf(state.SituacaoCancelado.class, a.getSituacao());
    }

    @Test
    @DisplayName("Atendimento com serviço simples (apenas consulta) retorna R$ 100")
    void servicoSimplesConsulta() {
        Atendimento a = criarAtendimentoPadrao();
        assertEquals(100.0f, a.getServico().getValor(), 0.001f);
    }
}
