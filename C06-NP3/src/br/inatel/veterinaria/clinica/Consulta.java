package br.inatel.veterinaria.clinica;

import br.inatel.veterinaria.animais.Animal;

public class Consulta {

    public Animal animal;
    public Veterinario veterinario;

    public Consulta(Animal animal, String nomeVeterinario) {
        this.animal = animal;
        this.veterinario.nome = nomeVeterinario;
    }
}
