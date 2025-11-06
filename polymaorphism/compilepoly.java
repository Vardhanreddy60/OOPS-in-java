package polymaorphism;

class compilepoly {

    public int add(int a,int b){
        return a+b;

    }

    public float add(float a,float b,float c){
        return a+b+c;
    }

    
    public static void main(String[] args){
        compilepoly obj = new compilepoly();
      System.out.println(obj.add(5,10));
       System.out.println(obj.add(5.0f,10.0f,15.0f));
    }


    
}


