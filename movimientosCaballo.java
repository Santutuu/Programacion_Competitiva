public class movimientosCaballo {

    public static void main(String[] args) {
        int n = 8;
        int[][] tablero = craftearTablero(n);
        imprimirTablero(tablero);
    }

    public static int[][] craftearTablero(int n){
        return new int[n][n];
    }

    public static void imprimirTablero(int[][] tablero){
        for (int[] fila : tablero) {
            System.out.println();
            for (int elemento : fila) {
                System.out.print(elemento + " ");
            }
        }
        System.out.println("\n");
    }

    public int[] movimientosCaballo(int[][] tamanioTablero, int[][] posicion){
        
    }

    public int [][] construirSolucion(int[][] tablero, int m){

    }
}


        
    


