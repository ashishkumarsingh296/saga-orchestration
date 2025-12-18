package com.ashish.utils.mapper;

import com.ashish.entity.Booking;
import com.ashish.response.BookingResponse;

public class EntityToBookingResponseMapper {

    public static BookingResponse map(Booking booking) {
        return new BookingResponse(booking.getBookingCode(),
                booking.getStatus());
    }
}
