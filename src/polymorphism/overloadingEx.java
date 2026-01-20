package polymorphism;

public class overloadingEx {
	
	public void area()
	{
		System.out.println("area of square-->"+34);
	}
	
	public void area(int l,int b)
	{
		System.out.println("area of circle-->"+0.5*l*b);
	}
	
	public void area(int r)
	{
		System.out.println("area of triangle-->"+3.14*r*r);
	}
	
	
	public static void main(String[] args) {
		
		overloadingEx o=new overloadingEx();
		o.area();
		o.area(2, 3);
		o.area(3);
		}
}
//this is the ex of methodoverloading,static binding and compiletime polymorphism.