class Temporary {
    int a =2;
    int b = 3;

    int temp ;
}
class temp {
    public static void main(String[] args) {
        Temporary obj = new Temporary();
        obj.temp = obj.a ;
        obj.a =obj.b;
        obj.b=obj.temp;
        System.out.println("Sum of two number is: " + obj.a + " and " + obj.b);
    }
}