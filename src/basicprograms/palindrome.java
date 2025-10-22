package basicprograms;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   String str="aba";
   
   StringBuilder sb=new StringBuilder(str);
   String rev=sb.reverse().toString();
   if(str.equals(rev)) {
	   System.out.print("Palindrome");
   }else {
	   System.out.print(" Not a Palindrome");
   }
	}

}
