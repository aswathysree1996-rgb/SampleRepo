package interfaceexample;
// we need to transfer property from interface to class
//so use implements keyword
public class Child implements parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.display();//calling abstract method
		obj.print();
		obj.show();//calling normal method
		
		//reference creation
		//syntax:  interface name objname = new class name();
parent obj1= new Child();
obj1.display();
obj1.print();
//obj1.show();// ee show method kittila bcs only interface methodsne refernce use cheyt create akn pattu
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

	public void show()
	{
		System.out.println("Child class");//creating a normal method inside the class
	}

}
