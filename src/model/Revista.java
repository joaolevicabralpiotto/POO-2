// João Levi Cabral Piotto - a2706997

package model;

public class Revista extends Produtos{
    private String editora;
    private int edicao;
    private String mesPublicacao;

    public Revista() {
        this.editora = "";
        this.edicao = 0;
        this.mesPublicacao = "";
    }

    //sobrescrita
    public String obterDetalhes() {
        String detalhesComuns = super.obterDetalhes();
        return detalhesComuns +
                "\nEDITORA: " + this.editora +
                "\nEDICAO: " + this.edicao;
    }

    public String getEditora() {

        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public String getMesPublicacao() {
        return mesPublicacao;
    }

    public void setMesPublicacao(String mesPublicacao) {
        this.mesPublicacao = mesPublicacao;
    }

}
