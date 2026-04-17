// Agrega Comparable para usar PriorityQueue
public class Venta implements Comparable<Venta> {
    private String cedula;
    private String nombre;
    private Ruta ruta;
    private int cant_boletos;

    public Venta(String cedula, String nombre, Ruta ruta, int cant_boletos) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.ruta = ruta;
        this.cant_boletos = cant_boletos;
    }

    //Getters y setters
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Ruta getRuta() {
        return ruta;
    }
    public void setRuta(Ruta ruta) {
        this.ruta = ruta;
    }
    public int getCant_boletos() {
        return cant_boletos;
    }
    public void setCant_boletos(int cant_boletos) {
        this.cant_boletos = cant_boletos;
    }
    public double calcular_total_pagado() {
        return this.cant_boletos * this.ruta.getPrecio();
    }

    // Uso de PriorityQueue - Ventas Mayores o Menores
    @Override
    public int compareTo(Venta otraVenta) {
        // Orden descendente
        return Double.compare(otraVenta.calcular_total_pagado(), this.calcular_total_pagado());
    }
}