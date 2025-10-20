// João Levi Cabral Piotto - a2706997

package exception;

public class ProdutoNaoEncontradoException extends Exception {


    private final Object identificadorBuscado;

    public ProdutoNaoEncontradoException(Object identificadorBuscado) {
        super();
        this.identificadorBuscado = identificadorBuscado;
    }

    public Object getIdentificadorBuscado() {
        return identificadorBuscado;
    }
}