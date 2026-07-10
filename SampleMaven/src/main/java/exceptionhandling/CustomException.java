package exceptionhandling;

public class CustomException {

	public static void main(String[] args) throws VotingException {
		
		int age =9;
		if(age>=18)
		{
			System.out.println("Eligible for voting");
		}

		else
		{
			throw new VotingException("age under 18!");
		}

	}

}
