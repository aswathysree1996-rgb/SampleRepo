package inheritance;

import accessModifiers.Access1;//access modifiers enn classil ninn access 1 enna class import cheyth edthu

public class Access3 extends Access1 {

	public static void main(String[] args) {
		Access1 obj3 = new Access1();//calling public 
		obj3.display();// only pblic method is visible in different package
Access3 obj4 = new Access3();//extending access 1 class and creating new obj for child class access 3
obj4.display();// child class obj invoking public method
obj4.display2();// child class obj invoking protected method
	}

}
