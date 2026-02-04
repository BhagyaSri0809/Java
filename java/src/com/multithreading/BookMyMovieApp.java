package com.multithreading;

class BookmySeat {
	int totalTickets = 10;

	synchronized void bookSeats(int seatCount) {
		if (seatCount <= totalTickets) {
			System.out.println("Booked successfully " + seatCount);
			totalTickets = totalTickets - seatCount;
			System.out.println("Reamining :" + totalTickets);
		} else {
			System.err.println("not available");
			System.err.println("remaining tickets you can book only :" + totalTickets);
		}
	}
}

public class BookMyMovieApp extends Thread {

	static BookmySeat bookMySeat;
	int seats;

	@Override
	public void run() {
		bookMySeat.bookSeats(seats);
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		bookMySeat = new BookmySeat();

		BookMyMovieApp b = new BookMyMovieApp();
		b.seats = 7;
		b.start();

		BookMyMovieApp a = new BookMyMovieApp();
		a.seats = 5;
		a.start();
	}

}
