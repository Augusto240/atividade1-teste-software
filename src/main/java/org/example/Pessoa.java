package org.example;

public class Pessoa {
    private int idade;
    private double peso;
    private String nome;
    private Boolean casada;
    private char genero;

    public Pessoa(int idade, double peso, String nome, Boolean casada, char genero) {
        setIdade(idade);
        setPeso(peso);
        setNome(nome);
        setCasada(casada);
        setGenero(genero);
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade nao pode ser menor que 0");
        }
        if (idade >= 120) {
            throw new IllegalArgumentException("Idade nao pode ser 120 ou mais");
        }
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso precisa ser maior que 0");
        }
        if (peso >= 300) {
            throw new IllegalArgumentException("Peso precisa ser menor que 300");
        }
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("Nome nao pode ser nulo");
        }
        String nomeLimpo = nome.trim();
        if (nomeLimpo.length() < 2) {
            throw new IllegalArgumentException("Nome precisa ter pelo menos 2 letras");
        }
        this.nome = nomeLimpo;
    }

    public Boolean getCasada() {
        return casada;
    }

    public void setCasada(Boolean casada) {
        if (casada == null) {
            throw new IllegalArgumentException("Casada nao pode ser vazio");
        }
        this.casada = casada;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        if (genero != 'M' && genero != 'F') {
            throw new IllegalArgumentException("Genero precisa ser M ou F");
        }
        this.genero = genero;
    }
}
