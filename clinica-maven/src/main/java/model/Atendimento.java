package model;

import decorator.Servico;
import observer.Observador;
import state.SituacaoAgendado;
import state.SituacaoAtendimento;

import java.util.ArrayList;
import java.util.List;

public class Atendimento {

    private Tutor tutor;
    private Animal animal;
    private Servico servico;
    private SituacaoAtendimento situacao;
    private List<Observador> observadores;

    public Atendimento(Tutor tutor, Animal animal, Servico servico) {
        this.tutor = tutor;
        this.animal = animal;
        this.servico = servico;
        this.situacao = new SituacaoAgendado();
        this.observadores = new ArrayList<>();
    }

    public void avancar() { situacao.avancar(this); notificar(); }
    public void cancelar() { situacao.cancelar(this); notificar(); }

    public void adicionarObservador(Observador o) { observadores.add(o); }

    private void notificar() {
        for (Observador o : observadores) o.atualizar(this);
    }

    public Tutor getTutor() { return tutor; }
    public Animal getAnimal() { return animal; }
    public Servico getServico() { return servico; }
    public SituacaoAtendimento getSituacao() { return situacao; }
    public void setSituacao(SituacaoAtendimento s) { this.situacao = s; }
}
