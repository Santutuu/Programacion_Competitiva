package N_Reinas;

public class Reinas {

    /*
     Poner n reinas en un tablero de ajedrez de n*n sin que se amenacen
     */
    public static void main(String[] args) {
        
        int[][] tablero = craftearTablero(15);
        int[] elecciones = new int[tablero.length]; // guarda columna por fila

        int[][] solucion = BacktrackingReinas(tablero, 0, elecciones);

        if (solucion != null) {
            mostrarTablero(solucion);
        } else {
            System.out.println("No se encontró solución");
        }
    }

    public static int[][] craftearTablero(int n) {
        return new int[n][n];
    }

    public static int[][] BacktrackingReinas(int[][] tablero, int fila, int[] elecciones) {
        int n = tablero.length;

        // Caso base: si ya coloqué todas las reinas
        if (fila == n) {
            return tablero;
        }

        // Probar en todas las columnas de esta fila
        for (int columna = 0; columna < n; columna++) {

            if (esSeguro(tablero, fila, columna)) {
                // Colocar reina
                tablero[fila][columna] = 1;
                elecciones[fila] = columna;

                // Recursión en la siguiente fila
                int[][] res = BacktrackingReinas(tablero, fila + 1, elecciones);

                if (res != null) {
                    return res; // se encontró solución para la fila 
                }

                // Sino se encuentra solucion para la fila
                //Backtracking

                tablero[fila][columna] = 0;
                elecciones[fila] = -1;
            }
        }

        // No hubo solución en esta rama
        return null;
    }

    public static boolean esSeguro(int[][] tablero, int fila, int columna) {
        int n = tablero.length;

        // 1. Revisar columna
        for (int i = 0; i < fila; i++) {
            if (tablero[i][columna] == 1) return false;
        }

        // 2. Revisar diagonal superior izquierda
        for (int i = fila, j = columna; i >= 0 && j >= 0; i--, j--) {
            if (tablero[i][j] == 1) return false;
        }

        // 3. Revisar diagonal superior derecha
        for (int i = fila, j = columna; i >= 0 && j < n; i--, j++) {
            if (tablero[i][j] == 1) return false;
        }

        return true;
    }

    public static void mostrarTablero(int[][] tablero) {
        for (int[] fila : tablero) {
            System.out.println();
            for (int elemento : fila) {
                System.out.print(elemento + " ");
            }
        }
        System.out.println("\n");
    }
}
