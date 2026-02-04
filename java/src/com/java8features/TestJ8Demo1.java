package com.java8features;

//In any interface, which consist of only one abstract method will consider as FI.
//In java to work with lambda expression we need FI's.
//Note without Functional interfaces, we cannot work with lambda expressions.
//why lambs expression : to provide functional programming in a more concise way, we need LE.


@FunctionalInterface
interface In1{
	public abstract void addition();
}

public class TestJ8Demo1 {
	public static void main(String[] args) {
		System.out.println("main method started ");
		
		In1 i1=() -> {
			int a=10;
			int b=20;
			System.out.println(a+b);
		};
		
		i1.addition();
		
	}
}
