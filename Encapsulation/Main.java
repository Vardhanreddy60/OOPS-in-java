package Encapsulation;
public class Main{
    public static void main(String[] args){
        Animal a = new Animal();
        a.setName("Reddy");
        a.setAge(20);

        System.out.println("Name: " + a.getName());
        System.out.println("Age: " + a.getAge());
    }
}