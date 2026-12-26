package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
	@Override
	protected String foo() {
		String next = new C1().foo();
		return next.substring(0, next.length() - 1);
	}
}
