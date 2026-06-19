package com.javaintrodution;

public class demo {
	static demo d = new demo();

	static void method1() {
		System.out.println("method 1 called");
		method2(10);
		d.method3();

	}

	static void method2(int a) {
		System.out.println("method 2 called:" + a);

	}

	static void method6() {
		System.out.println("method 6 called");

	}

	void method3() {
		System.out.println("method 3 called");
		method4();
		method6();

	}

	void method4() {
		System.out.println("method 4 called");

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();

	}

}
