package Estaticos;

public class Bicicleta {
    int ruedas;
    String color;
    private static int cantidadBici = 0; //variable estatica, contar cuantas bici hay 

    public Bicicleta(int ruedas, String color) {
        this.ruedas = ruedas;   
        this.color = color;
        cantidadBici++; //incrementa en el constructor, se suma 1 cada creacion de objeto 
    }
    
    public void rodar(){
        System.out.println("ruedas tiene "+ ruedas +" color es "+ color);
    }
    public static int cantidadBici(){ //metodo estatico para leer el valor sin necesitar un objeto 
        return cantidadBici;
    }
}


