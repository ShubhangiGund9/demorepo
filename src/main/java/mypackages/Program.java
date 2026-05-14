package mypackages;


public class Program{

	public void Add() {
		int a=10,b=20,c;
		c=a+b;
		System.out.println("Add="+c);
	}
	public void Sub() {
		int a=10,b=20,c;
		c=a-b;
		System.out.println("Sub="+c);
	}
	
	public static void main(String[] args) {

		Program p =new Program();
		p.Add();

	}

}