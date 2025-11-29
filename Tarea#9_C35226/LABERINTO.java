public class LABERINTO {

    static String caminoMasCorto = null;

    public static void main(String[] args) {

        String[][] mapaA = {
            {"I","-","-","X","-","-","S"},
            {"X","-","X","X","X","-","-"},
            {"-","-","S","-","X","X","-"},
            {"-","-","X","-","-","-","-"},
            {"X","X","-","-","-","S","-"}
        };

        String[][] mapaB = {
            {"X","-","-","X","-","-","S"},
            {"-","X","X","-","X","X","-"},
            {"-","I","-","-","-","X","-"},
            {"X","X","X","-","X","X","-"},
            {"-","S","-","-","-","-","-"},
            {"-","X","X","X","-","X","X"},
            {"S","-","-","-","-","-","X"}
        };

        String[][] mapaC = {
            {"I","-","-","-","X","X","-","-","-","S"},
            {"X","-","X","X","-","-","X","X","-","-"},
            {"-","-","S","-","-","-","X","-","-","X"},
            {"X","X","-","X","X","-","X","X","-","-"},
            {"-","-","X","-","-","-","-","-","X","-"},
            {"S","-","-","X","X","-","X","X","-","-"},
            {"-","-","X","-","-","-","-","X","-","S"},
            {"X","X","-","-","-","X","-","-","-","-"}
        };

        String[][] mapaD = {
            {"I","-","-","-","-","X","X","-","-","-","-","S"},
            {"X","X","-","X","X","-","-","X","X","-","X","X"},
            {"-","-","S","-","-","-","-","-","X","-","-","-"},
            {"X","X","-","X","X","X","X","-","X","X","-","-"},
            {"-","-","X","-","-","-","-","-","X","-","-","S"},
            {"S","-","-","-","X","X","-","-","-","X","-","-"}
        };

        System.out.println("Mapa A: " + resolverLaberinto(mapaA));
        System.out.println("Mapa B: " + resolverLaberinto(mapaB));
        System.out.println("Mapa C: " + resolverLaberinto(mapaC));
        System.out.println("Mapa D: " + resolverLaberinto(mapaD));
    }

    public static String resolverLaberinto(String[][] mapa) {
        caminoMasCorto = null;

        int filas = mapa.length;
        int columnas = mapa[0].length;

        // Buscar punto inicial
        int inicioFila = -1, inicioCol = -1;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (mapa[i][j].equals("I")) {
                    inicioFila = i;
                    inicioCol = j;
                    break;
                }
            }
        }

        boolean[][] visitado = new boolean[filas][columnas];
        buscarCamino(mapa, inicioFila, inicioCol, "", visitado);

        return (caminoMasCorto != null) ? caminoMasCorto : "No hay camino hacia S";
    }

    public static void buscarCamino(String[][] mapa, int fila, int col, String camino, boolean[][] visitado) {
        int filas = mapa.length;
        int columnas = mapa[0].length;

        // Verificar límites
        if (fila < 0 || fila >= filas || col < 0 || col >= columnas)
            return;

        // Verificar bloque o visitado
        if (mapa[fila][col].equals("X") || visitado[fila][col])
            return;

        // Si llegamos a una S
        if (mapa[fila][col].equals("S")) {
            if (caminoMasCorto == null || camino.length() < caminoMasCorto.length()) {
                caminoMasCorto = camino;
            }
            return;
        }

        // Marcar como visitado
        visitado[fila][col] = true;

        // Recorrer direcciones
        buscarCamino(mapa, fila - 1, col, camino + "W", visitado); // Arriba
        buscarCamino(mapa, fila + 1, col, camino + "S", visitado); // Abajo
        buscarCamino(mapa, fila, col - 1, camino + "A", visitado); // Izquierda
        buscarCamino(mapa, fila, col + 1, camino + "D", visitado); // Derecha

        // Desmarcar (backtrack)
        visitado[fila][col] = false;
    }
}