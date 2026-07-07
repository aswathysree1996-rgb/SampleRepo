package abstraction;

public class Child extends Parent 
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.display();
		obj.print();

	}

	@Override//annotation
	public void display() {
		System.out.println("Overridemethod");
		
	}

}
