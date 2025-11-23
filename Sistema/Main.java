package Sistema;

import BuilderCaja.CajaBuilder;
import Inventario.Inventario;
import java.util.Scanner;
import paqueteria.*;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            Inventario inventario = new Inventario();
            CajaBuilder builder = new CajaBuilder();

            int opcion;
            do {
                System.out.println("\n===== SISTEMA DE PAQUETERÍA =====");
                System.out.println("1. Registrar paquete");
                System.out.println("2. Listar paquetes");
                System.out.println("3. Actualizar estado de un paquete");
                System.out.println("4. Ver seguimiento de un paquete");
                System.out.println("5. Agregar producto a un paquete");
                System.out.println("6. Listado de productos");
                System.out.println("7. Salir del sistema");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1: {
                        System.out.println("\n--- Registrar Paquete ---");
                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Destino: ");
                        String destino = sc.nextLine();

                        System.out.print("Peso (kg): ");
                        double peso = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Seleccione tipo de paquete (1=Express, 2=Default): ");
                        int tipo = sc.nextInt();
                        sc.nextLine();

                        Paquete paquete = (tipo == 1)
                                ? new PaqueteExpress(id, destino, peso)
                                : new PaqueteDefault(id, destino, peso);

                        System.out.println("Seleccione tamaño de caja:");
                        System.out.println("1. Pequeña ($5000)");
                        System.out.println("2. Mediana ($10000)");
                        System.out.println("3. Grande ($15000)");
                        System.out.println("4. Sin caja");
                        System.out.print("Opción: ");
                        int cajaOp = sc.nextInt();
                        sc.nextLine();

                        switch (cajaOp) {
                            case 1:
                                paquete.setCaja(builder.pequeña().build());
                            case 2:
                                paquete.setCaja(builder.mediana().build());
                            case 3:
                                paquete.setCaja(builder.grande().build());
                            case 4:
                                paquete.setCaja(null);
                        }

                        inventario.agregarPaquete(paquete);
                        System.out.println("Paquete registrado correctamente.");

                        System.out.println("Costo total del envio: $" + paquete.calcularCostoTotal());
                    }

                    case 2:
                        inventario.listarPaquetes();

                    case 3: {
                        System.out.println("\n--- Actualizar Estado ---");
                        System.out.print("Ingrese ID del paquete: ");
                        String idEstado = sc.nextLine();

                        Paquete pEstado = inventario.buscarPaquete(idEstado);

                        if (pEstado == null) {
                            System.out.println("Paquete no encontrado.");
                            break;
                        }

                        System.out.println("Estados disponibles:");
                        System.out.println("1. RECIBIDO");
                        System.out.println("2. EN BODEGA");
                        System.out.println("3. EN REPARTO");
                        System.out.println("4. ENTREGADO");
                        System.out.println("5. DEVUELTO");
                        System.out.println("6. CANCELADO");

                        System.out.print("Seleccione nuevo estado: ");
                        int est = sc.nextInt();
                        sc.nextLine();

                        EstadoPaquete nuevoEstado = EstadoPaquete.values()[est - 1];
                        pEstado.actualizarEstado(nuevoEstado);

                        System.out.println("Estado actualizado correctamente.");
                    }

                    case 4: {
                        System.out.println("\n--- Seguimiento ---");
                        System.out.print("Ingrese ID del paquete: ");
                        String idSeg = sc.nextLine();

                        Paquete pSeg = inventario.buscarPaquete(idSeg);

                        if (pSeg == null) {
                            System.out.println("Paquete no encontrado.");
                        } else {
                            System.out.println("Historial de estados:");
                            for (EstadoPaquete e : pSeg.getHistorialEstados()) {
                                System.out.println("- " + e);
                            }
                        }
                    }

                    case 5: {
                        System.out.println("\n--- Agregar Producto ---");
                        System.out.print("ID del paquete: ");
                        String idProd = sc.nextLine();

                        Paquete packProd = inventario.buscarPaquete(idProd);

                        if (packProd == null) {
                            System.out.println("Paquete no encontrado.");
                        } else {
                            System.out.print("Nombre del producto: ");
                            String nombreP = sc.nextLine();

                            System.out.print("Cantidad: ");
                            int cantidad = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Precio unitario: ");
                            double precioU = sc.nextDouble();
                            sc.nextLine();

                            Productos nuevo = new Productos(nombreP, cantidad, precioU);
                            packProd.agregarProducto(nuevo);

                            System.out.println("Producto agregado correctamente.");
                        }
                    }

                    case 6: {
                        System.out.println("\n--- Listado de Productos ---");
                        System.out.print("ID del paquete: ");
                        String idList = sc.nextLine();

                        Paquete packList = inventario.buscarPaquete(idList);

                        if (packList == null) {
                            System.out.println("Paquete no encontrado.");
                            break;
                        }

                        if (packList.getProductos().isEmpty()) {
                            System.out.println("El paquete no tiene productos.");
                        } else {
                            System.out.println("Productos del paquete " + idList + ":");
                            System.out.println(packList.getProductos());
                            System.out.println("TOTAL productos: $" + packList.calcularValorProductos());
                            System.out.println("Costo total del envio: $" + packList.calcularCostoEnvio());
                        }
                    }

                    case 7: {
                        System.out.println("Saliendo del sistema, Gracias");
                    }
                }
            } while (opcion != 7);
        }
    }
}