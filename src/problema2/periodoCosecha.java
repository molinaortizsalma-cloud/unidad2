package problema2;

public class periodoCosecha {
    public class PeriodoCosecha {

        private String nombrePeriodo;
        private double toneladasPorHectarea;

        public PeriodoCosecha(String nombrePeriodo, double toneladasPorHectarea) {
            this.nombrePeriodo = nombrePeriodo;
            this.toneladasPorHectarea = toneladasPorHectarea;
        }

        public double getToneladasPorHectarea() {
            return toneladasPorHectarea;
        }

        public String getNombrePeriodo() {
            return nombrePeriodo;
        }
    }
}
