package com.constructors;

public class book {
	
	int bookId;
	String bookName;
	String authorName;
	
	
	book(int bookId,String bookName,String authorName){
		this.bookId=bookId;
		this.authorName=authorName;
		this.bookName=bookName;
		
		
	}
	
	book(book b){
		
		System.out.println(" copy constructor");
		this.bookId= b.bookId;
		this.authorName= b.authorName;
		this.bookName= b.bookName;
		
	}

	public static void main(String[] args) {

		book b=new book(101," mind space"," jorghbosh");
		b.display();
		book b1=new book(b);
		b1.display();
		
	
	}

	
	void display() {
		System.out.println("***************************************");
		System.out.println(" book id is:"+bookId);
		System.out.println(" book name is:"+bookName);
		System.out.println(" author Name is: "+ authorName);
		System.out.println("***************************************");	
	}
	
	
}
