package com.gridnine.testing.services;

import com.gridnine.testing.models.Flight;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public interface FlightFilter {

    List<Flight> departureBefore(List<Flight> flightList, LocalDateTime localDateTime);

    List<Flight> flightWithInvalidSegments(List<Flight> flightList);

    List<Flight> timeOnGroundLessThan(List<Flight> flightList, Duration duration);
}
