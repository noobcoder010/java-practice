 interface A {
     void show();
  }
  interface B {
     void display();
  }
  class C implements A, B {
     public void show() {
         System.out.println("AAA");
     }
     public void display() {
         System.out.println("BBB");
     }
  }

  class test6 {
    public static void main(String args[]) {
        C obj = new C();
        obj.show();
        obj.display();
    }
   }