package interfaceexample;
// we need to transfer property from interface to class
//so use implements keyword
public class Child implements parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.display();
		obj.print();

	}

	@Override
	public void print() {
		System.out.println("interface bydefault abstarct method1");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void display() {
		System.out.println("interface bydefault abstarct method2");
		// TODO Auto-generated method stub
		
	}

}
