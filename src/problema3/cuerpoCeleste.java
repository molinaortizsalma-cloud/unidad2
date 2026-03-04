package problema3;

public class cuerpoCeleste {
    private String nombre;
    private String composicion;
    private double distanciaTierra;

    public cuerpoCeleste(String nombre, String composicion, double distanciaTierra) {
        this.nombre = nombre;
        this.composicion = composicion;
        this.distanciaTierra = distanciaTierra;
    }

    public double calcularDesplazamiento(observación o1, observación o2) {

        double diferenciaLat = o2.getLatitud() - o1.getLatitud();
        double diferenciaLong = o2.getLongitud() - o1.getLongitud();

        return Math.sqrt(Math.pow(diferenciaLat, 2) + Math.pow(diferenciaLong, 2));
    }
}

