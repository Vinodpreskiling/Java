package comB;

class TicketBooking {
    int seats = 3;
    synchronized void bookSeat(int reqSeats) {
        if (seats >= reqSeats) {
            System.out.println(Thread.currentThread().getName() + " booked " + reqSeats);
            seats -= reqSeats;
        } else {
            System.out.println("Not enough seats");
        }
    }
}