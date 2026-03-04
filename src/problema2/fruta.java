package problema2;

    import java.util.ArrayList;

    public class fruta {

        private String nombre;
        private double hectareas;
        private double costoProduccionTonelada;
        private double precioVentaTonelada;
        private ArrayList<periodoCosecha> periodos;

        public fruta(String nombre, double hectareas, double costoProduccionTonelada, double precioVentaTonelada) {
            this.nombre = nombre;
            this.hectareas = hectareas;
            this.costoProduccionTonelada = costoProduccionTonelada;
            this.precioVentaTonelada = precioVentaTonelada;
            this.periodos = new ArrayList<>();
        }

        public void agregarPeriodo(periodoCosecha periodo) {
            periodos.add(periodo);
        }

        public void eliminarPeriodo(String nombrePeriodo) {
            periodos.removeIf(p -> p.getnombrePeriodo().equals(nombrePeriodo));
        }

        public double calcularCostoTotalPeriodo(periodoCosecha periodo) {
            return hectareas * periodo.gettoneladasPorHectarea() * costoProduccionTonelada;
        }

        public double calcularGananciaPeriodo(periodoCosecha periodo) {
            double ingreso = hectareas * periodo.gettoneladasPorHectarea() * precioVentaTonelada;
            double costo = calcularCostoTotalPeriodo(periodo);
            return ingreso - costo;
        }
    }
}
