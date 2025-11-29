import java.util.Scanner;

public class MAIN {
    public static void main (String[] args) {
        INVENTARIO inventario = new INVENTARIO(); // Objeto INVENTARIO donde se guardarán los objetos PRODUCTO
        Scanner sc = new Scanner(System.in);
        int opcion;

        inventario.anadirProducto(new PRODUCTO("Tubo de galletas Oreo", 10, 900));
        inventario.anadirProducto(new PRODUCTO("Caja de leche Dos Pinos", 10, 1000));
        inventario.anadirProducto(new PRODUCTO("Bolsa de arroz Luisiana 1.8kg", 10, 2000));
        inventario.anadirProducto(new PRODUCTO("Carton de huevos", 10, 2500));
        inventario.anadirProducto(new PRODUCTO("Atun Tesoro del Mar", 10, 2800));
        inventario.anadirProducto(new PRODUCTO("Helado Deleite", 10, 4000));

            do {
                System.out.println("---------- MENÚ ----------");
                System.out.println();
                System.out.println("¿Qué desea hacer?");
                System.out.println();
                System.out.println("1. Mostrar lista de productos.");
                System.out.println("2. Agregar productos.");
                System.out.println("3. Eliminar productos.");
                System.out.println("4. Salir.");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                    inventario.mostrarLista();
                    System.out.println();
                    break;

                    case 2:
                    System.out.println("Digite el nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.println("Digite el la cantidad en stock: ");
                    int cantidad = sc.nextInt();
                    System.out.println("Digite el precio por unidad: ");
                    double precio = sc.nextDouble();
                    PRODUCTO adicion = new PRODUCTO(nombre, cantidad, precio);
                    inventario.anadirProducto(adicion);
                    System.out.println("Producto agregado.");
                    System.out.println();
                    break;

                    case 3:
                    System.out.println("Digite el nombre del producto que desea eliminar: ");
                    String nombreBorrar = sc.nextLine();
                    inventario.eliminarProducto(nombreBorrar);
                    break;

                    case 4:
                    break;
                }
            } while (opcion != 4);
            
            sc.close();
    }
}
