package com.multithreading;

public class ThreadSleepDemo extends Thread {

	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			try {
				Thread.sleep(1000);
				System.out.println("i am lazy thread");
			} catch (InterruptedException e) {
				System.out.println("i got interrupted ");
			}

//			System.out.println("Child : " + i);
		}
	}

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started ");

		ThreadSleepDemo t1 = new ThreadSleepDemo();
		t1.start();

//		for (int i = 0; i <= 10; i++) {
//			System.out.println("main :" + i);
//		}
		System.out.println("main method ended ");
	}

}
