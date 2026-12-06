class Avg{
    int a =10 , b = 20 , c = 30;
    int avg;

}
class average {
    public static void main(String[]args){
        Avg obj = new Avg();
        obj.avg = (obj.a+obj.b+obj.c)/3;
        System.out.println("Average of three number is: " + obj.avg);
    }
}