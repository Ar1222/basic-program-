package basicprograms;

public class maxElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int arr[]= {3,4,25,6,7};
       int max=arr[0],min=arr[0];
       for(int i=1;i<arr.length;i++) {
    	   if(arr[i]>max) {
    		   max=arr[i];
    	   }
    	   if(arr[i]<min) { min=arr[i];}
       }
       System.out.println(max +" "+ min);
	}

}
