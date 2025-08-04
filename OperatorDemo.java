
public class OperatorDemo {

	public static void main(String[] args) {
		//arithmtic 
		int i=10;
		int j=5;
		
		int k =i+j;
		
		int l = i*j;
		int m =i/j;
		int n=i-j;
		System.out.println("Value of k:"+k);
		System.out.println("Value of l:"+l);
		System.out.println("Value of m:"+m);
		System.out.println("Value of n:"+n);
		
		int p= i%j;
		System.out.println("Value of p:"+p);
		//relational operators
		
		boolean b=i>j;
		System.out.println("Value of b:"+b);
		boolean b1= i==j;
		System.out.println("Value of b1:"+b1);
		
		//logical operator
		boolean b2 = (i>j)||(k>20);
		System.out.println("Value of b2:"+b2);
		//pre increment
		int x = ++i;
		System.out.println("Value of x:"+x);
		System.out.println("Value of i:"+i);
		//post increment
		int y=j++;
		System.out.println("Value of y:"+y);
		System.out.println("Value of j:"+j);
		//ternary operator
		
		String s = j>i?"Larger":"smaller";
		System.out.println("Value of s:"+s);
		
		
	}

}
