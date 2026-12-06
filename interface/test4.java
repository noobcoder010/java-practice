interface A{
    void show();
    void display();
}
class B implements A{
    public void show(){
        System.out.println("AAA");
    }
    public void display(){
        System.out.println("BBB");
    }
}

class test4{
    public static void main(String args[]){
        B obj = new B();
        obj.show();
        obj.display();
    }
}