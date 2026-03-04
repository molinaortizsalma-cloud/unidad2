import java.time.LocalDate;

public class loteProduccion {
    private String numeroLote;
    private int numeroPiezas;
    private LocalDate fechaFabricacion;
    private Prenda prenda;

    public loteProduccion(String numeroLote, Prenda prenda, LocalDate fechaFabricacion, int numeroPiezas) {
        this.numeroLote = numeroLote;
        this.prenda = prenda;
        this.fechaFabricacion = fechaFabricacion;
        this.numeroPiezas = numeroPiezas;
    }

    public double calcularCostoLote() {
        return numeroPiezas * prenda.getCostoProduccion();
    }

    public double calcularMontoRecuperacionLote() {
        return numeroPiezas * (prenda.getCostoProduccion() * 1.05);

    }
    @Override
    public String toString() {
        return "loteProduccion{" +
                "numeroLote='" + numeroLote + '\'' +
                ", numeroPiezas=" + numeroPiezas +
                ", fechaFabricacion=" + fechaFabricacion +
                ", prenda=" + prenda +
                '}';
    }

}

