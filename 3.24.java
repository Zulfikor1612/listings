interface A {
    void metodA(); // метод A() интерфейса A
} // A interface

interface B extends A {
    void metodB(); // метод B() интерфейса B
} // B interface

class IExample implements B {
    public void metodA() { System.out.println("Метод A"); }
    public void metodB() { System.out.println("Метод B"); }
} // IExample class

public class IExampleDemo {
    public static void main(String[] args) {
        IExample ie = new IExample();
        ie.metodA(); // вызов метода интерфейса A
        ie.metodB(); // вызов метода интерфейса B
    } // main(String[]) method
} // IExampleDemo class