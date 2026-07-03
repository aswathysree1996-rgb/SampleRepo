package superKeyword;

public class SuperVariableChild extends SuperVariableParent{
	String color = "Green";//creating variable in child class
public void print()
{
	System.out.println(super.color);//refering parent class variable using super keyword and printing
		System.out.println(color);//printing the variable
}
	public static void main(String[] args) {
		
		SuperVariableChild obj = new SuperVariableChild();
		obj.print();
	}

}
