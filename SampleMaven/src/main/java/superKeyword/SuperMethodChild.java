package superKeyword;

public class SuperMethodChild extends SuperMethodparent {
	public void display()
	{
		super.print();//invoking parent instance method using super keyword
	System.out.println("this is super child methgod");
	}
	public static void main(String[] args) {
	//below code is for creating object for child class bcs extend key used here obj need to create for chilkd
		SuperMethodChild obj = new SuperMethodChild();
		obj.display();//invoking child class instance method
		//extends key word use cheythond obj.print() kodthal work akm but nmk oru child method n matram invoke akkanm enn requirmnt undel supr .parent method use cheyam
		
	}

}
