package basicprograms;

import java.util.Arrays;

public class sort {

	public static void main(String[] args) {
		int arr[]= {8,1,6,3,4};
		
		Arrays.sort(arr);
		int n=arr.length;
		int result[]=new int[n];
		int left=0;
		int right=n-1;
		int index=0;
		
		while(left<=right) {
			if(index<n ) {
				result[index++]=arr[right--];
			}
			if(index<n) {
				result[index++]=arr[left++];
			}
			
		}
		System.out.println(Arrays.toString(result));
	}

}
