package basicprograms;

public class ifprime {

	public static void main(String[] args) {
		int n=4;
		boolean isprime=true;
		if(n<=1){ isprime=false;}
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				isprime=false;
				break;
			}
			
		}
		if(isprime) {
			System.out.println("prime");
		}else {
			System.out.println(" not prime");
		}

	}

}
