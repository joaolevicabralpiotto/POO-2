// João Levi Cabral Piotto - a2706997

package control;

import model.*;
import view.LivrariaView;
import exception.*;
import java.util.ArrayList;
import java.util.List;


public class LivrariaControl {

    private LivrariaView view;
    private List<Produtos> catalogo;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;
    private List<Transacao> transacoes;


    public LivrariaControl() {
        this.view = new LivrariaView();
        this.catalogo = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.transacoes = new ArrayList<>();
    }


    public LivrariaView getView() {
        return this.view;
    }

    public void processarCadastroProduto() {
        int tipo = view.obterTipoDoProduto();
        switch (tipo) {
            case 1:
                Livro novoLivro = view.obterDadosDoLivro();
                catalogo.add(novoLivro);
                view.exibirMensagem("LIVRO CADASTRADO COM SUCESSO!");
                break;
            case 2:
                Hq novaHq = view.obterDadosDaHQ();
                catalogo.add(novaHq);
                view.exibirMensagem("HQ CADASTRADA COM SUCESSO!");
                break;
            case 3:
                Revista novaRevista = view.obterDadosDaRevista();
                catalogo.add(novaRevista);
                view.exibirMensagem("REVISTA CADASTRADA COM SUCESSO!");
                break;
            default:
                view.exibirMensagem("OPCAO DE PRODUTO INVALIDO.");
        }
    }


    public void processarCadastroCliente() {
        Cliente novoCliente = view.obterDadosDoCliente();
        clientes.add(novoCliente);
        view.exibirMensagem("CLIENTE CADASTRADO COM SUCESSO!");
    }

    public void processarCadastroFuncionario() {
        Funcionario novoFuncionario = view.obterDadosDoFuncionario();
        funcionarios.add(novoFuncionario);
        view.exibirMensagem("FUNCIONARIO CADASTRADO COM SUCESSO!");
    }


    public void processarListagemProdutos() {
        view.exibirListaDosProdutos(catalogo);
    }


    public void processarListagemTransacoes() {
        view.exibirAsTransacoes(transacoes);
    }


    public void processarVenda() {
        if (catalogo.isEmpty() || clientes.isEmpty() || funcionarios.isEmpty()) {
            view.exibirMensagem("ERRO: É PRECISO TER PELO MENOS 1 FUNCIONARIO, 1 CLIENTE E 1 PRODUTO.");
            return;
        }

        try {
            Transacao novaTransacao = new Transacao();


            view.exibirListaClientes(clientes);
            int idCliente = view.obterIdClienteParaVenda();
            Cliente clienteSelecionado = buscarCliente(idCliente);

            if (clienteSelecionado == null) {
                view.exibirMensagem("CLIENTE NAO ENCONTRADO! VENDA CANCELADA.");
                return;
            }
            novaTransacao.setCliente(clienteSelecionado);


            view.exibirListaFuncionarios(funcionarios);
            int idFuncionario = view.obterIdFuncionarioParaVenda();
            Funcionario funcionarioSelecionado = buscarFuncionario(idFuncionario);

            if (funcionarioSelecionado == null) {
                view.exibirMensagem("FUNCIONARIO NAO ENCONTRADO! VENDA CANCELADA.");
                return;
            }
            novaTransacao.setFuncionario(funcionarioSelecionado);


            boolean continuarAdicionando = true;
            while (continuarAdicionando) {


                view.exibirListaDosProdutos(catalogo);
                int idProduto = view.obterIdDoProdutoParaVenda();
                int quantidade = view.obterQuantidadeParaAsVendas();

                Produtos produtoEscolhido = buscarProduto(idProduto);
                produtoEscolhido.atualizarEstoque(quantidade);

                ItemVenda item = new ItemVenda();
                item.setProduto(produtoEscolhido);
                item.setQuantidade(quantidade);
                novaTransacao.adicionarItem(item);

                view.exibirMensagem("ITEM ADICIONADO COM SUCESSO!");
                continuarAdicionando = view.confirmarUmNovoItem();
            }

            if (!novaTransacao.getItens().isEmpty()) {
                novaTransacao.calcularTotal();
                novaTransacao.setIdTransacao(transacoes.size() + 1);
                transacoes.add(novaTransacao);
                view.exibirMensagem(String.format("VENDA FINALIZADA! VALOR: R$%.2f", novaTransacao.getValorTotal()));
            } else {
                view.exibirMensagem("VENDA CANCELADA, NENHUM ITEM FOI ADICIONADO.");
            }

        } catch (EstoqueInsuficienteException e) {

            view.exibirMensagem("ESTOQUE INSUFICIENTE", "O PRODUTO '" + e.getTituloProduto() + "' POSSUI APENAS " + e.getEstoqueDisponivel() + " UNIDADES.");
        } catch (ProdutoNaoEncontradoException e) {
            view.exibirMensagem("PRODUTO NAO ENCONTRADO", "ID BUSCADO: " + e.getIdentificadorBuscado());
        } catch (Exception e) {
            view.exibirMensagem("ERRO INESPERADO: " + e.getMessage());
            e.printStackTrace();
        }
    }



    public Produtos buscarProduto(int id) throws ProdutoNaoEncontradoException {     //sobrecarga
        for (Produtos p : catalogo) {
            if (p.getIdProdutos() == id) {
                return p;
            }
        }
        throw new ProdutoNaoEncontradoException(id);
    }


    public Produtos buscarProduto(String titulo) throws ProdutoNaoEncontradoException {   //sobrecarga
        for (Produtos p : catalogo) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        throw new ProdutoNaoEncontradoException(titulo);
    }


    private Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getIdCliente() == id) {
                return c;
            }
        }
        return null;
    }

    private Funcionario buscarFuncionario(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getIdFuncionario() == id) {
                return f;
            }
        }
        return null;
    }

}

