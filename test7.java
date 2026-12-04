 class person {
    void display() {
        System.out.println("AAA");
    }
 }

 interface student{
    void study();
 }

 interface sports{
    void play();

 }

 class A extends person implements student, sports{
    public void study() {
        System.out.println("OOps");
    }
    public void play() {
        System.out.println("cricket");
    }
    void display(int a) {
        System.out.println("BBB");
    }
 }

 class test7 {
    public static void main(String args[]) {
        A obj = new A();
        obj.display(5);
        obj.study();
        obj.play();
    }
   }