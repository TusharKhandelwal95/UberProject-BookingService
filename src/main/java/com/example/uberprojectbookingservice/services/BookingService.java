package com.example.uberprojectbookingservice.services;


import com.example.uberprojectbookingservice.dto.CreateBookingDto;
import com.example.uberprojectbookingservice.dto.CreateBookingResponseDto;
import com.example.uberprojectentityservice.models.Booking;

public interface BookingService {
    public CreateBookingResponseDto createBooking(CreateBookingDto bookingDetails);
}
