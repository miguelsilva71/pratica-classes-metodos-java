package br.com.fiap.main;

import br.com.fiap.bean.FolhaDePagamento;

import java.util.Scanner;

public class MainScanner {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        FolhaDePagamento ler = new FolhaDePagamento();
        System.out.printf("Digite o salário bruto: ");
        ler.salarioBruto = scan.nextDouble();
        System.out.printf("Digite o numero de dependentes: ");
        ler.numeroDeDependentes = scan.nextInt();
        System.out.printf("Digite o desconto do INSS ");
        ler.descontoINSS = scan.nextDouble();
        System.out.printf("Digite o valor do plano de saúde: ");
        ler.valorPlanoDeSaude = scan.nextDouble();
        System.out.printf("\nSalario bruto: R$ %.2f\nDependentes: %d\nDesconto do INSS: %.2f%%\nValor do plano de saúde%.2f\n",ler.salarioBruto, ler.numeroDeDependentes, ler.descontoINSS, ler.valorPlanoDeSaude);
        double salarioLiquido = ler.calcularSalarioLiquido();
        System.out.printf("Salário Liquido: %.2f\n", salarioLiquido);


    }
}
