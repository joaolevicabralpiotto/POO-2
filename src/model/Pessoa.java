// João Levi Cabral Piotto - a2706997

package model;

public abstract class Pessoa {
    private String nome;
    private String cpf;
    private String email;
    private String telefone;

    public Pessoa() {
        this.nome = "";
        this.cpf = "";
        this.email = "";
        this.telefone = "";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}
