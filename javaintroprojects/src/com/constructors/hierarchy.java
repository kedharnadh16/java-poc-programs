package com.constructors;



class animal{
	String  name;
	String clr;

	
	
	
	animal(){//no arg constructor called
		System.out.println("  no arg animal construtor called"); 
		
	}
	
}

class dog extends animal{
	dog(){
		System.out.println(" no arg dog constructor");
	}
	
}


class mammal extends animal{
	mammal(){
		System.out.println(" no arg mammal constructor");
	}
	
	
	
}

public class hierarchy {

	public static void main(String[] args) {
	
		dog d=new dog();
		mammal m=new mammal();
	
		
		
		
		
		
	
	}

	void animalinfo() {
		System.out.println();
	}
}
