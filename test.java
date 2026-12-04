 abstract class A {
    abstract void show();
 }
 class B extends A {
    void show() {
        System.out.println("AAA");
    }
    void display() {
        System.out.println("BBB");
    }
 }
 class test {
    public static void main(String args[]) {
        A obj ;
        obj = new B();
        obj.show();
        ((B) obj).display();
    }
   }