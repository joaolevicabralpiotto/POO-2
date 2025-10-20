// João Levi Cabral Piotto - a2706997

package model;

import java.util.ArrayList;
import java.util.List;

public class Transacao {
    private int idTransacao;
    private String data;
    private double valorTotal;
    private Cliente cliente;
    private Funcionario funcionario;
    private List<ItemVenda> itens;

    public Transacao() {
        this.idTransacao = 0;
        this.data = "";
        this.valorTotal = 0;
        this.cliente = null;
        this.funcionario = null;
        this.itens = new ArrayList<>();
    }

    public void calcularTotal() {
        double total = 0.0;
        for (ItemVenda item : this.itens) {
            total += item.getSubtotal();
        }
        this.valorTotal = total;
    }

    public void adicionarItem(ItemVenda item) {
        this.itens.add(item);
    }

    public int getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(int idTransacao) {
        this.idTransacao = idTransacao;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public List<ItemVenda> getItens() {
        return itens;
    }


}
