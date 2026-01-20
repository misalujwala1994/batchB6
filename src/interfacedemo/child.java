package interfacedemo;

public class child extends parent implements kaka1,kaka2 {
	
	public void play()
	{
		System.out.println("play");
	}
	
	public void homework()
	{
		
		System.out.println("homework");
	}
	
	
	
	

	public static void main(String[] args) {
		child c=new child();
		c.homework();
		c.play();
		c.job();
		c.paybills();
		c.farm();
		c.farmhouse();
		c.kaka1property();
		c.kaka2property();

	}

	@Override
	public void kaka2property() {
		System.out.println(sys);
		
	}

	@Override
	public void kaka1property() {
		System.out.println(sys);
		
	}

}
