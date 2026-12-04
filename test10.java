 interface A{
     private void show(){
         System.out.println("AAA");
     }
     default void display(){
        show();
        System.out.println("BBB");
     }
 }
 class B implements A{
     
  }

 class test10{
     public static void main(String args[]){
         B obj = new B();
         obj.display();
     }
  }