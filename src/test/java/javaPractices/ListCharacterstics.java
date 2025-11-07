package javaPractices;

import java.util.ArrayList;
import java.util.List;

public class ListCharacterstics {
public static void main(String[] args) {
	
	List<Integer> l = new ArrayList<Integer>();
	
	l.add(20);
	l.add(30);
	l.add(50);
	l.add(50);
	l.add(null);
	
for(Integer i : l) {
	System.out.println(i);
}
	
	
	
	
}
}
