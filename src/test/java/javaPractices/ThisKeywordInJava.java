package javaPractices;

public class ThisKeywordInJava {
	public static void main(String[] args) {
		ThisKeywordInJava thisKeywordInJava = new ThisKeywordInJava(10, 20);
		thisKeywordInJava.testAddition(5, 5);
		thisKeywordInJava.testThis();
		System.out.println("Object hashcode using reference variable = " + thisKeywordInJava.hashCode());

	}

	public ThisKeywordInJava(int num1, int num2) {
		System.out.println(num1 + num2);
	}

	public void testAddition(int n1, int n2) {
		System.out.println(n1 + n2);
	}

	public void testThis() {
		this.testAddition(10, 10);
		System.out.println("Object hashcode using this keyword =" + this.hashCode());
	}

}
