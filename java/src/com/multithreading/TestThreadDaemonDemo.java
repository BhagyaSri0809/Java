package com.multithreading;

public class TestThreadDaemonDemo extends Thread {

	@Override
	public void run() {
		for (int i = 0; i <= 2; i++) {
			System.out.println("Child : " + i);
		}
	}

	public static void main(String[] args) {
		System.out.println("Main method started ");

		TestThreadDaemonDemo t1 = new TestThreadDaemonDemo();
		t1.setDaemon(true);
		t1.start();
		System.out.println(t1.isDaemon());

		for (int i = 0; i <= 2; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("Main method ended");
	}

}
