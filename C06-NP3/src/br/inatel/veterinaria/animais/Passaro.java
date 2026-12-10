package br.inatel.veterinaria.animais;

public class Passaro extends Animal {

    public Passaro(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está cantando");
    }

    @Override
    public void alimentar() {
        System.out.println(nome + " está comendo alpiste");
    }
}
