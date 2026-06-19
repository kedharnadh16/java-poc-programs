package javaintro;

public class movie {
	
	static String industryName="tollywood";
	int movieId;
	String movieName;
	
	
	public static void main(String[] args) {
		movie m1=new movie();
		m1.movieId=101;
		m1.movieName="peddi";
		movie m2=new movie();
		m2.movieId=102;
		m2.movieName="og";
		movie m3=new movie();
		m3.movieId=103;
		m3.movieName="dragon";
		
		
		System.out.println(m1.movieId);
		System.out.println(industryName);
		System.out.println(m1.movieName);
		
		System.out.println(m2.movieId);
		System.out.println(industryName);
		System.out.println(m2.movieName);
		
		System.out.println(m3.movieId);
		System.out.println(industryName);
		System.out.println(m3.movieName);
		

	}
	}
