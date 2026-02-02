package demo_static;

public class PhuongThucStatic {
    int n = 100;  //Biến thể hiện (instance)
    static int m = 200; //Biến lớp (static)

    public void sayHello(){  //instance method (phương thức đối tượng)
        System.out.println("Xin chào!!!");
        System.out.println("n = "+n);
        System.out.println("m = "+m);
    }

    public static void welcome(){ //class method
        System.out.println("Xin chào các bạn đến với lớp CNTT01 - K24");
        System.out.println("m = "+m);
//        System.out.println("n = "+n); //Không cho truy cập các biến không phải là static
    }

    public static void main(String[] args) {
        PhuongThucStatic obj = new PhuongThucStatic();
        obj.sayHello();

        PhuongThucStatic.welcome();
        obj.welcome(); //Không khuyến khích dùng
    }
}
