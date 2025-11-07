package javaPractices;

public class FinalKeywordUse {

	public static void main(String[] args) {
		FinalKeyword fk = new FinalKeyword();
		fk.add();
}
   public final void a() {
		System.out.println("This is Final Method");
	}
	public void b() {
		System.out.println("This is Not Final Method");
	}
}

final class FinalKeyword extends FinalKeywordUse{
	final int a=100;//it will be constant
	public void add() {
	System.out.println(a);
	//a=200; Once we assign value that time we can not modify bcoz its final variable
	//We are getting compile time error while changing value of final variable
	}
	
//public final void a() {} We will get compile time error cannot override final method
public void b() {}
}

//class FinalChild extends FinalKeyword{} We can not inherit final class

