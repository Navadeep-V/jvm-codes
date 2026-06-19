package com.javaintrodution;

public class Movie {
	static String industryName;
	
	int movieId;
	String movieName;

	public static void main(String[] args) {
		Movie m=new Movie();
		m.movieId=101;
		m.movieName="pushpa";
		industryName = "tollywood";
		System.out.println(m.movieId);
		System.out.println(m.movieName);
		System.out.println(industryName);
		
		Movie m1=new Movie();
		m1.movieId=102;
		m1.movieName="RRR";
		m1.industryName="bollywood";
		System.out.println(m1.movieId);
		System.out.println(m1.movieName);
		System.out.println(m1.industryName);
		
		System.out.println(m.industryName);
	}

}
