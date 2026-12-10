package br.inatel.veterinaria.base;

import br.inatel.veterinaria.animais.Cachorro;
import br.inatel.veterinaria.animais.Gato;
import br.inatel.veterinaria.animais.Passaro;
import br.inatel.veterinaria.clinica.Consulta;
import br.inatel.veterinaria.clinica.Clinica;
import br.inatel.veterinaria.clinica.Veterinario;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {

            Cachorro cachorro = new Cachorro("Rex", 2019);
            Gato gato = new Gato("Abigail", 2017);
            Passaro passaro = new Passaro("Greg", 2023);

            System.out.println("\n---Ficha dos Animais---");
            System.out.println(cachorro.getNome() + ":");
            Utils.calcularIdade(gato.anoNascimento);
            System.out.println(gato.getNome() + ":");
            Utils.calcularIdade(cachorro.anoNascimento);
            System.out.println(passaro.getNome() + ":");
            Utils.calcularIdade(passaro.anoNascimento);

            System.out.println("\n---O que estão fazendo:---");
            cachorro.alimentar();
            cachorro.brincar();
            cachorro.emitirSom();
            gato.alimentar();
            gato.brincar();
            gato.emitirSom();
            passaro.alimentar();
            passaro.emitirSom();

            Consulta consulta1 = new Consulta(cachorro, "Sr. Hector");
            Consulta consulta2 = new Consulta(gato, "Srta. Marisa");
            Consulta consulta3 = new Consulta(passaro, "Sr. Hector");

            List<Consulta> consultas = new ArrayList<>();

            consultas.add(consulta1);
            consultas.add(consulta2);
            consultas.add(consulta3);

            Clinica clinica = new Clinica("-Clinica InaBichos", consultas);

            System.out.println(clinica.nome + " consultas atuais:");
            clinica.mostrarConsultas(consultas);

        } catch (NullPointerException e) {
            System.out.println("\nUm erro inesperado aconteceu");
        }
    }
}
