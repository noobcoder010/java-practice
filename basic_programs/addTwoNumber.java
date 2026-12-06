class Add{
    int a = 10;
    int b=20;
    int sum;
}
class addTwoNumber {
    public static void main(String[]args){
        Add obj = new Add  ();
        obj.sum = obj.a + obj.b;
        System.out.println("Sum of two number is: " + obj.sum);

    
    }
}