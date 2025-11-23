package BuilderCaja;

public class Caja {
    private final String tamaño;
    private final double costo;

    public Caja(String tamaño, double costo) {
        this.tamaño = tamaño;
        this.costo = costo;
    }

    @Override
    public String toString() {
        return "tamaño: " + tamaño +
                ", costo: " + costo;
    }

    public String getTamaño() {
        return tamaño;
    }

    public double getCosto() {
        return costo;
    }

}