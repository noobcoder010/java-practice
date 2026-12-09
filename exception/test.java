 class My_soum extends Exception{
    My_soum(String s){
        super(s);
    }
}
public class test {
    static void withdraw( int bx,int wx) throws My_soum{
        if(bx<wx){
            throw new My_soum("not allowed to withdraw");
        }
         
    }
    public static void main(String[] args) {
        int bx= 10000, wx= 20000;
        try {
            withdraw(bx, wx);
        } catch (My_soum e) {
            System.out.println(e.getMessage());
        }
    }
}