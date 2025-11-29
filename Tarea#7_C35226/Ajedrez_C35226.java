import java.util.Scanner;

/*
 * 
 * PARA EFECTOS DE PRÁCTICA, LO REALICE TODO DESDE 0 EN VEZ DE USAR LA BASE DADA POR EL PROFESOR. ESPERO QUE NO HAYA PROBLEMA!
 * NO COMPRENDÍA MUY BIEN CÓMO REALIZAR LA LÓGICA DEL MOVIMIENTO, ASÍ QUE UTILICÉ ALGO DE AYUDA EXTERNA PARA EL MÉTODO IntentarMovimiento (NO DEMASIADA)
 * 
 */
public class Ajedrez_C35226 {
    static final int SIZE = 8;
    static char[][] tablero = new char[SIZE][SIZE];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // lector para entrada de usuario
        inicializarTablero(); // inicializa las piezas en el tablero

        System.out.println("Tablero inicializado. Coordenadas: filas 0-7, columnas 0-7.");
        System.out.println("Ingrese -1 como fila de origen para salir."); // instrucción de salida

        while (true) { // ciclo principal del juego
            imprimirTablero(); // muestra el tablero en pantalla

            System.out.print("\nFila de origen (0-7) o -1 para salir: "); // pedir fila origen
            int sx = sc.nextInt(); // leer fila origen
            if (sx == -1) { // condición de salida
                System.out.println("Saliendo...");
                break;
            }
            System.out.print("Columna de origen (0-7): "); // pedir columna origen
            int sy = sc.nextInt(); // leer columna origen

            if (!enRango(sx, sy)) { // validar coordenadas origen
                System.out.println("Error: coordenadas de ORIGEN fuera de rango (0-7). Intente de nuevo.");
                continue; // saltar a la siguiente iteración
            }
            char pieza = tablero[sx][sy]; // obtener pieza seleccionada
            if (pieza == '-') { // verificar casilla vacía
                System.out.println("Error: no hay ninguna pieza en la casilla de origen.");
                continue;
            }

            System.out.print("Fila destino (0-7): "); // pedir fila destino
            int dx = sc.nextInt(); // leer fila destino
            System.out.print("Columna destino (0-7): "); // pedir columna destino
            int dy = sc.nextInt(); // leer columna destino

            if (!enRango(dx, dy)) { // validar coordenadas destino
                System.out.println("Error: coordenadas de DESTINO fuera de rango (0-7). Intente de nuevo.");
                continue;
            }
            if (sx == dx && sy == dy) { // verificar que no sea la misma casilla
                System.out.println("Error: destino igual al origen. Debe elegir otra casilla.");
                continue;
            }

            // intentar mover y mostrar mensajes apropiados
            boolean exito = intentarMovimiento(sx, sy, dx, dy); // ejecutar movimiento
            if (exito) { // si el movimiento fue válido
                System.out.printf("Movimiento realizado: %c de (%d,%d) → (%d,%d)\n",
                                  tablero[dx][dy], sx, sy, dx, dy);
            }
        }

        sc.close(); // cerrar scanner
    }

    static void inicializarTablero() {
        // tablero vacío
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++) // terminan ambos for, no puse {} porque no es necesario cuando solo es una instrucción
                tablero[i][j] = '-';

        // piezas negras están representadas for mayúsculas; piezas blancas por minúsculas
        char[] filaNegras = {'T', 'C', 'A', 'D', 'R', 'A', 'C', 'T'};
        char[] filaBlancas = {'t', 'c', 'a', 'd', 'r', 'a', 'c', 't'};

        for (int j = 0; j < SIZE; j++) {
            tablero[0][j] = filaNegras[j]; // la primera fila está compuesta por los char del arreglo filaNegras
            tablero[1][j] = 'P'; // la segunda fila está compuesta por peones P
            tablero[7][j] = filaNegras[j]; // se configura lo mismo en el lado opuesto del tablero, en minúscula para distinguir "bandos"
            tablero[6][j] = 'p';
        }
    }

    static boolean intentarMovimiento(int sx, int sy, int dx, int dy) {
        char pieza = tablero[sx][sy];
        char destino = tablero[dx][dy];

        // no permitir destino ocupado por pieza del mismo bando
        if (destino != '-' && mismoBando(pieza, destino)) {
            System.out.printf("Error: el destino (%d,%d) está ocupado por una pieza del mismo bando: '%c'.\n",
                              dx, dy, destino);
            return false;
        }

        char tipo = Character.toUpperCase(pieza);
        int diffX = Math.abs(dx - sx);
        int diffY = Math.abs(dy - sy);

        // verificar que el movimiento tenga la trayectoria correcta según la pieza
        switch (tipo) {
            case 'A': // ALFIL -> diagonal
            case 'C': // CABALLO -> tratado como alfil (diagonal) para simplicidad
                if (!(diffX == diffY && diffX != 0)) {
                    System.out.println("Error: movimiento inválido. El ALFIL y el CABALLO se mueven en diagonal.");
                    return false;
                }
                break;

            case 'T': // TORRE -> horizontal o vertical
                if (!((sx == dx && sy != dy) || (sy == dy && sx != dx))) {
                    System.out.println("Error: movimiento inválido. La TORRE se mueve en horizontal o vertical.");
                    return false;
                }
                break;

            case 'D': // DAMA -> diagonal, horizontal o vertical
                if (!((diffX == diffY && diffX != 0) || (sx == dx && sy != dy) || (sy == dy && sx != dx))) {
                    System.out.println("Error: movimiento inválido. La DAMA se mueve en diagonal, horizontal o vertical.");
                    return false;
                }
                if (sx == dx && sy == dy) {
                    System.out.println("Error: destino igual al origen.");
                    return false;
                }
                break;

            case 'P': // PEÓN -> solo 1 casilla arriba o abajo en la misma columna
                if (!(diffX == 1 && sy == dy)) {
                    System.out.println("Error: movimiento inválido. El PEÓN en este ejercicio solo puede moverse 1 casilla hacia arriba o abajo en la misma columna.");
                    return false;
                }
                break;

            case 'R': // REY -> una casilla en cualquier dirección
                if (!(diffX <= 1 && diffY <= 1 && !(diffX == 0 && diffY == 0))) {
                    System.out.println("Error: movimiento inválido. El REY se mueve solo 1 casilla en cualquier dirección.");
                    return false;
                }
                break;

            default:
                System.out.printf("Error: pieza desconocida '%c'.\n", pieza);
                return false;
        }

        // verificar trayectoria (solo para piezas que se desplazan más de una casilla)
        // para A, C (tratado como A), T, D: comprobar casillas intermedias
        if (tipo == 'A' || tipo == 'C' || tipo == 'T' || tipo == 'D') {
            int stepX = Integer.compare(dx, sx); // -1, 0, 1
            int stepY = Integer.compare(dy, sy); // -1, 0, 1

            int cx = sx + stepX;
            int cy = sy + stepY;
            while (cx != dx || cy != dy) { // revisar solo intermedias (excluye destino)
                if (!enRango(cx, cy)) break; // por seguridad
                if (tablero[cx][cy] != '-') {
                    System.out.printf("Error: trayectoria bloqueada por la pieza '%c' en (%d,%d).\n", tablero[cx][cy], cx, cy);
                    return false;
                }
                cx += stepX;
                cy += stepY;
            }
        }

        // si llegó aquí, el movimiento es válido -> realizar movimiento
        tablero[dx][dy] = pieza;
        tablero[sx][sy] = '-';

        if (destino != '-') {
            System.out.printf("Aviso: la pieza en destino '%c' fue reemplazada (capturada) por '%c'.\n", destino, pieza);
        }

        return true;
    }

    static boolean enRango(int x, int y) { // método que verifica si las coordenas a las que se va a mover  una pieza están dentro de los límites del tablero
        return x >= 0 && x < SIZE && y >= 0 && y < 8;
    }

    static boolean mismoBando(char a, char b) { // método que compara 2 piezas y devuelve true si nos del mismo bando
        if (a == '-' || b == '-') return false; // si alguna de las casillas está vacía, devuelve false
        return Character.isUpperCase(a) == Character.isUpperCase(b); // si ambas piezas (char) son mayúsculas, devuelve true
    }

    static void imprimirTablero() {
        System.out.println("\n   0 1 2 3 4 5 6 7  (columnas)"); // enumera las columnas para mejor orientación
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(tablero[i][j] + " "); // enumera las filas para mejor orientación
            }
            System.out.println();
        }
        System.out.println("(filas)");
    }
}