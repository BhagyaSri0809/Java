package com.multithreading;

public class TestDemo1 extends Thread{

	public static void main(String[] args) {
		System.out.println("main method started !");
		System.out.println(Thread.currentThread());
		TestDemo1 t1=new TestDemo1();
		t1.start();
		t1.setName("Bhagi");
		System.out.println(Thread.currentThread());
		
		for(int i=0;i<=20;i++) {
			System.out.println("main : "+i);
		}
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for(int i=0;i<=20;i++) {
			System.out.println("hello : "+i);
		}
	}

}
 