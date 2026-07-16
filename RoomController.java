package com.hotelreservation.config;

import com.hotelreservation.entity.Role;
import com.hotelreservation.entity.Room;
import com.hotelreservation.entity.User;
import com.hotelreservation.repository.RoomRepository;
import com.hotelreservation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Seeds an initial admin account and a handful of sample rooms so the app is usable
 * immediately after first run. Safe to leave in for local/dev use; guard or remove
 * before a real production deploy if you don't want default credentials to exist.
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedRooms();
    }

    private void seedAdmin() {
        if (userRepository.existsByEmail("admin@hotel.com")) {
            return;
        }
        User admin = User.builder()
                .name("Hotel Admin")
                .email("admin@hotel.com")
                .password(passwordEncoder.encode("Admin@123"))
                .phone("0000000000")
                .role(Role.ROLE_ADMIN)
                .build();
        userRepository.save(admin);
        System.out.println(">>> Seeded default admin: admin@hotel.com / Admin@123 (change this password!)");
    }

    private void seedRooms() {
        if (roomRepository.count() > 0) {
            return;
        }

        roomRepository.save(Room.builder()
                .roomNumber("101").type("Single")
                .description("A cozy single room perfect for solo travelers, with a work desk and city view.")
                .pricePerNight(new BigDecimal("59.00")).capacity(1)
                .amenities("Free WiFi, Air Conditioning, TV, Work Desk")
                .imageUrl("https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=800")
                .available(true).build());

        roomRepository.save(Room.builder()
                .roomNumber("205").type("Double")
                .description("Spacious double room with a queen bed, ideal for couples or business travelers.")
                .pricePerNight(new BigDecimal("99.00")).capacity(2)
                .amenities("Free WiFi, Mini Bar, Air Conditioning, TV, Balcony")
                .imageUrl("https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=800")
                .available(true).build());

        roomRepository.save(Room.builder()
                .roomNumber("310").type("Deluxe")
                .description("A deluxe room with premium furnishings, a lounge area, and panoramic views.")
                .pricePerNight(new BigDecimal("149.00")).capacity(3)
                .amenities("Free WiFi, Mini Bar, Air Conditioning, Smart TV, Balcony, Bathtub")
                .imageUrl("https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800")
                .available(true).build());

        roomRepository.save(Room.builder()
                .roomNumber("401").type("Suite")
                .description("Our signature suite with a separate living area, king bed, and skyline views.")
                .pricePerNight(new BigDecimal("249.00")).capacity(4)
                .amenities("Free WiFi, Mini Bar, Air Conditioning, Smart TV, Jacuzzi, Living Room, Room Service")
                .imageUrl("https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800")
                .available(true).build());

        roomRepository.save(Room.builder()
                .roomNumber("112").type("Single")
                .description("Compact and efficient single room with garden views, great value for short stays.")
                .pricePerNight(new BigDecimal("49.00")).capacity(1)
                .amenities("Free WiFi, Air Conditioning, TV")
                .imageUrl("https://images.unsplash.com/photo-1595576508898-0ad5c879a061?w=800")
                .available(true).build());

        roomRepository.save(Room.builder()
                .roomNumber("502").type("Presidential Suite")
                .description("The pinnacle of luxury - a full-floor suite with private terrace and butler service.")
                .pricePerNight(new BigDecimal("499.00")).capacity(6)
                .amenities("Free WiFi, Private Terrace, Butler Service, Jacuzzi, Full Kitchen, Smart TV")
                .imageUrl("https://images.unsplash.com/photo-1582719508461-905c673771fd?w=800")
                .available(true).build());

        System.out.println(">>> Seeded 6 sample rooms");
    }
}
