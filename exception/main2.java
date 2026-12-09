  class main2 {
    public static void main(String[] args) {
        
        int age =20;

        try {
            if (age > 18) {
                throw new ArithmeticException("wrong age");
            } else {
                System.out.println("welcome ");
            }
           }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("ENd");
        }
         
    }
 }