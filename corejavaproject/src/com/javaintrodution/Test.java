package com.javaintrodution;

public class Test {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalized called");

	}

	public static void main(String[] args) {
		Test t1 = new Test();
		Test t2 = new Test();
		Test t4 = new Test();
		t1=null;
		
		System.gc();
		System.out.println("welcome");

	}

}
