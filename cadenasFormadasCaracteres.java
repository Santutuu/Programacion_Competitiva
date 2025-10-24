import java.util.ArrayList;
import java.util.List;

public class cadenasFormadasCaracteres {
/*
Escribí un programa que genere todas las cadenas de longitud n formadas por los caracteres 'A' y 'B'.
 */

 public static void main(String[] args) {
    List<String> cadenaList = new ArrayList<>();
    cadenaList.add("A");
    cadenaList.add("B");
    int n = 3;
    List<String> combinacionActual = new ArrayList<>();

    combinacionesPosibles(n, 0, cadenaList, combinacionActual);
 }

 public static void combinacionesPosibles(int n, int i, List<String> cadenaList, List<String> combinacionActual){

 if(i == n){
    System.out.println(combinacionActual);
    return;
 }

 // CAMINO 1: agregar "A"
combinacionActual.add(cadenaList.get(0));
combinacionesPosibles(n, i+1, cadenaList, combinacionActual); // se ejecuta hasta aca hasta que i == n, luego remueve el ultimo elemento y vuelve a llamar
combinacionActual.remove(combinacionActual.size() - 1); 

// CAMINO 2: agregar "B"
combinacionActual.add(cadenaList.get(1));
combinacionesPosibles(n, i+1, cadenaList, combinacionActual);
combinacionActual.remove(combinacionActual.size() - 1);

    // poda
    // caso base
    // cota
    //ramificacion

}
}