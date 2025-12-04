package Presentacion.JUnit.Ecepciones;

public class NotaNoValida extends Exception{

    private Double valorError;

    public NotaNoValida(String message, Double valorError) {
        super(message);
        this.valorError = valorError;
    }

    public NotaNoValida(String message) {
        super(message);
    }

    public Double getValorError() {
        return valorError;
    }
}
