package com.gridnine.testing.services;

import com.gridnine.testing.models.Flight;
import com.gridnine.testing.models.Segment;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FlightFilterImpl implements FlightFilter {
    @Override
    public List<Flight> departureBefore(List<Flight> flightList, LocalDateTime localDateTime) {
        return flightList.stream()
                .filter(flight -> flight.getSegments().stream()
                        .noneMatch(segment -> segment.getDepartureDate().isBefore(localDateTime)))
                .collect(Collectors.toList());
    }

    @Override
    public List<Flight> flightWithInvalidSegments(List<Flight> flightList) {
        return flightList.stream()
                .filter(flight -> flight.getSegments().stream()
                        .noneMatch(segment -> segment.getArrivalDate().isBefore(segment.getDepartureDate())))
                .collect(Collectors.toList());
    }

    @Override
    public List<Flight> timeOnGroundLessThan(List<Flight> flightList, Duration duration) {
        return flightList.stream()
                .filter(flight -> calculateTotalGroundTime(flight).compareTo(duration) >= 0)
                .collect(Collectors.toList());
    }

    private Duration calculateTotalGroundTime(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() < 2) {
            return Duration.ZERO;
        }

        return IntStream.range(0, segments.size() - 1)
                .mapToObj(index -> Duration.between(segments.get(index).getArrivalDate(), segments.get(index + 1).getDepartureDate()))
                .reduce(Duration.ZERO, Duration::plus);
    }
}
