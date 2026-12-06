class Sub{
    int a=10;
    int b=20;   
    int diff;
}

class substract {
    public static void main(String[]args){
        Sub obj = new Sub  ();
        obj.diff = obj.a - obj.b;
        System.out.println("Difference of two number is: " + obj.diff);
    }
}