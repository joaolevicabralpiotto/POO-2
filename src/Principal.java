import control.LivrariaControl;

public class Principal {

    public static void main(String[] args) {
        LivrariaControl control = new LivrariaControl();
        boolean rodando = true;

        while (rodando) {


            int opcao = control.getView().exibirMenuPrincipal(); //Reflexividade

            switch (opcao) {
                case 1:
                    control.processarCadastroProduto();
                    break;
                case 2:
                    control.processarCadastroCliente();
                    break;
                case 3:
                    control.processarCadastroFuncionario();
                    break;
                case 4:
                    control.processarListagemProdutos();
                    break;
                case 5:
                    control.processarVenda();
                    break;
                case 6:
                    control.processarListagemTransacoes();
                    break;
                case 0:
                    rodando = false;
                    control.getView().exibirMensagem("SAINDO DO SISTEMA");  //Reflexividade
                    break;
                default:
                    control.getView().exibirMensagem("OPCAO INVALIDA!. TENTE NOVAMENTE...");  //Reflexividade
            }
        }
    }
}