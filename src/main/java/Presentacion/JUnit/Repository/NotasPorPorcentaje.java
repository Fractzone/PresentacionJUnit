package Presentacion.JUnit.Repository;

public class NotasPorPorcentaje {
    private String nombreEstudainte;
    private Double aprovechamiento1;
    private Double interciclo;
    private Double aprovechamiento2;

    public NotasPorPorcentaje(String nombreEstudainte, Double aprovechamiento1, Double interciclo, Double aprovechamiento2) {
        this.nombreEstudainte = nombreEstudainte;
        this.aprovechamiento1 = aprovechamiento1;
        this.interciclo = interciclo;
        this.aprovechamiento2 = aprovechamiento2;
    }

    public String getNombreEstudainte() {
        return nombreEstudainte;
    }

    public void setNombreEstudainte(String nombreEstudainte) {
        this.nombreEstudainte = nombreEstudainte;
    }

    public Double getAprovechamiento1() {
        return aprovechamiento1;
    }

    public void setAprovechamiento1(Double aprovechamiento1) {
        this.aprovechamiento1 = aprovechamiento1;
    }

    public Double getInterciclo() {
        return interciclo;
    }

    public void setInterciclo(Double interciclo) {
        this.interciclo = interciclo;
    }

    public Double getAprovechamiento2() {
        return aprovechamiento2;
    }

    public void setAprovechamiento2(Double aprovechamiento2) {
        this.aprovechamiento2 = aprovechamiento2;
    }
}
