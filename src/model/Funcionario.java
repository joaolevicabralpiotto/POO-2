// João Levi Cabral Piotto - a2706997

package model;

public class Funcionario extends Pessoa{
    private String cargo;
    private double salario;
    private int idFuncionario;

    public Funcionario() {
        this.cargo = "";
        this.salario = 0;
        this.idFuncionario = 0;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }


}
