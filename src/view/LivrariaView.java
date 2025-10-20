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
        System.out.print("\nEscolha uma Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public void exibirMensagem(String msg) {
        System.out.println(msg);
    }

    //Sobrecarga
    public void exibirMensagem(String titulo, String detalhe) {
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
            System.out.println(p.obterDetalhes());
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
        preencherDadosPessoa(cliente);
        cliente.setEnderecoEntrega(lerString("ENDERECO DE ENTREGA (String): "));
        return cliente;
    }

    public Funcionario obterDadosDoFuncionario() {
        System.out.println("\n--- CADASTRO DE FUNCIONÁRIO ---");
        Funcionario funcionario = new Funcionario();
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


    //reflexividade
    public void exibirDetalhesDoObjeto(Object obj) {
        System.out.println("\n-- REFLEXIVIDADE! Detalhes de " + obj.getClass().getSimpleName() + " - ");

        for (Field atributo : obj.getClass().getDeclaredFields()) {
            try {

                atributo.setAccessible(true);

                String nome = atributo.getName();
                Object valor = atributo.get(obj);

                System.out.println(nome + ": " + valor);

            } catch (IllegalAccessException e) {
                System.out.println("NAO FOI POSSIVEL ACESSAR O ATRIBUTO " + atributo.getName());
            }
        }
        System.out.println("---------------------------------------------");
    }

    private String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int lerInt(String prompt) {
        System.out.print(prompt);
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private double lerDouble(String prompt) {
        System.out.print(prompt);
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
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
}