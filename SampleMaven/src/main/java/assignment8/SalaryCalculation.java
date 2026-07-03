package assignment8;

public class SalaryCalculation extends Employee
{
	double hra;
	double pf;
public void calculate()
{
	 hra = basicpay*5/100;
	 pf = basicpay*20/100;
}
}
