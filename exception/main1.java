 class main1 {
    public static void main(String[] args) {
        
        int[] arr ={10,20,30,40};
        int r, a=10, b=0;
        try {
            r=a/b;
            System.out.println("value"+ r);
            System.out.println(arr[2]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("invalid index");
        } catch (ArithmeticException e) {
            System.out.println("div by zero");
        }
        finally{
            System.out.println("ENd");
        }
         
    }
 }