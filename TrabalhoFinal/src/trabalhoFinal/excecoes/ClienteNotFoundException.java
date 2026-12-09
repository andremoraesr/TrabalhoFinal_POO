package trabalhoFinal.excecoes;

public class ClienteNotFoundException
        extends CadastroClienteException
{
    public ClienteNotFoundException(String message) {
        super(message);
    }
}
