package br.inatel.veterinaria.animais;

import br.inatel.veterinaria.base.Domesticavel;

public class Cachorro extends Animal implements Domesticavel {

    public Cachorro(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está latindo");
    }

    @Override
    public void alimentar() {
        System.out.println(nome + " está comendo ração");
    }

    @Override
    public void brincar() {
        System.out.println(nome + " está brincando com o ossinho");
    }
}
