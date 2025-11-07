package javaPractices;

import java.util.LinkedList;

public class LinkedListCharacterstics {
	
	public static void main(String[] args) {
		LinkedList<Integer> linkedlist = new LinkedList<Integer>();
		
		linkedlist.add(1);
		linkedlist.add(20);
		linkedlist.add(30);
		linkedlist.add(50);
		linkedlist.add(50);
		linkedlist.add(null);
		
		for(Integer i : linkedlist) {
			System.out.println(i);
		}
		
		for(int i=0;i<linkedlist.size();i++) {
			System.out.println(linkedlist.get(i));
		}
	}	}


