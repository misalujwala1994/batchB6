package overriding;

public class child extends parent {
	
	public void home()
	{
		System.out.println("house is personal property");
	}
	
	public void home(String name)
	{
		System.out.println("my name is-->"+name);
	}
	
	
	public static void main(String[] args) {
		//runtime polymorphism /dynamic binding/method dispatch method 
		child c=new child();
		c.home();
		c.home("java");
		
		
		parent p =new parent();
		p.home();
		p.home("python");
		
		//creating object of child class and refering it to parent but
		//but method ib parent is overriden in child class, so which method will it call
		//1. method is parent
		//2.method  is child---ans
		
		parent p1=new child();
		p1.home();
		p1.home("javabasic");
		
		
		
		
		
		
		
		}

}
