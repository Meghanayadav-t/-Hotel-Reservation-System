package com.hotelreservation.repository;

import com.hotelreservation.entity.Booking;
import com.hotelreservation.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Booking> findAllByOrderByCreatedAtDesc();

    @Query("""
        SELECT COUNT(b) > 0 FROM Booking b
        WHERE b.room.id = :roomId
        AND b.status IN ('PENDING', 'CONFIRMED')
        AND b.checkIn < :checkOut
        AND b.checkOut > :checkIn
        """)
    boolean existsOverlappingBooking(Long roomId, LocalDate checkIn, LocalDate checkOut);

    List<Booking> findByStatus(BookingStatus status);
}
