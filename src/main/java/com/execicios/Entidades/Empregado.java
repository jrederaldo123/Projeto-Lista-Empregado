package com.execicios.Entidades;

public class Empregado {

    // Atributos da Classe Empregado
    private int id;
    private String nome;
    private  double salario;

    // Construtor Emprgado


    public Empregado(int id, String nome, double salario) {
        this.setId(id);
        this.setNome(nome);
        this.setSalario(salario);
    }

    // gets e sets Empregado
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Metodo toString
    @Override
    public String toString() {
        return "Empregado: " +
                "id= " + id +
                ", nome= '" + nome + '\'' +
                ", salario= R$ " + salario +
                '}';
    }

    // Metodos de Empregado

    public void aumentaSalario(int taxa){
        this.salario += salario * taxa/100.0;
    }
}