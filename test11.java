 class AGEMC{
    interface message{
        void show ();
    }
 }

 class CGEC implements AGEMC.message{
    public void show(){
        System.out.println("AAA");
    }
 }

 class test11{
    public static void main (String[]args)
    {
        CGEC obj = new CGEC();
        obj.show();
    }
 }