package com.multithreading;

public class DeadLockDemo {

	static final Object pen = new Object();
	static final Object paper = new Object();

	public static void main(String[] args) {
		
		Thread t1=new Thread(()->{ 
			synchronized (pen) {
				System.out.println("Thread-1 locked PEN");
				
				try {
					Thread.sleep(100);
				}catch(Exception e){}
				synchronized (paper) {
					System.out.println("Thread-1 locked PAPER");
				}
			}
		});
		
		Thread t2=new Thread(()->{
			synchronized (paper){
				System.out.println("Thread-2 locked PAPER");
				
				try {
					Thread.sleep(100);
				}catch(Exception e) {}
				synchronized (pen) {
					System.out.println("Thread-2 locked PEN");
				}
			}
		});
		
		t1.start();
		t2.start();
	}

}


//Deadlock is a situation where threads are permanently blocked,
//each waiting for a resource held by another thread,
//due to circular dependency.



//DeadLock  	 threads wait forever
//Starvation	 threads never gets CPU/resource
//LiveLock 		 threads keep reacting but no progress






