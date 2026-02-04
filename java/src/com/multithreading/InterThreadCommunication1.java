package com.multithreading;

class Resource {
	int i = 0;
	boolean status = false;

	synchronized void put(int i) throws InterruptedException {
		while (status) {
			wait();
		}
		this.i = i;
		System.out.println("PUT : " + i);
		status = true;
		notify();
	}

	synchronized void get() throws InterruptedException {
		while (!status) {
			wait();
		}
		System.out.println("GET : " + i);
		status = false;
		notify();
	}
}

class Producer implements Runnable {
	Resource r1;

	public Producer(Resource r1) {
		this.r1 = r1;
		Thread t1 = new Thread(this, "Producer");
		t1.start();
	}

	@Override
	public void run() {
		int i = 0;
		while (true) {

			try {
				r1.put(i++);
				Thread.sleep(500);
			} catch (InterruptedException ie) {
			}
		}
	}
}

class Product implements Runnable {
	@Override
	public void run() {

	}
}
class Consumer implements Runnable {
	Resource r1;
	Consumer(Resource r1) {
		this.r1 = r1;
		Thread t1 = new Thread(this, "Consumer");
		t1.start();
	}
	@Override
	public void run() {
		while (true) {
			try {
				r1.get();
				Thread.sleep(100);
			} catch (InterruptedException ie) {
			}
		}
	}
}
public class InterThreadCommunication1 {
	public static void main(String[] args) {
		System.out.println("main method started");
		Resource r1 = new Resource();
		Producer p1 = new Producer(r1);
		Consumer c1 = new Consumer(r1);
		System.out.println("main method ended");
	}
}
