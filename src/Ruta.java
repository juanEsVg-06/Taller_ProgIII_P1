import exceptions.EspacioSuficienteException;

public class Ruta {
    private String destino;
    private double precio;
    private int capacidad_max;
    private int boletos_vendidos;

    // Simplificamos el constructor
    public Ruta(String destino, double precio) {
        this.destino = destino;
        this.precio = precio;
        this.capacidad_max = 20; // Siempre inicia en 20
        this.boletos_vendidos = 0; // Siempre inicia en 0
    }

    //Retorna la diferencia matemática
    public int disponibles() {
        return this.capacidad_max - this.boletos_vendidos;
    }

    //Verifica si hay espacio suficiente antes de sumar
    public void venta(int cantidad) {
        if ((this.boletos_vendidos + cantidad) <= this.capacidad_max) {
            this.boletos_vendidos += cantidad;
        } else {
            //Excepcion por exceso de asientos libres
            throw new EspacioSuficienteException("No hay suficientes asientos disponibles");
        }
    }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCapacidad_max() { return capacidad_max; }
    public int getBoletos_vendidos() { return boletos_vendidos; }
}