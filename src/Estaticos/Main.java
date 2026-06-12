
package Estaticos;

public class Main {
    public static void main(String[] args) {
        System.out.println(Bicicleta.cantidadBici());
        Bicicleta b1 = new Bicicleta(2, "negro" );
        b1.rodar();
       
        Bicicleta b2 = new Bicicleta(1, "blanco");
        b2.rodar();
        
        System.out.println("cantidad bicicleta: "+Bicicleta.cantidadBici());
    }
}

