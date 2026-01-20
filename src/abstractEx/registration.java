package abstractEx;

public class registration extends mandatory
{

	public void home()
	{
		System.out.println("home");
	}
	
	public void job()
	{
		System.out.println("job");
	}
	
	

	@Override
	public void gender() {
		// TODO Auto-generated method stub
		System.out.println("i am in username");
		
	}

	@Override
	public void email() {
		// TODO Auto-generated method stub
		System.out.println("i am in lastname"); 
		
	}
	
	public static void main(String[] args) {
		
		registration r=new registration();
		r.job();
		r.home();
		r.email();
		r.gender();
		r.username();
		r.lastname();
	

	}

	
}
