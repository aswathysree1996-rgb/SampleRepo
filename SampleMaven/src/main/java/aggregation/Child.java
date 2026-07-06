package aggregation;

public class Child {
	//creating instance variable of child constructor and referencing using this keyword
	String city;
	String state;
	Parent ref;
	public Child(String city,String state, Parent ref)
	{
		this.city=city;
		this.state=state;
		this.ref=ref;//calling using ref variable of aggregation 1 using this keyword
	}
		//creating a print method
	
		public void print()
		{
			//we need to print the variable that we have declared
			System.out.println(ref.name);
			System.out.println(ref.rollno);
			System.out.println(ref.address);
			System.out.println(city);
			System.out.println(state);
		}


	public static void main(String[] args) {
		Parent obj = new Parent(" Aswathy", 12,"ASWATHYS Puravoor");//obj creating for parent
Child obj1= new Child("TVM","Kerala", obj);
obj1.print();
	}

}
