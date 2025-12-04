// João Levi Cabral Piotto - a2706997

package view;

import java.util.List;
import java.util.Scanner;
import model.*;
import java.lang.reflect.Field;


public class LivrariaView {


    private Scanner scanner = new Scanner(System.in);

    public int exibirMenuPrincipal() {
        System.out.println("\n\n---- MENU PRINCIPAL ----\n");
        System.out.println("1 - Cadastrar Produto");
        System.out.println("2 - Cadastrar Cliente");
        System.out.println("3 - Cadastrar Funcionário");
        System.out.println("4 - Listar Produtos");
        System.out.println("5 - Realizar Venda");
        System.out.println("6 - Listar Transações");
        System.out.println("0 - Sair do Sistema");


        return lerInt("\nEscolha uma Opção: ");
    }

    public void exibirMensagem(String msg) {
        System.out.println(msg);
    }


    public void exibirMensagem(String titulo, String detalhe) {    //Sobrecarga
        System.out.println("\n--- !!! ATENÇÃO: " + titulo + " !!! ---");
        System.out.println(detalhe);
        System.out.println("----------------------------------------");
    }

    public void exibirListaDosProdutos(List<Produtos> produtos) {
        System.out.println("\n---- CATÁLOGO DE PRODUTOS ----");
        if (produtos.isEmpty()) {
            System.out.println("NENHUM PRODUTO FOI CADASTRADO.");
            return;
        }

        for (Produtos p : produtos) {
            System.out.println("---------------------------------");

            System.out.println("ID: " + p.getIdProdutos());
            System.out.println("TITULO: " + p.getTitulo());
            System.out.println("PRECO: R$ " + String.format("%.2f", p.getPreco()));
            System.out.println("ESTOQUE: " + p.getEstoque() + " UN.");
            System.out.println("PAGINAS: " + p.getNumPaginas());

            if (p instanceof Livro) {
                Livro l = (Livro) p;
                System.out.println("AUTOR: " + l.getAutor());
                System.out.println("EDITORA: " + l.getEditora());

            } else if (p instanceof Hq) {
                Hq h = (Hq) p;
                System.out.println("ILUSTRADOR: " + h.getIlustrador());
                System.out.println("VOLUME: " + h.getVolume());

            } else if (p instanceof Revista) {
                Revista r = (Revista) p;
                System.out.println("EDITORA: " + r.getEditora());
                System.out.println("EDICAO: " + r.getEdicao());
                System.out.println("MES: " + r.getMesPublicacao());
            }
        }
        System.out.println("---------------------------------");
    }

    public int obterTipoDoProduto() {
        System.out.println("\nQUAL TIPO DE PRODUTO VOCE DESEJA CADASTRAR?");
        System.out.println("1 - LIVRO");
        System.out.println("2 - HQ");
        System.out.println("3 - REVISTA");
        return lerInt("Opção: ");
    }

    public Livro obterDadosDoLivro() {
        System.out.println("\n--- CADASTRO DE LIVRO ---");
        Livro livro = new Livro();
        preencherDadosProduto(livro);
        livro.setAutor(lerString("AUTOR (String): "));
        livro.setEditora(lerString("EDITORA (String): "));
        return livro;
    }

    public Hq obterDadosDaHQ() {
        System.out.println("\n--- CADASTRO DE HQ ---");
        Hq hq = new Hq();
        preencherDadosProduto(hq);
        hq.setIlustrador(lerString("ILUSTRADOR (String): "));
        hq.setVolume(lerInt("VOLUME (INT): "));
        return hq;
    }

    public Revista obterDadosDaRevista() {
        System.out.println("\n--- CADASTRO DE REVISTA ---");
        Revista revista = new Revista();
        preencherDadosProduto(revista);
        revista.setEditora(lerString("EDITORA (String): "));
        revista.setEdicao(lerInt("EDICAO (INT): "));
        revista.setMesPublicacao(lerString("MES DE PUBLICACAO (ex: Janeiro/2025): "));
        return revista;
    }

    public Cliente obterDadosDoCliente() {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        Cliente cliente = new Cliente();

        cliente.setIdCliente(lerInt("ID CLIENTE (Int): "));

        preencherDadosPessoa(cliente);
        cliente.setEnderecoEntrega(lerString("ENDERECO DE ENTREGA (String): "));
        return cliente;
    }

    public Funcionario obterDadosDoFuncionario() {
        System.out.println("\n--- CADASTRO DE FUNCIONÁRIO ---");
        Funcionario funcionario = new Funcionario();

        funcionario.setIdFuncionario(lerInt("ID FUNCIONARIO (Int): "));

        preencherDadosPessoa(funcionario);
        funcionario.setCargo(lerString("CARGO (String): "));
        funcionario.setSalario(lerDouble("SALARIO (R$)/(double): "));
        return funcionario;
    }


    public int obterIdDoProdutoParaVenda() {
        return lerInt("DIGITE O ID DO PRODUTO A SER VENDIDO (int): ");
    }


    public int obterQuantidadeParaAsVendas() {
        return lerInt("DIGITE A QUANTIDADE (int): ");
    }

    public boolean confirmarUmNovoItem() {
        String resposta = lerString("DESEJA ADICIONAR ITEM? (S/N): ");
        return resposta.equalsIgnoreCase("S");
    }

    public void exibirAsTransacoes(List<Transacao> transacoes) {
        System.out.println("\n---- HISTÓRICO DE TRANSAÇÕES ----");
        if (transacoes.isEmpty()) {
            System.out.println("NENHUMA TRANSACAO REGISTRADA.");
            return;
        }
        for (Transacao t : transacoes) {
            System.out.println("---------------------------------");
            System.out.println("ID TRANSACAO: " + t.getIdTransacao());
            System.out.println("DATA: " + t.getData());
            System.out.println("CLIENTE: " + t.getCliente().getNome());
            System.out.println("FUNCIONARIO: " + t.getFuncionario().getNome());
            System.out.println("ITENS:");
            for (ItemVenda item : t.getItens()) {
                System.out.printf("  - %s (%d un.) - SUBTOTAl: R$%.2f\n",
                        item.getProduto().getTitulo(),
                        item.getQuantidade(),
                        item.getSubtotal());
            }
            System.out.printf("VALOR TOTAL: R$%.2f\n", t.getValorTotal());
        }
        System.out.println("-----------------------------------");
    }


    private String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int lerInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (java.util.InputMismatchException e) {

                System.out.println("ERRO: ENTRADA INVALIDA! POR FAVOR, DIGITE APENAS NUMEROS INTEIROS.");
                scanner.nextLine();
            }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (java.util.InputMismatchException e) {

                System.out.println("ERRO: VALOR INVALIDO! DIGITE UM NUMERO DECIMAL (USE VIRGULA OU PONTO CONFORME SEU SISTEMA).");
                scanner.nextLine();
            }
        }
    }

    private void preencherDadosProduto(Produtos p) {
        p.setTitulo(lerString("TITULO (String): "));
        p.setIdProdutos(lerInt("ID PRODUTO (Int): "));
        p.setPreco(lerDouble("PRECO (R$)/double): "));
        p.setEstoque(lerInt("ESTOQUE INICIAL (Int): "));
        p.setNumPaginas(lerInt("NUMERO DE PAGINAS (Int): "));
    }

    private void preencherDadosPessoa(Pessoa p) {
        p.setNome(lerString("NOME (String): "));
        p.setCpf(lerString("CPF (String): "));
        p.setEmail(lerString("EMAIL (String): "));
        p.setTelefone(lerString("TELEFONE (String): "));
    }




    public void exibirListaClientes(List<Cliente> clientes) {
        System.out.println("\n---- SELECIONE O CLIENTE ----");
        for (Cliente c : clientes) {
            System.out.println("ID: " + c.getIdCliente() + " | NOME: " + c.getNome() + " | CPF: " + c.getCpf());
        }
    }

    public int obterIdClienteParaVenda() {
        return lerInt("DIGITE O ID DO CLIENTE: ");
    }

    public void exibirListaFuncionarios(List<Funcionario> funcionarios) {
        System.out.println("\n---- SELECIONE O FUNCIONARIO ----");
        for (Funcionario f : funcionarios) {
            System.out.println("ID: " + f.getIdFuncionario() + " | NOME: " + f.getNome() + " | CARGO: " + f.getCargo());
        }
    }

    public int obterIdFuncionarioParaVenda() {
        return lerInt("DIGITE O ID DO FUNCIONARIO: ");
    }

}