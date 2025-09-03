/*
Pilares basicos de la programacion orientada a objetos : Herencia, Poliformismo, Abstraccion y Encapsulamiento
*/
package pilaresdepoo;


public class PilaresDePoo {

    
    public static void main(String[] args) {
        Perro miPerro = new Perro();
        miPerro.nombre = "Fernando";
        miPerro.ladrar();
        miPerro.comer();
    }
    
}


//declaracion de la clase padre
class Animal{
    String nombre; 
    
    public void comer () {
        System.out.println(this.nombre + " esta comiendo");
    }
}

//clase hijha que hereda de animal
class Perro extends Animal{
    public void ladrar(){
        System.out.println(this.nombre + " esta ladrando");
    }
}