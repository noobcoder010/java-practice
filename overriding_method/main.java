class animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class dog extends animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
class main{
    public static void main(String args[]){
        dog obj = new dog();
        obj.sound();
    }
}