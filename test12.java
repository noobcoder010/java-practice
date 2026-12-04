 interface A {
    default void show() {
        System.out.println("AAA");
     }
  }
interface B {
    default void show() {
        System.out.println("BBB");
     }
  }
  class C implements A, B {
     public void show() {
         A.super.show();
         B.super.show();
         System.out.println("CCC");
     }
  }

class test12 {
    public static void main(String args[]) {
        C obj = new C();
        obj.show();
    }
   }