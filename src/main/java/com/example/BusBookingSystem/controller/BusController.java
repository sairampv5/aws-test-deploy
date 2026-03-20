package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.dto.BusDTO;
import com.example.BusBookingSystem.model.Bus;
import com.example.BusBookingSystem.service.BusService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BusController {

    @Autowired
    private BusService busService;

    // USER + ADMIN
    @GetMapping("/buses/search")
    public List<BusDTO> searchBuses(
            @RequestParam String source,
            @RequestParam String destination) {

        return busService.searchBuses(source, destination);
    }

    // ADMIN ONLY
    @PostMapping("/admin/buses")
    public Bus addBus(@Valid @RequestBody BusDTO busDTO) {
        return busService.addBus(busDTO);
    }
}
