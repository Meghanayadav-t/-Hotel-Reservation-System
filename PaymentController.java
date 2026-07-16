package com.hotelreservation.repository;

import com.hotelreservation.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailableTrue();

    List<Room> findByTypeIgnoreCase(String type);

    boolean existsByRoomNumber(String roomNumber);

    @Query("""
        SELECT r FROM Room r
        WHERE r.available = true
        AND r.id NOT IN (
            SELECT b.room.id FROM Booking b
            WHERE b.status IN ('PENDING', 'CONFIRMED')
            AND b.checkIn < :checkOut
            AND b.checkOut > :checkIn
        )
        """)
    List<Room> findAvailableRoomsBetweenDates(LocalDate checkIn, LocalDate checkOut);
}
