package decorator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Decorator - Cálculo de valores dos serviços")
class DecoratorTest {

    @Test
    @DisplayName("Consulta simples deve custar R$ 100,00")
    void consultaSimplesCustacem() {
        Servico servico = new Consulta();
        assertEquals(100.0f, servico.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Consulta com taxa de domicílio deve custar R$ 150,00")
    void consultaComTaxaDomicilio() {
        Servico servico = new TaxaDomicilio(new Consulta());
        assertEquals(150.0f, servico.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Consulta com desconto de adotado deve custar R$ 90,00")
    void consultaComDescontoAdotado() {
        Servico servico = new DescontoAdotado(new Consulta());
        assertEquals(90.0f, servico.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Consulta com taxa de domicílio + desconto de adotado deve custar R$ 135,00")
    void consultaComTaxaEDesconto() {
        Servico servico = new DescontoAdotado(new TaxaDomicilio(new Consulta()));
        assertEquals(135.0f, servico.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Desconto aplicado antes da taxa resulta em valor diferente (ordem importa)")
    void ordemDoDecoratorImporta() {
        Servico taxaDepoisDesconto  = new DescontoAdotado(new TaxaDomicilio(new Consulta())); // 135
        Servico descontoDepoisTaxa  = new TaxaDomicilio(new DescontoAdotado(new Consulta())); // 140
        assertNotEquals(taxaDepoisDesconto.getValor(), descontoDepoisTaxa.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Múltiplas taxas de domicílio se acumulam")
    void duplasTaxasDomicilio() {
        Servico servico = new TaxaDomicilio(new TaxaDomicilio(new Consulta()));
        assertEquals(200.0f, servico.getValor(), 0.001f);
    }

    @Test
    @DisplayName("Múltiplos descontos de adotado se acumulam")
    void duplosDescontosAdotado() {
        Servico servico = new DescontoAdotado(new DescontoAdotado(new Consulta()));
        assertEquals(81.0f, servico.getValor(), 0.001f);
    }
}
