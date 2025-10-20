// João Levi Cabral Piotto - a2706997

package model;

public class Livro extends Produtos{
    private String autor;
    private String editora;

    public Livro() {
        this.autor = "";
        this.editora = "";
    }

    //sobrescrita
    public String obterDetalhes() {
        String detalhesComuns = super.obterDetalhes();
        return detalhesComuns +
                "\nAUTOR (String): " + this.autor +
                "\nEDITORA (String): " + this.editora;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }
}
