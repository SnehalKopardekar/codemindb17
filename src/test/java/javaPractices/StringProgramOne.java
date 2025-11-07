package javaPractices;

public class StringProgramOne {
	
	public static void main(String[] args) {
		
		String s ="Welcome to codedisha";
		
		//number of character from string
		System.out.println(s.length());
		
		//welcome
		//to
		//codedisha
		
		String a[]=s.split(" ");
		System.out.println(a.length);
		
		//ahsidedoc ot emoclew
		
		/*for(int i = s.length()-1;i>=0;i--) {
			{
				System.out.print(s.charAt(i));
			}*/
		//emoclew ot ahsidedoc
			
		/*for(int i=0;i<a.length;i++) 
		{
            String ss =a[i];
			for(int j=ss.length()-1;j>=0;j--) {
				System.out.print(ss.charAt(j));
			}
			System.out.print(" ");
			
		}*/
		
		String s1 = "1234%TYrtr23";
		//1+2+2+4+2+3=15;
		int sum =0;
		String s2 = s1.replaceAll("[^0-9]","");
		/*for(int i=0;i<s2.length();i++) {
			char c = s2.charAt(i);
			int n = Integer.parseInt(String.valueOf(c));
			sum = sum +n;
		}
		System.out.println(sum);
		*/
		
		/*char aa[] = s.toCharArray();
		int count ;
		String counter ="";
		//Welcome to codedisha
		for(int i=0;i<aa.length;i++) {
			if(!(counter.contains(String.valueOf(aa[i])))) {
			count =1;
			for(int j=i+1;j<aa.length;j++) {
				if(aa[i]==aa[j]) {
					count++;
				}
			}
		System.out.println(aa[i]+" = "+count);	
		counter=counter+aa[i];
		}*/
		
		String s4 ="bkg4579hfjh*)_(_&_$^#%^";
		
		System.out.println(s4.replaceAll("[^a-z]","").length());
		System.out.println(s4.replaceAll("[0-9a-zA-Z]","").length());
		System.out.println(s4.replaceAll("[^0-9]","").length());
		
		//palidrom
	    String s5 ="madam";
	    String s6 ="";
	    
	    for(int i=s5.length()-1;i>=0;i--) {
	    	s6=s6+s5.charAt(i);
	    	
	    }
	    if(s5.equals(s6)) {
	    	System.out.println("Given String "+s5 +" is Palidrom");
	    }
	    else {
	    	System.out.println("Given String "+s5 +" is not Palidrom");
	    }
	    
		}	
		}
	

