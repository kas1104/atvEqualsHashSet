package pessoa.entity;

import java.util.Objects;

public class Pessoa {
    //Atribbutos privados da classe entidade
    private String nome;
    private int idade;

    //Construtor que recebe e atribui os valores do metodo principal aos atributos da classe entidade
    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    //Metodo que retorna os valores atribuidos a variavel nome
    public String getNome() {
        return nome;
    }

    //Metodo que retorna os valores atribuidos a variavel idade
    public int getIdade() {
        return idade;
    }

    //Sobrescrita que faz a verificação dos valores escritos pelo usuario, impedindo a verificação dos valores da posição dentro da memoria
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Pessoa pessoa = (Pessoa) object;
        return idade == pessoa.idade && Objects.equals(nome, pessoa.nome);
    }

    //Sobrescrita que retorna os valores escritos pelo usuario, substituindo os valores das posições dentro da memoria
    @Override
    public int hashCode() {
        return Objects.hash(nome, idade);
    }

    //Sobrescrita ToString para exibir os dados escritos no sistema
    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
