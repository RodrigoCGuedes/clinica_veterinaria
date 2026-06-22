package decorator;

public class TaxaDomicilio extends ServicoDecorator {
    public TaxaDomicilio(Servico servico) { super(servico); }

    @Override
    public float getValor() { return servico.getValor() + 50.0f; }
}
