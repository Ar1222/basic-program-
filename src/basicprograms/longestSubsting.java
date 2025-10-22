package basicprograms;

public class longestSubsting {

	public static void main(String[] args) {
		String str="abcdabc";
		
		int start=0;
		int maxLen=0;
		int Lastseen[]=new int[256];
		
		for(int i=0;i<str.length();i++) {
			char curChar=str.charAt(i);
			if(Lastseen[curChar]>start) {
				start=Lastseen[curChar];
			}
			
			Lastseen[curChar]=i+1;
			maxLen=Math.max(maxLen, i+1 -start);
		}
       System.out.println(maxLen);
	}

}
