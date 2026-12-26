package il.ac.tau.cs.software1.riddles.second;

import il.ac.tau.cs.software1.riddles.third.A3;

public class B2 extends A2{
	private int i2;
    
    public A2 getA(int i) {
        B2 a = new B2();
        a.i2 = i;
        return a;
    }

    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / (i2 + 1));
    }
}
