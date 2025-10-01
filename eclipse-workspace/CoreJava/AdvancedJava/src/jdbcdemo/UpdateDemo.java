package jdbcdemo;

public class UpdateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Candidates c1 = new Candidates();
		
		System.out.println("**************Update Candidate Details****************");
		
		try
		{
			c1.getConnection();
			c1.UpdateCandidate();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
