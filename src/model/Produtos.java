// João Levi Cabral Piotto - a2706997

package model;

import exception.EstoqueInsuficienteException;

public abstract class Produtos implements Detalhavel{
    private String titulo;
    private int numPaginas;
    private int idProdutos;
    private double preco;
    private int estoque;

    public Produtos() {
        this.titulo = "";
        this.numPaginas = 0;
        this.idProdutos = 0;
        this.preco = 0;
        this.estoque = 0;
    }

    public void atualizarEstoque(int quantidadeVendida) throws EstoqueInsuficienteException {
        if (quantidadeVendida > this.estoque) {
            throw new EstoqueInsuficienteException(this.titulo, this.estoque);
        }
        this.estoque -= quantidadeVendida;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public int getIdProdutos() {
        return idProdutos;
    }

    public void setIdProdutos(int idProdutos) {
        this.idProdutos = idProdutos;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    //sobrescrita
    public String obterDetalhes() {
        return "ID: " + this.idProdutos +
                "\nTITULO (String): " + this.titulo +
                "\nPRECO (Double): R$ " + String.format("%.2f", this.preco) +
                "\nESTOQUE (Int): " + this.estoque + " UN.";
    }

}
