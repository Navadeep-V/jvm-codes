package com.javaintrodution;

public class Student {
	static void write() {
		System.out.println("student can write");
		read();
	}

	static void read() {
		System.out.println("student can read");
	}

	void dance() {
		System.out.println("some student can dance");
		
	}

	void sing() {
		System.out.println("some student can sing");
		System.out.println();
	}

	void main() {
		write();
		dance();
	}

}
