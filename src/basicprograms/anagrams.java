package basicprograms;

public class anagrams {

	public static void main(String[] args) {
		String str1="silent";
		String str2="listan";
		int count[]=new int[26];
		if(str1.length()!=str2.length()) {
			System.out.println("Not an anagaram.");
			return;
		}
		for(int i=0;i<str1.length();i++) {
				count[str1.charAt(i) -'a']++;
				count[str2.charAt(i)-'a']--;
				
			}
		
		  
		for(int i:count) {
			if(i!=0) {
				System.out.println("Not anagrams");
				return ;
			}
		}
		System.out.println("anagrams");

	}

}
