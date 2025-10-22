package basicprograms;

public class duplicates {

	public static void main(String[] args) {
		int arr[]= {2,2,3,4,5,3,6,6};
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=i+1;j<arr.length;j++) {
			if(arr[i]==arr[j]) {
				System.out.print(arr[i] +" ");
			}
		}
	}

}
}
