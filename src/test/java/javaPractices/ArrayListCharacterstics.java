package javaPractices;

import java.util.ArrayList;

public class ArrayListCharacterstics {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> arraylist = new ArrayList<Integer>();
		
		arraylist.add(1);
		arraylist.add(20);
		arraylist.add(30);
		arraylist.add(50);
		arraylist.add(50);
		arraylist.add(null);
		
		for(Integer i : arraylist) {
			System.out.println(i);
		}
		
		for(int i=0;i<arraylist.size();i++) {
			System.out.println(arraylist.get(i));
		}
	}

}
