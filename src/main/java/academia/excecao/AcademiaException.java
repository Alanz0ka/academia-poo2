package academia.excecao;

public class AcademiaException extends Exception {

    public AcademiaException(String mensagem) {
        super(mensagem);
    }

    public AcademiaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
