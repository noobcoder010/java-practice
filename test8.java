 interface vachicle{
    void start();
    default void stop(){
        System.out.println("stopped");
    }
 }
 class car implements vachicle{
    public void start(){
        System.out.println("started");
    }
   public void stop(){
        System.out.println("AAA");
    }
 }

 class test8{
    public static void main(String args[]){
        car obj = new car();
        obj.start();
        obj.stop();
    }
   }