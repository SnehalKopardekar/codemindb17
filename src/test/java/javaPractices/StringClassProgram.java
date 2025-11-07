package javaPractices;

public class StringClassProgram {
	public static void main(String[] args) {
		/*String s1 = "Welcome to Pune";
		String s2 = "Maharastra";
		System.out.println(s1);
		
		char a = s1.charAt(3);
		
		System.out.println(a);
		System.out.println(s1.concat("  India"));
		String str = s1.concat(s2);
		System.out.println(str);
		
		boolean d = s1.contains(" to ");
		System.out.println(d);
		
		System.out.println(s1.endsWith("Wel"));
		System.out.println(s1.indexOf('w'));
		
	System.out.println(s1.indexOf('c',4));
	System.out.println("".isBlank());
	System.out.println(" ".isEmpty());*/
		
		String str = "Lonawala";
		
		/*for(int i=str.length()-1;i>=0;i--) {
			System.out.println(str.charAt(i));
		}*/
		
		/*for(char ch : str.toCharArray()) {
			System.out.println(ch);
		}*/
	int cnt=0;
	/*for(int i=0;i<str.length();i++) {
		if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u') {
		cnt=cnt+1;	
		}
	}
	System.out.println(cnt);*/
	
	/*for(int i=0;i<str.length();i++) {
		if(str.charAt(i)=='a') {
			cnt++;
		}
	}
	System.out.println(cnt);	*/
	
	String str1="LoNaVaLA";
	for(int i=0;i<str.length();i++) {
		if(Character.isUpperCase(str.charAt(i))) {
			cnt++;
		}
	}
	System.out.println(cnt);
	
	}

}
