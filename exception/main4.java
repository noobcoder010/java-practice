

 class main4{
   static  void Fun() throws IOException
   {
    FileReader fr = new FileReader("abc.txt");
    fr.close();
   }
    public static void main(String[] args) {
        try {
            Fun();
        } catch (IOException e) {
            System.out.println("File not found");
        }
    }
 }