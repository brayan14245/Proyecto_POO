package paqueteria;

import BuilderCaja.Caja;
import java.util.ArrayList;

public abstract class Paquete {
    private String id;
    private String destino;
    private double peso;
    private EstadoPaquete estado;
    private final ArrayList<EstadoPaquete> historialEstados;
    private Caja caja;
    private final ArrayList<Productos> productos;

    public Paquete(String id, String destino, double peso) {
        this.id = id;
        this.destino = destino;
        this.peso = peso;
        this.estado = EstadoPaquete.RECIBIDO;
        this.historialEstados = new ArrayList<>();
        historialEstados.add(estado);
        this.productos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public EstadoPaquete getEstado() {
        return estado;
    }

    public ArrayList<EstadoPaquete> getHistorialEstados() {
        return historialEstados;
    }

    public Caja getCaja() {
        return caja;
    }

    public ArrayList<Productos> getProductos() {
        return productos;
    }

    public void setCaja(Caja caja) {
        this.caja = caja;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double calcularCostoPeso() {
        double costoPorKg = 500;
        return peso * costoPorKg;
    }

    public double calcularValorProductos() {
        double total = 0;
        for (Productos p : productos) {
            total += p.getSubtotalProductos();
        }
        return total;
    }

    public double calcularCostoTotal() {
        double costoCaja = (caja != null) ? caja.getCosto() : 0;
        return calcularCostoPeso() + calcularValorProductos() + costoCaja;
    }

    public void actualizarEstado(EstadoPaquete nuevoEstado) {
        this.estado = nuevoEstado;
        historialEstados.add(nuevoEstado);
    }

    public void agregarProducto(Productos nuevo) {
        productos.add(nuevo);
    }

    public abstract double calcularCosto();

    public double calcularCostoEnvio() {
        double costoCaja = (caja != null) ? caja.getCosto() : 0;
        return calcularCostoPeso() + costoCaja;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Destino: " + destino +
                " | Peso: " + peso + "kg" +
                " | Estado: " + estado +
                " | Caja: " + (caja != null ? caja.toString() : "Sin caja") +
                " | Costo Total: $" + calcularCostoTotal();
    }
}