package basicprograms;

import java.util.Arrays;

public class evenODD {
	public static void main(String[] args) {
		int arr[]= {10,3,5,12,17,22,19,20};
		int EvenC=0,OddC=0;
		for(int num:arr) {
			if(num%2==0) {
				EvenC++;
			}else {
				OddC++;
			}
		}
		int []Even =new int[EvenC];
		int []Odd =new int[OddC];
		int e=0,o=0;
		for(int num:arr) {
			if(num%2==0) {
				Even[e++]=num;
			}else {
				Odd[o++]=num;
			}
		}
		
		System.out.println(Arrays.toString(Even));
		System.out.println(Arrays.toString(Odd));
	}
}
