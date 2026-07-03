package inheritance;

public class MultilevelChild extends MultilevelParent {

	public void child()
	{
		System.out.println("This is childclass");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultilevelChild obj = new MultilevelChild();
		obj.parent();
		obj.child();
		obj.grandParent();
	}

}
