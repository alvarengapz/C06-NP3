package br.inatel.veterinaria.clinica;

import java.util.List;

public class Clinica {

    private List<Consulta> consultas;
    public String nome;

    public Clinica(String nome, List<Consulta> consultas) {
        this.nome = nome;
        this.consultas = consultas;
    }

    public void mostrarConsultas(List<Consulta> consultas) {
        for (Consulta consulta : consultas) {
            System.out.println("consulta marcada para ");
        }
    }
}
