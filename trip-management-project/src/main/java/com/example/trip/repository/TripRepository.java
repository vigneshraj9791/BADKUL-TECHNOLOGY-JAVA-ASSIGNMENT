
package com.example.trip.repository;

import com.example.trip.entity.Trip;
import com.example.trip.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Integer> {
    Page<Trip> findByDestinationContainingIgnoreCase(String destination, Pageable pageable);
    Page<Trip> findByStatus(Status status, Pageable pageable);
    List<Trip> findByStartDateBetween(LocalDate start, LocalDate end);
}
