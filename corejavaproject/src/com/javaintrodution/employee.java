package com.javaintrodution;

public class employee {
	static String instuation  = "vcube";
	int emp_id;
	String e_name;
	int salary;
	String dept;

	public static void main(String[] args) {
		employee e = new employee();
		System.out.println(instuation);
		System.out.println("employee details");
		System.out.println("**********************************");
		e.emp_id = 001;
		e.e_name = "abcd";
		e.salary = 52000;
		e.dept = "techinacal";
		System.out.println("employee id :" + e.emp_id);
		System.out.println("employee name:" + e.e_name);
		System.out.println("employee salary:" + e.salary);
		System.out.println("employee dept:" + e.dept);

		System.out.println("**********************************");
		e.emp_id = 002;
		e.e_name = "bcde";
		e.salary = 52020;
		e.dept = "Non techinacal";
		System.out.println("employee id :" + e.emp_id);
		System.out.println("employee name:" + e.e_name);
		System.out.println("employee salary:" + e.salary);
		System.out.println("employee dept:" + e.dept);

		System.out.println("**********************************");
		
		

	}

}
