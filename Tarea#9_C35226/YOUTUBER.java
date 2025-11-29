public class YOUTUBER {
    String nombre;
    double suscriptores; // en millones
    int videos;
    double vistas;
    String descripcion;
    YOUTUBER anterior;
    YOUTUBER siguiente;

    public YOUTUBER(String nombre, double suscriptores, int videos, double vistas, String descripcion) {
        this.nombre = nombre;
        this.suscriptores = suscriptores;
        this.videos = videos;
        this.vistas = vistas;
        this.descripcion = descripcion;
        this.anterior = null;
        this.siguiente = null;
    }

    public void mostrarInfo() {
        System.out.println("Canal: " + nombre);
        System.out.println("Suscriptores: " + suscriptores + " M");
        System.out.println("Videos: " + videos);
        System.out.println("Total de vistas: " + vistas + " M");
        System.out.println("Descripción: " + descripcion);
        System.out.println("----------------------------");
    }
}