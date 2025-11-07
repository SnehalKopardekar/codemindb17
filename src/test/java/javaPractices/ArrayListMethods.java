package javaPractices;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListMethods {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> l1 = new ArrayList<Integer>();
		
		l1.add(10);
		l1.add(0,20);
		
		System.out.println(l1);
		
		ArrayList<Integer> l2 = new ArrayList<Integer>();
		
		l2.add(30);
		l2.add(40);
		//l2.addAll(l1);
	    l2.addAll(1,l1);	
		
		for(Integer i : l2) {
			System.out.println(i);
		}
		
		System.out.println("l2 contains= "+l2.contains(20));
		System.out.println("l2 contains= "+l2.contains(25));
		System.out.println("l2 contains= "+l2.containsAll(l1));
		System.out.println("l2 equals l2 = "+l2.equals(l2));
		System.out.println("l1 equals l1 = "+l2.equals(l1));
		
		System.out.println("Element from index 2 = " +l2.get(2));
		System.out.println("Index of 30 = "+l2.indexOf(30));
		
		System.out.println("L2 is empty = "+l2.isEmpty());
		
		l2.removeAll(l1);
		
		for(Integer i : l2) {
			System.out.println(i);
		}
		l2.add(10);
		l2.add(20);
		
		l2.set(2, 100);
		for(Integer i : l2) {
			System.out.println(i);
		}
		System.out.println("Size of list ="+l2.size());
		
		List<Integer>l3=l2.subList(0,2);
		
		for(Integer i : l3) {
			System.out.println(i);
		}
		
		Object [] a =l2.toArray();
		
		for(Object i : l2) {
			System.out.println((Integer)i);
		}
		
		l2.sort((o1,o2)->o1.compareTo(o2));//lambda expresssion
		for(Integer i : l2) {
			System.out.println(i);
		}
		
		Iterator<Integer> it = l2.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		
		
		
		
		
		
		

		
		
	}

}
