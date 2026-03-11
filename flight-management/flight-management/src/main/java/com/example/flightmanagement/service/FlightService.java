
package com.example.flightmanagement.service;

import com.example.flightmanagement.dto.FlightDTO;
import com.example.flightmanagement.model.Flight;
import com.example.flightmanagement.repository.FlightRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    private Flight toEntity(FlightDTO dto) {
        Flight f = new Flight();
        f.setFlightId(dto.getFlightId());
        f.setFlightNumber(dto.getFlightNumber());
        f.setAirlineName(dto.getAirlineName());
        f.setSource(dto.getSource());
        f.setDestination(dto.getDestination());
        f.setPrice(dto.getPrice());
        return f;
    }

    private FlightDTO toDTO(Flight f) {
        FlightDTO dto = new FlightDTO();
        dto.setFlightId(f.getFlightId());
        dto.setFlightNumber(f.getFlightNumber());
        dto.setAirlineName(f.getAirlineName());
        dto.setSource(f.getSource());
        dto.setDestination(f.getDestination());
        dto.setPrice(f.getPrice());
        return dto;
    }

    @Transactional
    public Flight addFlight(FlightDTO dto) {
        Flight entity = toEntity(dto);
        entity.setFlightId(null);
        return repository.save(entity);
    }

    @Transactional(readOnly = true)
    public List<Flight> viewFlights() {
        return repository.findAll();
    }

    @Transactional
    public Flight updateFlight(Long id, FlightDTO dto) {
        Flight existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found with id: " + id));

        existing.setAirlineName(dto.getAirlineName());
        existing.setSource(dto.getSource());
        existing.setDestination(dto.getDestination());
        existing.setPrice(dto.getPrice());
        return repository.save(existing);
    }

    @Transactional
    public void deleteFlight(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Flight getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found with id: " + id));
    }
}
