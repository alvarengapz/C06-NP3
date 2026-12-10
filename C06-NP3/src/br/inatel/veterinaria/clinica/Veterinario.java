package br.inatel.veterinaria.clinica;

import br.inatel.veterinaria.animais.Animal;

public class Veterinario {

    public String nome;

    public Veterinario(String nome) {
        this.nome = nome;
    }

    public void examinar(Animal animal) {
        System.out.println(nome + " está examinando o " + animal.getNome());
    }

}
