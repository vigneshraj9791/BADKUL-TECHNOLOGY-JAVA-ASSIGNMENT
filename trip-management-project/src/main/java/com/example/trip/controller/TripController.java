
package com.example.trip.controller;

import com.example.trip.entity.Status;
import com.example.trip.entity.Trip;
import com.example.trip.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripService service;

    @PostMapping
    public Trip create(@Valid @RequestBody Trip trip) {
        return service.create(trip);
    }

    @GetMapping
    public Page<Trip> getAll(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) String sort) {
        return service.getAll(page, size, sort);
    }

    @GetMapping("/{id}")
    public Trip getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Trip update(@PathVariable Integer id, @Valid @RequestBody Trip trip) {
        return service.update(id, trip);
    }

    @DeleteMapping("/{id}")
    public Map<String,String> delete(@PathVariable Integer id) {
        service.delete(id);
        return Map.of("message", "Deleted");
    }

    @GetMapping("/search")
    public Page<Trip> search(@RequestParam String destination,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size) {
        return service.searchByDestination(destination, page, size);
    }

    @GetMapping("/filter")
    public Page<Trip> filterByStatus(@RequestParam Status status,
                                     @RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        return service.filterByStatus(status, page, size);
    }

    @GetMapping("/daterange")
    public List<Trip> betweenDates(@RequestParam String start, @RequestParam String end) {
        return service.getBetweenDates(LocalDate.parse(start), LocalDate.parse(end));
    }

    @GetMapping("/summary")
    public Map<String,Object> summary() {
        return service.summary();
    }
}
