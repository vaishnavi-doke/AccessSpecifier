package com.thissuper;

public class Hi extends Hello{
	
	
	void test() {
		System.out.println(super.p);
		super.m1();
	}
	public static void main(String[] args) {
		Hi h=new Hi();
		h.test();
	}

}
