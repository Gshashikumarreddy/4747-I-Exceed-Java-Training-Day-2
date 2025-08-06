class bank
{
   String bankname;
   String city;
 
  bank(String bankname,String city)
   {
      this.bankname=bankname;
      this.city=city;
   }

   public void dispbank()
   {
      System.out.println("bankname"+bankname+"city"+city);
   }
}