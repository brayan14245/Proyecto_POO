package paqueteria;

public class PaqueteExpress extends Paquete {
    private static final double RECARGO_EXPRESS = 0.3;

    public PaqueteExpress(String id, String destino, double peso) {
        super(id, destino, peso);
    }

    @Override
    public double calcularCosto() {
        return calcularCostoPeso() * (1 + RECARGO_EXPRESS);
    }

    @Override
    public String toString() {
        return super.toString() + "[EXPRESS]";
    }
}
