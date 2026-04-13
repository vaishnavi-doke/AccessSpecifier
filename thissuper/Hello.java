package com.thissuper;

public class Hello {
	
	public Hello() {
		System.out.println("Hello Const");
		
	}
	int p=90;
	void show() {
		int p=70;
		System.out.println(this.p);
	}
	void m1() {
		System.out.println("Hello M1 ");
	}
	public static void main(String[] args) {
		Hello h=new Hello();
		h.show();
		System.out.println("Hello Const");
		
	}

}
