package basicprograms;

import java.util.Arrays;

public class sortIndexbased {

	public static void main(String[] args) {
		int arr[]= {5,6,1,2,8,4,3,0};
		int index[]=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			index[i]=i;
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[index[i]]>arr[index[j]]) {
					int temp=index[i];
					index[i]=index[j];
					index[j]=temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(index));

	}

}
