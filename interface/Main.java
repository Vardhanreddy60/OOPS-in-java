package interfaces;

interface Animal{
    void bark();

    void sound();
}   
class Dog implements Animal{
     public void bark(){
        System.out.println("Dog barks");
    }

  public void sound(){
        System.out.println("Animal makes a sound");
    }
}

public class Main {

    public static void main(String[] args){
        Dog d = new Dog();
        d.bark();
        d.sound();
    }

    
}
