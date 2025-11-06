package Abstraction;

abstract class Animal{
    abstract void bark();

    public void sound(){
        System.out.println("Animmal sounds");

    }
}
class dog extends Animal{
    public void bark(){
        System.out.println("Dog barks");
    }

}

public class main {
    public static void Main(String[] args){
        dog d = new dog();
        d.bark();
        d.sound();
    }
    
}
