class student
{
	String name;
	int roll;
	Address adr;

	student(String name,int roll,Address adr)
	{
	   this.name=name;
           this.roll=roll;
	   this.adr=adr;

	}


	public void dispstu()
	{
	   System.out.println("name"+name+"roll"+roll);
           adr.dispadd();
	}

}

class Main1
{
	public static void main(String[] args)
	{
	   bank b1=new bank("HDFC","ban");
           Address a1=new Address("ban","kor",123,12245,b1);
	   Address a2=new Address("tel","tan",11,5011,b1);
	   student s1=new student("Shashi",121,a1);
	   student s2=new student("harshi",111,a2);
	   s1.dispstu();
   	   System.out.println(s1);
	   s2.dispstu();
	   System.out.println(s2);
	}
}