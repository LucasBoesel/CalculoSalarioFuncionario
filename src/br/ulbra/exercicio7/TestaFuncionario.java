package br.ulbra.exercicio7;

import java.util.Scanner;

public class TestaFuncionario {

    public static void main(String[] args) {
         Funcionario funcionario = new Funcionario();
        Scanner ler = new Scanner(System.in);
        
         System.out.print("Digite o nome do funcionário: ");
        funcionario.setNomeFuncionario(ler.nextLine());
        System.out.print("Digite o cargo do funcionário: ");
        funcionario.setCargo(ler.nextLine());
        System.out.print("Digite o valor da hora trabalhada: ");
        funcionario.setValorHora(ler.nextDouble());
        System.out.print("Digite o total de horas trabalhadas: ");
        funcionario.setTotalHora(ler.nextDouble());
        System.out.print("Digite o valor dos descontos: ");
        funcionario.setDesconto(ler.nextDouble());
        
         System.out.println("Nome do funcionário: " + funcionario.getNomeFuncionario());
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println("Salário Bruto: " + funcionario.calcularSalarioBruto());
        System.out.println("Salário Líquido: " + funcionario.calcularSalarioLiquido());
    }
}
