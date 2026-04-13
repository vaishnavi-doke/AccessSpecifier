package com.practice;

public class Private {
	private void test() {
		System.out.println("I am in private");
	}
	public static void main(String[] args) {
		Private pt=new Private();
		pt.test();
	}

}
