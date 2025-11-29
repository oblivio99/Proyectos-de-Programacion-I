public class INVENTARIO {
    private PRODUCTO[] listaProductos;
    private int numeroProductos;

    // Constructor para el inventario
    public INVENTARIO() {
        listaProductos = new PRODUCTO[5];
        numeroProductos = 0;
    }

    // Método para duplicar el tamaño del arreglo cada vez que llegue a su capacidad máxima
    public void anadirProducto(PRODUCTO p) {
        if (numeroProductos == listaProductos.length) { // antes de añadir un objeto, se verfica es el número de objetos almacenados en él es igual al tamaño del arreglo
            PRODUCTO[] nuevaLista = new PRODUCTO[listaProductos.length * 2]; // si lo es, se crea un nuevo arreglo el doble de grande
            for (int i = 0; i < numeroProductos; i++) {
                nuevaLista[i] = listaProductos[i]; // se copian los objetos al arreglo más grande
            }
            listaProductos = nuevaLista;
        }

        // Recorre el arreglo hasta que encuentre la posición correcta (valor final de i)
        int i = 0;
        while (i < numeroProductos && listaProductos[i].precioTotal() > p.precioTotal()) {
            i++;
        }

        // Recorre el arreglo de derecha a izquierda, moviendo todos los objetos un espacio hacia la derecha hasta encontrase con i
        for (int j = numeroProductos; j > i; j--) {
            listaProductos[j] = listaProductos[j - 1];
        }

        listaProductos[i] = p; // asigna la posición i a p
        numeroProductos++;
    }

    // Método para mostrar la lista de productos
    public void mostrarLista() {
        if (numeroProductos == 0) {
            System.out.println("No hay productos en stock.");
            return; // si no hay productos, el método termina inmediatamente
        }

        for (int i = 0; i < numeroProductos; i++) {
            PRODUCTO p = listaProductos[i]; // pongo una vez PRODUCTO p para evitar escribir listProductos[i].valorNombre() cada vez...
            System.out.println(
                p.getNombre().toUpperCase()+
                " | Cantidad: "+p.getCantidad()+
                " | Precio por unidad: "+p.getPrecio()+
                " | Valor total: "+p.precioTotal()
            );
        }
    }

    // Método para "borrar" productos. Al encontrar un objeto cuyo nombre coincida con nombreBorrar, copia una posición a la izquierda todos los objetos siguientes
    public void eliminarProducto(String nombreBorrar) {
        boolean existe = false;

        for (int i = 0; i < numeroProductos; i++) {
            if (listaProductos[i].getNombre().equalsIgnoreCase(nombreBorrar)) {
                existe = true;
                for (int j = i; j < numeroProductos - 1; j++) {
                    listaProductos[j] = listaProductos[j + 1];
                }
                listaProductos[numeroProductos - 1] = null; // El último objetivo queda temporalmente duplicado, así que aquí se elimina
                numeroProductos = numeroProductos - 1;
                System.out.println("Eliminado.");
                break;
            }
        }
        if (existe == false) {
            System.out.println("No existe ningún producto con ese nombre.");
        }
    }
}
