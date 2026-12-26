package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1{
	@Override
    protected String foo() {
        C1 cb = new C1();
        String s = cb.foo();
        return s.substring(0, s.length() - 1);
    }
}
