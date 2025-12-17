package br.ulbra.exercicio7;

public class Funcionario {

    private String nomeFuncionario;
    private String cargo;
    private double valorHora;
    private double totalHora;
    private double desconto;

    public Funcionario() {
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public void setTotalHora(double totalHora) {
        this.totalHora = totalHora;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public String getCargo() {
        return cargo;
    }

    public double getValorHora() {
        return valorHora;
    }

    public double getTotalHora() {
        return totalHora;
    }

    public double getDesconto() {
        return desconto;
    }
    
    public double calcularSalarioLiquido() {
        double salarioBruto = valorHora * totalHora;
        return salarioBruto - desconto;
    }

    public double calcularSalarioBruto() {
        return valorHora * totalHora;
    }
}
