package com.gridnine.testing;

import com.gridnine.testing.models.Flight;
import com.gridnine.testing.services.FlightFilter;
import com.gridnine.testing.services.FlightFilterImpl;
import com.gridnine.testing.utils.FlightBuilder;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        FlightFilter flightFilter = new FlightFilterImpl();

        List<Flight> listOfFlights = FlightBuilder.createFlights();
        System.out.println("Список всех перелетов: " + listOfFlights);

        System.out.println("Исключены перелеты, содержащие вылеты до текущего момента времени: " + flightFilter.departureBefore(listOfFlights, LocalDateTime.now()));
        System.out.println("Исключены перелеты, содержащие сегменты с датой прилёта раньше даты вылета: " + flightFilter.flightWithInvalidSegments(listOfFlights));
        System.out.println("Исключены перелеты, у которых общее время проведённое на земле превышает два часа " + flightFilter.timeOnGroundLessThan(listOfFlights, Duration.ofHours(2)));
    }
}