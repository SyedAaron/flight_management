
package com.example.flightmanagement.controller;

import com.example.flightmanagement.dto.FlightDTO;
import com.example.flightmanagement.model.Flight;
import com.example.flightmanagement.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @GetMapping("/addFlight")
    public String addFlightForm(Model model) {
        model.addAttribute("flight", new FlightDTO());
        return "addFlight";
    }

    @PostMapping("/saveFlight")
    public String saveFlight(@Valid @ModelAttribute("flight") FlightDTO flightDTO,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            return "addFlight";
        }
        service.addFlight(flightDTO);
        return "redirect:/viewFlights";
    }

    @GetMapping("/viewFlights")
    public String viewFlights(Model model) {
        List<Flight> flights = service.viewFlights();
        model.addAttribute("flights", flights);
        return "viewFlights";
    }

    @GetMapping("/updateFlight/{id}")
    public String updateFlightForm(@PathVariable Long id, Model model) {
        Flight f = service.getById(id);
        FlightDTO dto = new FlightDTO();
        dto.setFlightId(f.getFlightId());
        dto.setFlightNumber(f.getFlightNumber());
        dto.setAirlineName(f.getAirlineName());
        dto.setSource(f.getSource());
        dto.setDestination(f.getDestination());
        dto.setPrice(f.getPrice());
        model.addAttribute("flight", dto);
        return "updateFlight";
    }

    @PostMapping("/updateFlight")
    public String updateFlight(@Valid @ModelAttribute("flight") FlightDTO flightDTO,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "updateFlight";
        }
        if (flightDTO.getFlightId() == null) {
            throw new IllegalArgumentException("Flight ID is required for update");
        }
        service.updateFlight(flightDTO.getFlightId(), flightDTO);
        return "redirect:/viewFlights";
    }

    @GetMapping("/deleteFlight/{id}")
    public String deleteFlight(@PathVariable Long id) {
        service.deleteFlight(id);
        return "redirect:/viewFlights";
    }

    // Optional JSON endpoints
    @ResponseBody
    @PostMapping("/api/addFlight")
    public Flight apiAddFlight(@RequestBody @Valid FlightDTO flightDTO) {
        return service.addFlight(flightDTO);
    }

    @ResponseBody
    @GetMapping("/api/viewFlights")
    public List<Flight> apiViewFlights() {
        return service.viewFlights();
    }

    @ResponseBody
    @PutMapping("/api/updateFlight/{id}")
    public Flight apiUpdateFlight(@PathVariable Long id, @RequestBody @Valid FlightDTO flightDTO) {
        return service.updateFlight(id, flightDTO);
    }

    @ResponseBody
    @DeleteMapping("/api/deleteFlight/{id}")
    public void apiDeleteFlight(@PathVariable Long id) {
        service.deleteFlight(id);
    }
}
