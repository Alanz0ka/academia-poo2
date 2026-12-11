package academia.modelo;

public interface Cobravel {

    double calcularMensalidade();

    default String resumoCobranca() {
        return String.format("R$ %.2f", calcularMensalidade());
    }
}
