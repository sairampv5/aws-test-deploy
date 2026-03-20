package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.BusDTO;
import com.example.BusBookingSystem.model.Bus;

import java.util.List;

public interface BusService {
    List<BusDTO> searchBuses(String source, String destination);

    Bus addBus(BusDTO busDTO);
}
