package Inventario;

import java.util.ArrayList;
import java.util.List;
import paqueteria.Paquete;

public class Inventario {

    private List<Paquete> paquetes = new ArrayList<>();

    public void agregarPaquete(Paquete p) {
        paquetes.add(p);
    }

    public void listarPaquetes() {
        if (paquetes.isEmpty()) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        for (Paquete p : paquetes) {
            System.out.println(p);
        }
    }

    public Paquete buscarPaquete(String id) {
        for (Paquete p : paquetes) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public List<Paquete> getPaquetes() {
        return paquetes;
    }

    public void setPaquetes(List<Paquete> paquetes) {
        this.paquetes = paquetes;
    }
}
