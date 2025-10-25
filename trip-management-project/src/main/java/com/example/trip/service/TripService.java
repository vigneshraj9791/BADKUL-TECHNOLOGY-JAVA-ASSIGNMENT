
package com.example.trip.service;

import com.example.trip.dto.TripDTO;
import com.example.trip.entity.Status;
import com.example.trip.entity.Trip;
import com.example.trip.exception.ResourceNotFoundException;
import com.example.trip.repository.TripRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TripService {

    @Autowired
    private TripRepository repo;

    public Trip create(Trip trip) {
        validateDates(trip);
        return repo.save(trip);
    }

    public Page<Trip> getAll(int page, int size, String sort) {
        Sort s = Sort.by("id").ascending();
        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            if (parts.length==2) s = Sort.by(parts[0]).ascending();
            if (parts.length==2 && parts[1].equalsIgnoreCase("desc")) s = Sort.by(parts[0]).descending();
        }
        Pageable p = PageRequest.of(page, size, s);
        return repo.findAll(p);
    }

    public Trip getById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Trip not found with id " + id));
    }

    public Trip update(Integer id, Trip updated) {
        Trip existing = getById(id);
        validateDates(updated);
        BeanUtils.copyProperties(updated, existing, "id");
        return repo.save(existing);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public Page<Trip> searchByDestination(String destination, int page, int size) {
        return repo.findByDestinationContainingIgnoreCase(destination, PageRequest.of(page,size));
    }

    public Page<Trip> filterByStatus(Status status, int page, int size) {
        return repo.findByStatus(status, PageRequest.of(page,size));
    }

    public List<Trip> getBetweenDates(LocalDate start, LocalDate end) {
        return repo.findByStartDateBetween(start, end);
    }

    public Map<String,Object> summary() {
        long total = repo.count();
        Double min = repo.findAll().stream().mapToDouble(Trip::getPrice).min().orElse(0);
        Double max = repo.findAll().stream().mapToDouble(Trip::getPrice).max().orElse(0);
        Double avg = repo.findAll().stream().mapToDouble(Trip::getPrice).average().orElse(0);
        return Map.of("totalTrips", total, "minPrice", min, "maxPrice", max, "averagePrice", avg);
    }

    private void validateDates(Trip t) {
        if (t.getStartDate() == null || t.getEndDate() == null) throw new IllegalArgumentException("startDate and endDate required");
        if (!t.getEndDate().isAfter(t.getStartDate())) throw new IllegalArgumentException("endDate must be after startDate");
    }
}
