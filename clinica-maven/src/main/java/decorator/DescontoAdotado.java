package decorator;

public class DescontoAdotado extends ServicoDecorator {
    public DescontoAdotado(Servico servico) { super(servico); }

    @Override
    public float getValor() { return servico.getValor() * 0.9f; }
}
