package basicprograms;

public class secondLargestElement {

	public static void main(String[] args) {
	   int arr[]= {3,4,2,1,5};
	   
	   int max=Integer.MIN_VALUE;
	   int secMax=Integer.MAX_VALUE;
	   
	   for(int num:arr) {
		   if(max<num) {
			   secMax=max;
			   max=num;
		   }else if(secMax<num && num!=max) {
			   secMax=num;
		   }
		   if(secMax==Integer.MIN_VALUE) {
			   max=num;
		   }
	   }
	   System.out.println(secMax);

	}

}
