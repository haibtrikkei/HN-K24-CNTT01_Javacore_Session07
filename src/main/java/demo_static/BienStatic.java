package demo_static;

public class BienStatic {
    private String name; // Là biến instance  - Instance variable
    public static int n;    // Gọi là: class variable


    public String toNameUpperCase(){
        return name.toUpperCase();
    }

    public void show(){  // Gọi là instance method
        System.out.println("name: "+name);
        System.out.println("n: "+n);
    }

    public static void show1(){
        //System.out.println("name: "+name); //Không truy cập được
        System.out.println("n: "+n);
    }
}
