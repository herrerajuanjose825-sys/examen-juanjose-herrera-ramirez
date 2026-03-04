import java.util.Scanner;
public class funciones{

    public libreria [][] llenado(libreria[][] m){
            Scanner sc = new Scanner(System.in);

            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m.length; j++) {
            libreria p = new libreria();
            System.out.println("ingrese el nombre del libro");
            p.setTitulo(sc.next());
            System.out.println("ingrese el autor del libro ");
            p.setAutor(sc.next());
            System.out.println("ingrese el año de publicacion");
            p.setAño(sc.nextInt());
            System.out.println("ingrese el precio");
            p.setPrecio(sc.nextInt());
            System.out.println("ingrese la cantidad");
            p.setCantidad(sc.nextInt());


            m[i][j]=p;
                }
            }
            return m;
        }

        public libreria[][] mostrar(libreria[][] m){
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m.length; j++) {
                    System.out.println("--------------------------------------------- ");
                    System.out.println("--------------------------------------------- ");
                    System.out.println("Titulo: "+ m[i][j].getTitulo());
                    System.out.println("Autor: "+ m[i][j].getAutor());
                    System.out.println("Año: "+ m[i][j].getAño());
                    System.out.println("Precio: "+ m[i][j].getPrecio());
                    System.out.println("Cantidad: "+ m[i][j].getCantidad());
                    System.out.println("--------------------------------------------- ");
                    System.out.println("--------------------------------------------- ");
                 
                }
            }
            return m;
        }

        public libreria[][] costoso (libreria[][] m){
            int n=0;
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m.length; j++) {
                    libreria o= m[i][j];
                    if(o.getPrecio()>n){
                        n=o.getPrecio();
                    }
                }
              
            }
         System.out.println("El precio mas alto es: " + n);
            return m;
        } 

}