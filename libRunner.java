class libRunner
{
    public static void main(String[] args)
    {
    // Construct 2 objects of your class using the constructor with different values
        videoGameLib lib = new videoGameLib("a");
        videoGameLib lib2 = new videoGameLib("b");
        lib.setBalance(1);
        lib2.setBalance(2);
    
        lib.print(); 
        lib2.print(); 
       


    // call all of the objects methods to test them


    }
}