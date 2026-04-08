package Login;

public interface TestDemo 
{//1.7......1.8///1.9.....private
	static void m1()
	{
		System.out.println("hello");
	}
	
	default void m2()
	{
		System.out.println("by");
	}
	private void m3()
	{
		System.out.println("java");
	}
	public static void main(String[] args) {
		m1();
	}

}
