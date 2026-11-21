package cinema;

import cinema.model.*;
import cinema.services.BookingService;
import cinema.services.ScheduleService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
//TODO: add validations:
//  - Screening must be already scheduled when booking the Ticket
//  - Screenings for the same Room can't overlap
//  - Ticket for the Screening starting


public class Main {
    static void main() throws InterruptedException {
        Client client1 = new Client("Stefan", "stefan@gmail.com");
        Movie movie1 = new Movie("The Shining", 123);
        Room room1 = new Room(1, 10, 20);
        Screening screening1 = new Screening(movie1, new BigDecimal("30"), room1, LocalDateTime.of(2026, Month.DECEMBER, 1, 17, 0));
        Seat seat1 = new Seat(1, 5);

        ScheduleService scheduleService = new ScheduleService();
        scheduleService.addScreening(screening1);
        BookingService bookingService = new BookingService();

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 15; i++) {

            int run = i;
            executorService.submit(() -> {
                try {
                    bookingService.bookTicket(client1, screening1, seat1, TicketType.REGULAR);
                    System.out.println("Thread " + Thread.currentThread().getName() + " booked the ticket (at run " + run + ")");

                } catch (Exception e) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " refused (at run " + run +
                            "), because " + e.getMessage());
                }
            });

        }

        executorService.shutdown();
        executorService.awaitTermination(5, TimeUnit.SECONDS);
    }
}
