class sample
{
   student st;
   {
      System.out.println("Instance"); //instance block will be printed after static block
   }
   static
   {
      System.out.println("Static"); //static block is printed first
   }
   sample(student st)
   {
      this.st=st;
      System.out.println("Constructor");  //Third will be constructor block
      st.disp();
   }
}
class Main2
{
   public static void main(String ar[])
   {
      student s1=new student("shashi",121);
      new sample(s1);
      System.out.println("Main");  //last main block will be printed
   }
}
 
