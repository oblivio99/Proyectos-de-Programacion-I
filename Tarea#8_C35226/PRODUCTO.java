public class PRODUCTO {
    private String nombre;
    private int cantidad;
    private double precio;

    // Constructor para productos
    public PRODUCTO(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public double precioTotal() {
        return cantidad * precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }
}
