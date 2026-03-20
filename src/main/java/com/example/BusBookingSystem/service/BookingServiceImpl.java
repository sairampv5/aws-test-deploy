package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.PassengerDTO;
import com.example.BusBookingSystem.dto.requestdto.BookingRequestDTO;
import com.example.BusBookingSystem.dto.responsedto.BookingResponseDTO;
import com.example.BusBookingSystem.exception.InvalidBookingException;
import com.example.BusBookingSystem.exception.ResourceNotFoundException;
import com.example.BusBookingSystem.exception.SeatNotAvailableException;
import com.example.BusBookingSystem.model.*;
import com.example.BusBookingSystem.repository.BookingRepository;
import com.example.BusBookingSystem.repository.BusRepository;
import com.example.BusBookingSystem.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService{
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BusRepository busRepository;

    @Transactional
    @Override
    public BookingResponseDTO bookTicket(BookingRequestDTO request, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Bus bus = busRepository.findById(request.getBusId())
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found"));

        if (bus.getAvailableSeats() < request.getSeatsBooked()) {
            throw new SeatNotAvailableException("Not enough seats available");
        }

        // Reduce seats
        bus.setAvailableSeats(bus.getAvailableSeats() - request.getSeatsBooked());

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setBus(bus);
        booking.setSeatsBooked(request.getSeatsBooked());
        booking.setBookingStatus(BookingStatus.BOOKED);

        // Map passengers
        List<Passenger> passengers = request.getPassengers().stream().map(p -> {
            Passenger passenger = new Passenger();
            passenger.setName(p.getName());
            passenger.setAge(p.getAge());
            passenger.setBooking(booking);
            return passenger;
        }).toList();

        booking.setPassengers(passengers);

        Booking saved = bookingRepository.save(booking);

        return mapToDTO(saved);
    }

    @Transactional
    @Override
    public void cancelBooking(Long bookingId, String username) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        //SECURITY CHECK
        if (!booking.getUser().getUsername().equals(username)) {
            throw new InvalidBookingException("You are not authorized to cancel this booking");
        }

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new InvalidBookingException("Booking already cancelled");
        }

        // Restore seats
        Bus bus = booking.getBus();
        bus.setAvailableSeats(bus.getAvailableSeats() + booking.getSeatsBooked());

        booking.setBookingStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
    }

    @Override
    public List<BookingResponseDTO> getBookingsByUsername(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private BookingResponseDTO mapToDTO(Booking booking) {

        List<PassengerDTO> passengers = booking.getPassengers()
                .stream()
                .map(p -> new PassengerDTO(p.getName(), p.getAge()))
                .toList();

        return new BookingResponseDTO(
                booking.getId(),
                booking.getBus().getBusName(),
                booking.getBus().getBusNumber(),
                booking.getBus().getSource(),
                booking.getBus().getDestination(),
                booking.getSeatsBooked(),
                booking.getBookingStatus(),
                passengers
        );
    }
}
