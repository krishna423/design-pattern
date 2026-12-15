package com.example.designpattern.logics.JavaConcepts.plainHttp;


import java.net.http.HttpClient;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;



public class PlainHttpCall {

    private static final String API_URL = "https://asdadad.free.beeceptor.com";

    public static void main(String[] args) {

        HttpClient httpClient = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();

        Map<String, Double> revenueByHotel = new HashMap<>();

        int page = 1;
        int totalPages = 1;

        try {

            while (page <= totalPages) {

                // 1. Build HTTP GET request
                String url = API_URL ;

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .header("Accept", "application/json")
                        .build();

                // 2. Execute API request
                HttpResponse<String> response =
                        httpClient.send(
                                request,
                                HttpResponse.BodyHandlers.ofString()
                        );

                // 3. Validate response
                if (response.statusCode() != 200) {
                    throw new RuntimeException(
                            "API failed. Status: " + response.statusCode()
                    );
                }

                // 4. Convert JSON directly into POJO
                BookingResponse bookingResponse =
                        mapper.readValue(
                                response.body(),
                                BookingResponse.class
                        );

                totalPages = bookingResponse.total_pages;

                System.out.println("Processing page: " + page);

                // 5. Process bookings
                for (Booking booking : bookingResponse.data) {

                    System.out.println(
                            booking.bookingId + " | " +
                                    booking.hotelName + " | " +
                                    booking.price + " | " +
                                    booking.status
                    );

                    // Calculate confirmed revenue by hotel
                    if ("CONFIRMED".equalsIgnoreCase(booking.status)) {

                        revenueByHotel.merge(
                                booking.hotelName,
                                booking.price,
                                Double::sum
                        );
                    }
                }

                page++;
            }

            // 6. Print final result
            System.out.println("\nRevenue by hotel:");

            for (Map.Entry<String, Double> entry :
                    revenueByHotel.entrySet()) {

                System.out.println(
                        entry.getKey() + " : " + entry.getValue()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // API response POJO
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class BookingResponse {

        public int page;
        public int per_page;
        public int total_pages;
        public int total_records;

        public List<Booking> data;
    }

    // Individual booking POJO
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class Booking {

        public int bookingId;
        public int hotelId;
        public String hotelName;
        public String customerName;
        public double price;
        public String currency;
        public String status;
    }


}
