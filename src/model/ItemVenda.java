// João Levi Cabral Piotto - a2706997

package model;

public class ItemVenda {
    private int quantidade;
    private Produtos produto;

    public ItemVenda() {
        this.quantidade = 0;
        this.produto = null;
    }

    public double getSubtotal() {
        if (produto != null) {
            return produto.getPreco() * this.quantidade;
        }
        return 0.0;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produtos getProduto() {
        return produto;
    }

    public void setProduto(Produtos produto) {
        this.produto = produto;
    }
}
