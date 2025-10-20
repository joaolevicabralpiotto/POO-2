// João Levi Cabral Piotto - a2706997

package exception;

public class EstoqueInsuficienteException extends Exception {

    private String tituloProduto;
    private int estoqueDisponivel;

    public EstoqueInsuficienteException(String tituloProduto, int estoqueDisponivel) {
        super();
        this.tituloProduto = tituloProduto;
        this.estoqueDisponivel = estoqueDisponivel;
    }

    public String getTituloProduto() {
        return tituloProduto;
    }

    public int getEstoqueDisponivel() {
        return estoqueDisponivel;
    }
}