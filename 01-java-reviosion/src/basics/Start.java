package basics;

public class Start {

    public void m1(){
        System.out.println("M1 method");
    }
    public static void m2(){
        System.out.println("M2 method");
    }
    public static void m3(){
        System.out.println("M3 method");
    }

    public static void main(String[] args) {
        Start start = new Start();
        start.m1();
        m2();
        m3();
    }
}
