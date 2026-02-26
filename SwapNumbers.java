package learnjava;

public class SwapNumbers{
	
	public static void main(String[] args) {
		int a = 2345;
		int b = 987;
		System.out.println("The given value of a is " +a);
		System.out.println("The given value of b is " +b);
		int s = a;
		a = b;
		b = s;
		System.out.println(" -----After Swapping-----");
		System.out.println(" The value of a is " +a);
		System.out.println("The value of b is " +b);
	}
}