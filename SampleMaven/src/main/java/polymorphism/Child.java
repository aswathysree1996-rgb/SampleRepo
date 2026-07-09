package polymorphism;

public class Child extends Parent
{
	public void print(int a, int b)//child method here same method name is used in child and parent class but inside the method action is different
	{
		int c= a-b;
		System.out.println(c);
		super.print(13, 2);//parent class method invoking using super keyword then only parent method will work
	}

	public static void main(String args[])
	{
		
Child obj = new Child();
obj.print(10, 6);//child class method invoking

	}

}
