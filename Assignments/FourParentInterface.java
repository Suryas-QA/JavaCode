package Assignments;
interface A {
    void method1();
}

interface B extends A {
    void method2();
}

interface C extends B {
    void method3();
}

interface D extends C {
    void method4();
}

class Childclass implements D {
    public void method1()
    { System.out.println("Car"); }
    
    public void method2() 
    { System.out.println("Animal"); }
    public void method3() 
    { System.out.println("Person"); }
    public void method4() 
    { System.out.println("Bike"); }
}
public class FourParentInterface {
    public static void main(String[] args) {
        Childclass c1 = new Childclass();
        c1.method1();
        c1.method2();
        c1.method3();
        c1.method4();
    }
}
