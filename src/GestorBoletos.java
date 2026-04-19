import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import exceptions.ValidacionBoletoException;

public class GestorBoletos {

    private Queue<Venta> historialVentas;
    private PriorityQueue<Venta> ventasDestacadas;
    private Ruta[] rutasDisponibles;

    public GestorBoletos() {
        this.historialVentas = new LinkedList<>();
        this.ventasDestacadas = new PriorityQueue<>();

        this.rutasDisponibles = new Ruta[3];
        this.rutasDisponibles[0] = new Ruta("QUITO - GUAYAQUIL", 10.50);
        this.rutasDisponibles[1] = new Ruta("QUITO - CUENCA", 12.75);
        this.rutasDisponibles[2] = new Ruta("QUITO - LOJA", 15.00);
    }

    // Tu método buscador
    private int contarBoletosPrevios(String cedula) {
        int total = 0;
        for (Venta v : historialVentas) {
            if (v.getCedula().equals(cedula)) {
                total += v.getCant_boletos();
            }
        }
        return total;
    }

    public String procesarCompra(String cedula, String nombre, int indiceRuta, int cantidad) throws ValidacionBoletoException {

        if (cantidad < 1 || cantidad > 5) {
            throw new ValidacionBoletoException("Error: La cantidad debe estar entre 1 y 5 boletos.");
        }

        int comprasPrevias = contarBoletosPrevios(cedula);
        if ((comprasPrevias + cantidad) > 5) {
            throw new ValidacionBoletoException("Error: La cédula " + cedula + " ya tiene " + comprasPrevias + " boletos. No puede comprar " + cantidad + " más (Límite 5).");
        }
        Ruta rutaSeleccionada = rutasDisponibles[indiceRuta];
        if (rutaSeleccionada.disponibles() < cantidad) {
            throw new ValidacionBoletoException("Error: Solo quedan " + rutaSeleccionada.disponibles() + " asientos disponibles.");
        }
        rutaSeleccionada.venta(cantidad);

        Venta nuevaVenta = new Venta(cedula, nombre, rutaSeleccionada, cantidad);

        historialVentas.offer(nuevaVenta);
        ventasDestacadas.offer(nuevaVenta);

        return "Ruta: " + rutaSeleccionada.getDestino() +
                " | Boletos: " + cantidad +
                " | Pasajero: " + nombre +
                " | Total: $" + String.format("%.2f", nuevaVenta.calcular_total_pagado()) + "\n";
    }
    public Ruta[] getRutasDisponibles() {
        return rutasDisponibles;
    }

    // Permite acceder al historial de ventas
    public Queue<Venta> getHistorialVentas() {
        return historialVentas;
    }
}