package br.com.fiap.main;

import br.com.fiap.bean.FolhaDePagamento;

public class MainFolha {
    public static void main(String[] args) {
        FolhaDePagamento folha = new FolhaDePagamento();
        folha.salarioBruto = 1000;
        folha.numeroDeDependentes = 3;
        folha.descontoINSS = 20;
        folha.valorPlanoDeSaude = 100;
        System.out.printf("Salário Bruto: R$ %.2f\nDependentes: %d\nDesconto INSS %.1f%%\nPlano de Saúde: R$ %.2f\nSálario Liquido: R$ %.2f\n", folha.salarioBruto, folha.numeroDeDependentes, folha.descontoINSS, folha.valorPlanoDeSaude, folha.calcularSalarioLiquido());
    }
}
