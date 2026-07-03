package superKeyword;

public class SuperConstructorChild extends SuperConstructorParent
{

	public SuperConstructorChild()
	{
		super(5,5);//invoking [parent constructor
		System.out.println("This is child constructor");
	}
	
	public static void main(String[] args) {
	//invoking child constructor
		
		SuperConstructorChild obj = new SuperConstructorChild();//invoking child constructor
	}

}
