package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.BusDTO;
import com.example.BusBookingSystem.exception.BusNotFoundException;
import com.example.BusBookingSystem.model.Bus;
import com.example.BusBookingSystem.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusServiceImpl implements BusService{
    @Autowired
    private BusRepository busRepository;

    @Override
    public List<BusDTO> searchBuses(String source, String destination) {

        List<Bus> buses = busRepository.findBySourceAndDestination(source, destination);

        if (buses.isEmpty()) {
            throw new BusNotFoundException("No buses found for the route: " + source + " to " + destination);
        }

        return buses.stream().map(bus -> new BusDTO(
                bus.getBusName(),
                bus.getBusNumber(),
                bus.getSource(),
                bus.getDestination(),
                bus.getTotalSeats(),
                bus.getAvailableSeats(),
                bus.getFare()
        )).toList();
    }

    @Override
    public Bus addBus(BusDTO dto) {

        Bus bus = new Bus();
        bus.setBusName(dto.getBusName());
        bus.setBusNumber(dto.getBusNumber());
        bus.setSource(dto.getSource());
        bus.setDestination(dto.getDestination());
        bus.setTotalSeats(dto.getTotalSeats());
        bus.setAvailableSeats(dto.getTotalSeats());
        bus.setFare(dto.getFare());

        return busRepository.save(bus);
    }
}
