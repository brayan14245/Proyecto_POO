package paqueteria;

public class PaqueteDefault extends Paquete {

    public PaqueteDefault(String id, String destino, double peso) {
        super(id, destino, peso);
    }

    @Override
    public double calcularCosto() {
        return calcularCostoPeso();
    }

    @Override
    public String toString() {
        return super.toString() + " [DEFAULT]";
    }
}