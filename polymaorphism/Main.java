package polymaorphism;


class runpoly {
      public void Sound(){
        System.out.println("Animal makes a sound");
    }
}
class dog extends runpoly{
        public void Sound(){
            System.out.println("Dog barks");
        }
}

public class Main{
    public static void main (String[] args){
   runpoly a = new runpoly();
    a.Sound();
    runpoly b = new dog();
    b.Sound();  
}
}

    


   