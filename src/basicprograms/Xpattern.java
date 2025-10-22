package basicprograms;

public class Xpattern {

	public static void main(String[] args) {
		String str="geeksforgeeks";
		Xpatter(str);

	}

	private static void Xpatter(String str) {
		int n=str.length();
		for(int i=0;i<n;i++) {
			StringBuilder line=new StringBuilder();
			for(int j=0;j<n;j++) {
				if(j==i || j==n-i-1) {
				line.append(str.charAt(j));
				}else {
					line.append(" ");	
				}
			}
			System.out.println(line);
		}
	}

}
