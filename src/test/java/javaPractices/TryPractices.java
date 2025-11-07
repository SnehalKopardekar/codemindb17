package javaPractices;
public class TryPractices {
	public static void main(String[] args) {
		parent p = new parent();
		p.add();
	}
public final void a() {
	System.out.println("This Method");
}
public void b() {
	System.out.println("No Method");
}

}
final class parent extends TryPractices{
	final int x=1000;
	public void add() {
		System.out.println(x);
	}
   // public final void a() {
	//System.out.println(12);   
  // }
}
