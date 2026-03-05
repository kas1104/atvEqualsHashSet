import org.w3c.dom.ls.LSOutput;
import pessoa.entity.Pessoa;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class EstruturaPessoa {
    public static void main(String[] args){
        //Valores que serão adicionados dentro da coleção
        Pessoa pessoaObjeto1 = new Pessoa("Luiz", 23);
        Pessoa pessoaObjeto2 = new Pessoa("Roberto", 34);
        Pessoa pessoaObjeto3 = new Pessoa("Luiz", 23);
        Pessoa pessoaObjeto4 = new Pessoa("Larry", 53);
        Pessoa pessoaObjeto5 = new Pessoa("Roberto", 34);
        Pessoa pessoaObjeto6 = new Pessoa("José", 44);
        Pessoa pessoaObjeto7 = new Pessoa("Pedro", 53);


        //Sempre colocar o tipo ou classe que irei receber os valores
        //Collection HashSet que recebe os valores adicionados, e possui a condição de remover os valores repetidos para evitar redundancia
        Set<Pessoa> listaPessoa = new HashSet<>();

        //Parametro que adiciona os valores a coleção
        listaPessoa.add(pessoaObjeto1);
        listaPessoa.add(pessoaObjeto2);
        listaPessoa.add(pessoaObjeto3);
        listaPessoa.add(pessoaObjeto4);
        listaPessoa.add(pessoaObjeto5);
        listaPessoa.add(pessoaObjeto6);
        listaPessoa.add(pessoaObjeto7);

        //Estrutura de repetição que irá retorna apenas os valores que cumprem as condições da validação abaixo
        for(Pessoa validarLista : listaPessoa){
            if(validarLista.getNome().equals("Luiz") || validarLista.getIdade() == 34){
                System.out.println(validarLista);
            }
        }

        //Mais valores que serão adicionais a coleção
        Pessoa pessoaObjeto8 = new Pessoa("Julio", 56);
        Pessoa pessoaObjeto9 = new Pessoa("Lenny", 24);
        Pessoa pessoaObjeto10 = new Pessoa("Ravio", 12);

        //Parametros que adicionam os valores acima na coleção
        listaPessoa.add(pessoaObjeto8);
        listaPessoa.add(pessoaObjeto9);
        listaPessoa.add(pessoaObjeto10);

        //Quebra de Linha
        System.out.println();

        //Estrutura de repetição que exibe os valores dentro da coleção
        for(Pessoa exibirLista : listaPessoa){
            System.out.println(exibirLista);
        }

        System.out.println("\nO numero de pessoas que sobrou foi: " + listaPessoa.toArray().length + "\n");

        System.out.println("Nesta ultima situação foram adicionados os valores inseridos para compor a lista" +
                " e com a utilização do metodo HashSet, \nos valores que foram repetidos são excluidos evitando redundancia no processo" +
                "\ne após todas as exibições dos valores, é exibido o numero de elementos que estão na collection");
    }
}
