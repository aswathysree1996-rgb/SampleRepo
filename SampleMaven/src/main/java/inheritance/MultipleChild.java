package inheritance;

public class MultipleChild implements MultipleParent1,MultipleParent2{
	
	public void Print()
	{
		System.out.println("Multiple Child ");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MultipleChild obj=  new MultipleChild();
		obj.display();
		obj.show();
		obj.Print();

	}

	@Override
	public void show() {
		System.out.println("Multiple inheritance method 2 from parent 2");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void display()
	{
		System.out.println("Multiple inheritance method 1from parent1");
		// TODO Auto-generated method stub
		
	}

}
