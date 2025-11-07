package javaPractices;
public class WrapperClass {

	public static void main(String[] args) {
		
		int a = 30;
		Integer obj1 = a;
		System.out.println(a);
		
		Integer obj2 = 60;
		int b = obj2;
		System.out.println(b);
		
		String str ="123456";
		Integer obj3 = Integer.parseInt(str);
		System.out.println(obj3);
		
		int i =100;
		Integer d = Integer.valueOf(i);
		System.out.println(d);
		
		char c = 'C';
		Character cc = Character.valueOf(c);
		System.out.println(cc);
	}
}
