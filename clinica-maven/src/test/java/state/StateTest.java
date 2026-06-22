package state;

import decorator.Consulta;
import model.Animal;
import model.Atendimento;
import model.Tutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("State - Transições de situação do atendimento")
class StateTest {

    private Atendimento atendimento;

    @BeforeEach
    void setUp() {
        atendimento = new Atendimento(
                new Tutor("Maria"),
                new Animal("Mimi", "Gato"),
                new Consulta()
        );
    }

    @Test
    @DisplayName("Atendimento inicia na situação Agendado")
    void iniciaComoAgendado() {
        assertInstanceOf(SituacaoAgendado.class, atendimento.getSituacao());
    }

    @Test
    @DisplayName("Agendado → avancar → EmAtendimento")
    void agendadoParaEmAtendimento() {
        atendimento.avancar();
        assertInstanceOf(SituacaoEmAtendimento.class, atendimento.getSituacao());
    }

    @Test
    @DisplayName("EmAtendimento → avancar → Finalizado")
    void emAtendimentoParaFinalizado() {
        atendimento.avancar(); // Agendado → EmAtendimento
        atendimento.avancar(); // EmAtendimento → Finalizado
        assertInstanceOf(SituacaoFinalizado.class, atendimento.getSituacao());
    }

    @Test
    @DisplayName("Agendado → cancelar → Cancelado")
    void agendadoParaCancelado() {
        atendimento.cancelar();
        assertInstanceOf(SituacaoCancelado.class, atendimento.getSituacao());
    }

    @Test
    @DisplayName("EmAtendimento → cancelar → lança exceção (cancelamento inválido)")
    void emAtendimentoNaoPodeCancelar() {
        atendimento.avancar(); // → EmAtendimento
        RuntimeException ex = assertThrows(RuntimeException.class, atendimento::cancelar);
        assertEquals("Cancelamento inválido.", ex.getMessage());
    }

    @Test
    @DisplayName("Finalizado → avancar → lança exceção (transição inválida)")
    void finalizadoNaoPodeAvancar() {
        atendimento.avancar(); // → EmAtendimento
        atendimento.avancar(); // → Finalizado
        RuntimeException ex = assertThrows(RuntimeException.class, atendimento::avancar);
        assertEquals("Transição inválida.", ex.getMessage());
    }

    @Test
    @DisplayName("Finalizado → cancelar → lança exceção (cancelamento inválido)")
    void finalizadoNaoPodeCancelar() {
        atendimento.avancar();
        atendimento.avancar(); // → Finalizado
        RuntimeException ex = assertThrows(RuntimeException.class, atendimento::cancelar);
        assertEquals("Cancelamento inválido.", ex.getMessage());
    }

    @Test
    @DisplayName("Cancelado → avancar → lança exceção (transição inválida)")
    void canceladoNaoPodeAvancar() {
        atendimento.cancelar(); // → Cancelado
        RuntimeException ex = assertThrows(RuntimeException.class, atendimento::avancar);
        assertEquals("Transição inválida.", ex.getMessage());
    }

    @Test
    @DisplayName("Cancelado → cancelar novamente → lança exceção")
    void canceladoNaoPodeCancelarNovamente() {
        atendimento.cancelar();
        assertThrows(RuntimeException.class, atendimento::cancelar);
    }
}
