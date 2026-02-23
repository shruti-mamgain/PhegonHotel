package com.phegondev.PhegonHotel.repo;

import com.phegondev.PhegonHotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("SELECT DISTINCT r.roomType FROM Room r") // JPQL (Java Persistence Query Language)
    List<String> findDistinctRoomTypes();

    // This query finds rooms that are available (not booked) for a specific date
    // range and room type.

    @Query("SELECT r FROM Room r WHERE r.roomType LIKE %:roomType% AND r.id NOT IN (SELECT bk.room.id FROM Booking bk WHERE"
            +
            "(bk.checkInDate <= :checkOutDate) AND (bk.checkOutDate >= :checkInDate))")
    List<Room> findAvailableRoomsByDatesAndTypes(LocalDate checkInDate, LocalDate checkOutDate, String roomType);

    @Query("SELECT r FROM Room r WHERE r.id NOT IN (SELECT b.room.id FROM Booking b)")
    List<Room> getAllAvailableRooms();
}

// LIKE %:roomType%:

// % = wildcard (matches any characters)
// Allows substring matching
// Example: "Deluxe" matches "Deluxe Suite", "Super Deluxe", "Deluxe Room"