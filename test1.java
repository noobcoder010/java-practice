interface A {
     void show();
  }
  class B implements A {
     public void show() {
         System.out.println("AAA");
     }
    
}
class test1 {
    public static void main(String args[]) {
        B obj = new B();
        obj.show();
    }
   }