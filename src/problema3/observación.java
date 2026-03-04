package problema3;


    public class observación {

        private double latitud;
        private double longitud;
        private String periodo;

        public observación(double latitud, double longitud, String periodo) {
            this.latitud = latitud;
            this.longitud = longitud;
            this.periodo = periodo;
        }

        public double getLatitud() {
            return latitud;
        }

        public double getLongitud() {
            return longitud;
        }
    }

