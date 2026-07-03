package inheritance;

public class HerirachialChild1 extends HerirachialParent {
	
	public void child1()
	{
		System.out.println("Child 1");
	}

	public static void main(String[] args) {
		
		HerirachialChild1 obj = new HerirachialChild1();
		obj.parent();
		obj.child1();
	}

}
