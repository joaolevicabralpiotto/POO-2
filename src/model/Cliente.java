// João Levi Cabral Piotto - a2706997

package model;

public class Cliente extends Pessoa{
    private String enderecoEntrega;
    private int idCliente;

    public Cliente() {
        this.enderecoEntrega = "";
        this.idCliente = 0;
    }

    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }

    public void setEnderecoEntrega(String enderecoEntrega) {
        this.enderecoEntrega = enderecoEntrega;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

}
