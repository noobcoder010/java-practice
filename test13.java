 class test13 {
     public static void main(String args[]) {
         int a = 10, b = 0,r;
         try {  
             r = a / b;
             System.out.println("Result = " + r);
         } catch (ArithmeticException e) {
             System.out.println("Division by zero is not possible" + e.getMessage());
         }
         finally {
             System.out.println("END");
         }
     }
 }