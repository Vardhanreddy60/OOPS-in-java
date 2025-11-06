package inheritance;
class Animal {
    public void Sound(){
        System.out.println("Animal makes a sound");
    }
   
    
}

class dog extends Animal{
        public void bark(){
            System.out.println("Dog barks");
        }
    }

public class Main {
    public static void main(String[] args){
        dog a = new dog();
         a.bark();
         a.Sound();
        
    }
    
}
