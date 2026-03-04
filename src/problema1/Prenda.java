public abstract class Prenda {
    private String modelo;
    private String tela;
    private String genero;
    private String temporada;
    private float costoProduccion;

    public Prenda(String modelo, String tela, String temporada, String genero, float costoProduccion) {
        this.modelo = modelo;
        this.tela = tela;
        this.temporada = temporada;
        this.genero = genero;
        this.costoProduccion = costoProduccion;
    }

    public float precioventa() {
        return (float) (costoProduccion * 1.15);

    }

    public float getCostoProduccion() {
        return costoProduccion;
    }

    public String getModelo() {
        return modelo;

    }
    public String getTela() {
        return tela;
    }

    public String getGenero() {
        return genero;
    }

    public String getTemporada() {
        return temporada;
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "modelo='" + modelo + '\'' +
                ", tela='" + tela + '\'' +
                ", genero='" + genero + '\'' +
                ", temporada='" + temporada + '\'' +
                ", costoProduccion=" + costoProduccion +
                '}';
    }
}









