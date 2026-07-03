package polymorphism;

public class Child extends Parent {
	public void print(int a, int b)
	{
		int c= a-b;
		System.out.println(c);
		super.print(13, 2);//parent class method invoking using super keyword
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Child obj = new Child();
obj.print(10, 6);//child class method invoking
	}

}
