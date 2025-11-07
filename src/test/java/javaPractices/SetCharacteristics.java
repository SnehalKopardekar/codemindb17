package javaPractices;

import java.util.HashSet;
import java.util.Set;

public class SetCharacteristics {
	
	
	public static void main(String[] args) {
		
		Set<Integer> s1 = new HashSet<Integer>();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(50);
		s1.add(5);
		s1.add(null);
		s1.add(20);
		
		for(Integer i : s1) {
			System.out.println(i);
		}
		
	}

}
