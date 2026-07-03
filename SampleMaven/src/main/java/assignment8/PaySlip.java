package assignment8;

public class PaySlip extends SalaryCalculation {
double totalsalary;
public void display()
{
	totalsalary= basicpay + hra + bonus - pf - deduction;
	System.out.println(" SALARY SLIP");
	System.out.println("Basic Pay : "+ basicpay);
	System.out.println("PF :" +pf);
	System.out.println("BONUS :" +bonus);
	System.out.println("HRA :"+hra);
	System.out.println("Deduction :" + deduction);
System.out.println("Total Salary: "+ totalsalary);
}
	public static void main(String[] args) {
	


PaySlip obj = new PaySlip();
obj.calculate();

obj.display();

	}

}
