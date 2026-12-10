package br.inatel.veterinaria.animais;

import br.inatel.veterinaria.base.Domesticavel;

public class Gato extends Animal implements Domesticavel {

    public Gato(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está miando");
    }

    @Override
    public void alimentar() {
        System.out.println(nome + " está comendo peixe");
    }

    @Override
    public void brincar() {
        System.out.println(nome + " está brincando com a bola de pelo");
    }
}
