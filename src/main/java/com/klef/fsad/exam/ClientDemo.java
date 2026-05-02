package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) {
        insertBookings();
        displayAllBookings();
        displayBookingsByStatus("CONFIRMED");
        System.exit(0);
    }

    @Transactional
    public void insertBookings() {
        Booking booking1 = new Booking("B001", "Alice Johnson", LocalDate.of(2026, 5, 10), "CONFIRMED", "555-0101");
        Booking booking2 = new Booking("B002", "Bob Kumar", LocalDate.of(2026, 5, 12), "PENDING", "555-0202");
        Booking booking3 = new Booking("B003", "Charlotte Lee", LocalDate.of(2026, 5, 15), "CONFIRMED", "555-0303");

        entityManager.persist(booking1);
        entityManager.persist(booking2);
        entityManager.persist(booking3);

        System.out.println("Inserted 3 Booking records using persistent objects.");
    }

    public void displayAllBookings() {
        TypedQuery<Booking> query = entityManager.createQuery("FROM Booking", Booking.class);
        List<Booking> bookings = query.getResultList();

        System.out.println("\nAll Booking records (HQL without WHERE clause):");
        bookings.forEach(booking -> System.out.println(formatBooking(booking)));
    }

    public void displayBookingsByStatus(String status) {
        TypedQuery<Booking> query = entityManager.createQuery("FROM Booking b WHERE b.status = ?1", Booking.class);
        query.setParameter(1, status);
        List<Booking> bookings = query.getResultList();

        System.out.println("\nBookings retrieved using HQL positional parameter for status='" + status + "':");
        bookings.forEach(booking -> System.out.println(formatBooking(booking)));
    }

    private String formatBooking(Booking booking) {
        return String.format("Booking[id=%s, name=%s, date=%s, status=%s, phone=%s]",
                booking.getId(), booking.getName(), booking.getDate(), booking.getStatus(), booking.getPhone());
    }
}
