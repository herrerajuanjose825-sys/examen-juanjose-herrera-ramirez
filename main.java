import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        funciones m = new funciones();
        System.out.println("ingrese la dimension de la matriz");
        int n= sc.nextInt();
        libreria[][] M= new libreria[n][n];
        M=m.llenado(M);
        M=m.mostrar(M);
        M=m.costoso(M);
    

    }
}
