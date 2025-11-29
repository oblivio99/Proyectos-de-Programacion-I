import java.util.Scanner;

public class YOUTUBERS {
    YOUTUBER cabeza;

    public static void main(String[] args) {
        YOUTUBERS lista = new YOUTUBERS();

        // Cargar algunos canales iniciales
        lista.agregarCanal(new YOUTUBER("VEGETTA777", 34.4, 8500, 16223, "Gameplays"));
        lista.agregarCanal(new YOUTUBER("alexelcapo", 1.84, 7100, 1245, "Gameplays"));
        lista.agregarCanal(new YOUTUBER("Proxima64", 0.00743, 18, 0.265, "Composiciones, animaciones estilo vintage"));

        lista.menu();
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ YOUTUBERS ===");
            System.out.println("1. Consultar canal");
            System.out.println("2. Desuscribirse (eliminar canal)");
            System.out.println("3. Agregar canal");
            System.out.println("4. Mostrar todos los canales");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> consultarCanal(sc);
                case 2 -> eliminarCanal(sc);
                case 3 -> agregarCanalDesdeMenu(sc);
                case 4 -> mostrarTodos();
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
        sc.close();
    }

    // MÉTODOS DE LA LISTA DOBLEMENTE ENLAZADA

    // Agregar en orden descendente por suscriptores
    public void agregarCanal(YOUTUBER nuevo) {
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        YOUTUBER actual = cabeza;
        YOUTUBER anterior = null;

        // Buscar posición según número de suscriptores (de mayor a menor)
        while (actual != null && actual.suscriptores > nuevo.suscriptores) {
            anterior = actual;
            actual = actual.siguiente;
        }

        // Insertar al inicio
        if (anterior == null) {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        } 
        // Insertar al final o en medio
        else {
            nuevo.siguiente = actual;
            nuevo.anterior = anterior;
            anterior.siguiente = nuevo;
            if (actual != null) actual.anterior = nuevo;
        }
    }

    // Mostrar todos los canales
    public void mostrarTodos() {
        if (cabeza == null) {
            System.out.println("No hay canales en la lista.");
            return;
        }

        System.out.println("\n--- LISTA DE YOUTUBERS ---");
        YOUTUBER actual = cabeza;
        while (actual != null) {
            actual.mostrarInfo();
            actual = actual.siguiente;
        }
    }

    // Buscar y mostrar un canal
    public void consultarCanal(Scanner sc) {
        System.out.print("Ingrese el nombre del canal: ");
        String nombre = sc.nextLine();

        YOUTUBER actual = cabeza;
        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                actual.mostrarInfo();
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("Canal no encontrado.");
    }

    // Eliminar canal
    public void eliminarCanal(Scanner sc) {
        System.out.print("Ingrese el nombre del canal a eliminar: ");
        String nombre = sc.nextLine();

        YOUTUBER actual = cabeza;

        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                if (actual.anterior != null) actual.anterior.siguiente = actual.siguiente;
                else cabeza = actual.siguiente;

                if (actual.siguiente != null) actual.siguiente.anterior = actual.anterior;

                System.out.println("Canal eliminado correctamente.");
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("Canal no encontrado.");
    }

    // Agregar canal desde el menú
    public void agregarCanalDesdeMenu(Scanner sc) {
        System.out.print("Nombre del canal: ");
        String nombre = sc.nextLine();
        System.out.print("Suscriptores (en millones): ");
        double subs = sc.nextDouble();
        System.out.print("Cantidad de videos: ");
        int videos = sc.nextInt();
        System.out.print("Total de vistas (en millones): ");
        double vistas = sc.nextDouble();
        sc.nextLine();
        System.out.print("Descripción: ");
        String desc = sc.nextLine();

        agregarCanal(new YOUTUBER(nombre, subs, videos, vistas, desc));
        System.out.println("Canal agregado exitosamente y ordenado por suscriptores.");
    }
}