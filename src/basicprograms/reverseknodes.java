package basicprograms;

public class reverseknodes {
  public static void main(String args[]) {
	  int arr[]= {2,3,4,1,5,6,7};
	  int k=3;
	  int n=arr.length;
	  for(int i=0;i<n;i+=k) {
		  int left=i;
		  int right=Math.min(i+k-1, n-1);
		  
		  while(left<right) {
			  int temp=arr[left];
			  arr[left]=arr[right];
			  arr[right]=temp;
			  left++;
			  right--;
		  }
	  }
	 for(int i=0;i<n;i++) {
		 System.out.print(arr[i]);
	 }
  }
}
