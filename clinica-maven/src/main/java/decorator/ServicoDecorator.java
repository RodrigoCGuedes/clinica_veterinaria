package decorator;

public abstract class ServicoDecorator implements Servico {
    protected Servico servico;

    public ServicoDecorator(Servico servico) { this.servico = servico; }
}
