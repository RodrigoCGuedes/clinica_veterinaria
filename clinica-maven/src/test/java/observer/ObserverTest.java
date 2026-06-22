package observer;

import decorator.Consulta;
import model.Animal;
import model.Atendimento;
import model.Tutor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Observer - Notificações automáticas")
class ObserverTest {

    private Atendimento atendimento;
    private ByteArrayOutputStream saida;
    private PrintStream saidaOriginal;

    @BeforeEach
    void setUp() {
        atendimento = new Atendimento(
                new Tutor("Carlos"),
                new Animal("Bolinha", "Cão"),
                new Consulta()
        );
        // Redireciona System.out para capturar prints
        saida = new ByteArrayOutputStream();
        saidaOriginal = System.out;
        System.setOut(new PrintStream(saida));
    }

    @AfterEach
    void tearDown() {
        System.setOut(saidaOriginal);
    }

    @Test
    @DisplayName("ObservadorTutor notifica quando estado vira EmAtendimento")
    void tutorNotificadoAoIniciarAtendimento() {
        atendimento.adicionarObservador(new ObservadorTutor());
        atendimento.avancar(); // Agendado → EmAtendimento
        assertTrue(saida.toString().contains("Tutor avisado: atendimento iniciado."));
    }

    @Test
    @DisplayName("ObservadorTutor NÃO notifica quando estado vira Finalizado")
    void tutorNaoNotificadoAoFinalizar() {
        atendimento.adicionarObservador(new ObservadorTutor());
        atendimento.avancar(); // → EmAtendimento (imprime)
        saida.reset();
        atendimento.avancar(); // → Finalizado (não deve imprimir)
        assertFalse(saida.toString().contains("Tutor avisado"));
    }

    @Test
    @DisplayName("ObservadorVeterinario notifica quando estado vira Cancelado")
    void veterinarioNotificadoAoCancelar() {
        atendimento.adicionarObservador(new ObservadorVeterinario());
        atendimento.cancelar(); // Agendado → Cancelado
        assertTrue(saida.toString().contains("Veterinário avisado: atendimento cancelado."));
    }

    @Test
    @DisplayName("ObservadorVeterinario NÃO notifica ao avançar para EmAtendimento")
    void veterinarioNaoNotificadoAoAvancar() {
        atendimento.adicionarObservador(new ObservadorVeterinario());
        atendimento.avancar();
        assertFalse(saida.toString().contains("Veterinário avisado"));
    }

    @Test
    @DisplayName("Múltiplos observadores são todos notificados")
    void multiplosObservadoresNotificados() {
        atendimento.adicionarObservador(new ObservadorTutor());
        atendimento.adicionarObservador(new ObservadorVeterinario());
        atendimento.avancar(); // → EmAtendimento: tutor notificado
        String resultado = saida.toString();
        assertTrue(resultado.contains("Tutor avisado: atendimento iniciado."));
        assertFalse(resultado.contains("Veterinário avisado")); // vet só no cancelamento
    }

    @Test
    @DisplayName("Sem observadores, avancar não lança exceção")
    void semObservadoresNaoLancaExcecao() {
        assertDoesNotThrow(() -> atendimento.avancar());
    }

    @Test
    @DisplayName("Observador adicionado depois do evento não é notificado retroativamente")
    void observadorAdicionadoDepoisNaoENotificado() {
        atendimento.avancar(); // → EmAtendimento (sem observador ainda)
        atendimento.adicionarObservador(new ObservadorTutor());
        // nenhuma notificação deve ter sido emitida antes da adição
        assertTrue(saida.toString().isEmpty());
    }
}
