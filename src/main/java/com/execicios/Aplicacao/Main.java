package com.execicios.Aplicacao;

import com.execicios.Entidades.Empregado;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int quantidade = 0;
        int id;
        String nome;
        double salario;
        int percentual;

        System.out.println("==================Cadastro de Empregados ===================");
        System.out.println();
        System.out.print("Entre com a quantidade de empregados a cadastrar: ");
        quantidade = sc.nextInt();
        List<Empregado> listEmpregado = new ArrayList<Empregado>();

        int j = 0;
        for (int i = 0; i < quantidade; i++){
            j = i + 1;
            System.out.println("Entre com os dados do Empregado[" + j +"]:");
            System.out.print("Id: ");
            id = sc.nextInt();
            sc.nextLine();

            System.out.print("Nome: ");
            nome = sc.nextLine();

            System.out.print("Salario: R$ ");
            salario = sc.nextDouble();
            System.out.println();

            Empregado empregado = new Empregado(id, nome, salario);
            listEmpregado.add(empregado);
        }

        System.out.print("Entre com o ID do Empregado que terá o salário Aumentado:");
        id = sc.nextInt();
        int posicao = posicaoId(listEmpregado, id);
        if (posicao == -1) {
            System.out.println("Não existe Empregado com id: " + id);
        } else {
            System.out.print("Entre com o percentual de aumento: ");
            percentual = sc.nextInt();
            listEmpregado.get(posicao).aumentaSalario(percentual);
            System.out.println();
            System.out.println("Lista de empregados:");
            exibeListaII(listEmpregado);
        }




        sc.close();
    }

    public static int posicaoId(List<Empregado> lista, int id){
        for (int i = 0; i < lista.size(); i++){
            if (lista.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public static void exibeLista(List<Empregado> lista){
        for (int i = 0; i < lista.size(); i++){
            System.out.println("Id: " + lista.get(i).getId());
            System.out.println("Nome: " + lista.get(i).getNome());
            System.out.println("Salário: R$ " + lista.get(i).getSalario());
            System.out.println();
        }

    }

    public static void exibeListaII(List<Empregado> lista){
        for (Empregado empregado : lista){
            System.out.println(empregado);
            /* System.out.println("Id: " + empregado.getId());
            System.out.println("Nome: " + empregado.getNome());
            System.out.println("Salário: R$ " + empregado.getSalario());
            System.out.println();*/
        }

    }
}