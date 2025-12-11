package com.gridnine.testing.services;

import com.gridnine.testing.models.Flight;
import com.gridnine.testing.utils.FlightBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class FlightFilterImplTest {

    FlightFilterImpl flightFilter = new FlightFilterImpl();
    LocalDateTime now = LocalDateTime.now();

    @Test
    void test_departure_before_1() {  //  Flight filtered
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.minusHours(1), now.plusHours(2)));
        List<Flight> filteredFlights = flightFilter.departureBefore(flights, now);
        assertTrue(filteredFlights.isEmpty());
    }

    @Test
    void test_departure_before_2() {  //  Flight not filtered
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2)));
        List<Flight> filteredFlights = flightFilter.departureBefore(flights, LocalDateTime.now());
        assertFalse(filteredFlights.isEmpty());
    }

    @Test
    void test_departure_before_3() {  //  One flight filtered
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2)));
        flights.add(FlightBuilder.createFlight(now.minusHours(1), now.plusHours(2)));
        List<Flight> filteredFlights = flightFilter.departureBefore(flights, LocalDateTime.now());
        assertEquals(1, filteredFlights.size());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "testData.csv")
        //  Loading data from csv file
    void test_flight_with_invalid_segments_1(String departure, String arrival, boolean incorrectSegmentsExpected) {
        List<Flight> flights = new ArrayList<>();
        LocalDateTime departureTime = LocalDateTime.parse(departure);
        LocalDateTime arrivalTime = LocalDateTime.parse(arrival);

        flights.add(FlightBuilder.createFlight(departureTime, arrivalTime));
        List<Flight> filteredFlights = flightFilter.flightWithInvalidSegments(flights);
        assertEquals(incorrectSegmentsExpected, filteredFlights.isEmpty());
    }

    @Test
    void test_time_on_ground_less_than_1() {  // One segment time on ground = 0
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2)));
        List<Flight> filteredFlights = flightFilter.timeOnGroundLessThan(flights, Duration.ofHours(1));
        assertTrue(filteredFlights.isEmpty());
    }

    @Test
    void test_time_on_ground_less_than_2() {  // Two segment time on ground = 1 hour
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2), now.plusHours(3), now.plusHours(4)));
        List<Flight> filteredFlights = flightFilter.timeOnGroundLessThan(flights, Duration.ofHours(1));
        assertEquals(1, filteredFlights.size());
    }

    @Test
    void test_time_on_ground_less_than_3() {  // Two flight with 2 segment time on ground = 3 and 0 hour
        List<Flight> flights = new ArrayList<>();
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2), now.plusHours(5), now.plusHours(6)));
        flights.add(FlightBuilder.createFlight(now.plusHours(1), now.plusHours(2), now.plusHours(2), now.plusHours(3)));
        List<Flight> filteredFlights = flightFilter.timeOnGroundLessThan(flights, Duration.ofHours(1));
        assertEquals(1, filteredFlights.size());
    }
}