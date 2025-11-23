package BuilderCaja;

public class CajaBuilder {

    private String tamaño;
    private double costo;

    public CajaBuilder pequeña() {
        this.tamaño = "PEQUEÑA";
        this.costo = 5000;
        return this;
    }

    public CajaBuilder mediana() {
        this.tamaño = "MEDIANA";
        this.costo = 10000;
        return this;
    }

    public CajaBuilder grande() {
        this.tamaño = "GRANDE";
        this.costo = 15000;
        return this;
    }

    public Caja build() {
        return new Caja(tamaño, costo);
    }
}
