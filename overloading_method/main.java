class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    String add(String a, String b) {
        return a + b;
    }
}
class main{
    public static void main(String args[]){
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 10)); // Calls the int version
        System.out.println(calc.add(5.5, 10.5)); // Calls the double version
        System.out.println(calc.add("Hello, ", "World!")); // Calls the String version
    }
}