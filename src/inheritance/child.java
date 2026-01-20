package inheritance;

public class child extends parent {
	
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
	    c.play();
		c.homework();
		c.job();
		c.paybills();
		c.farm();
		c.farmhouse();
		
		parent p=new parent();
		p.job();
		p.paybills();
		p.farm();
		p.farmhouse();
		
		grandparent g=new grandparent();
		g.farm();
		g.farmhouse();
		
		parent p1 =new child(); //upcasting method
		p1.job(); 
		p1.paybills();
		p1.farm();
		p1.farmhouse();
		
	//child c1=(child) new parent();
	parent p2=new child();//downcasting method
	child c1=(child) p2;
	c1.farm();
	c1.farmhouse();
	c1.job();
	c1.homework();      //downcasting format=parent p =new child();
	c1.paybills();     //child c=(child)p2;
	c1.paybills();
		
		
		

	}

}
