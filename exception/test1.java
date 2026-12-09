 class test1{
    String st = new String();
    char[] ar ={ 'a', 'b', 'c'};
    String s2= new String(ar);
    System.out.println(s2);
    String s3= new String(ar,1,2);
    System.out.println(s3);
    byte[] ascii= {65,66,67};
    String s4= new String(ascii);
    System.out.println(s4);
    String s5 = new String(s4);
    System.out.println(s5 +"length"+ s5.length());
    }