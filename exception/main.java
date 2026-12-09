 class main {
    public static void main(String[] args) {
        
        int a, b=10,c= 0;
        try {
            a= b/c;
            System.out.println("Result"+ a);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed." );
        
        }
         
    }
 }