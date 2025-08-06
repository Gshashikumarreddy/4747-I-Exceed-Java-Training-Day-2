class Address
{

   String city,st;
   int hno,pin;
   bank bn;
   
   Address(String city,String st,int hno,int pin,bank bn)
   
   {
      this.city=city;
      this.st=st;
      this.hno=hno;
      this.pin=pin;
      this.bn=bn;
   }
   
   public void dispadd()
   
   {
      System.out.println("city"+city+"Street"+st+"hno"+hno+"pin"+pin);
      bn.dispbank();
   }
}