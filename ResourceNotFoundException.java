package com.hotelreservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomResponse {
    private Long id;
    private String roomNumber;
    private String type;
    private String description;
    private BigDecimal pricePerNight;
    private Integer capacity;
    private String amenities;
    private String imageUrl;
    private Boolean available;
}
