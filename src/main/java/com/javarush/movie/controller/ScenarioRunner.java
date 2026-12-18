package com.javarush.movie.controller;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.dto.request.CreateCustomerDto;
import com.javarush.movie.dto.request.CreateCustomerDto.AddressDto;
import com.javarush.movie.dto.request.CreateFilmDto;
import com.javarush.movie.dto.request.RentFilmDto;
import com.javarush.movie.dto.response.CustomerResponseDto;
import com.javarush.movie.dto.response.FilmResponseDto;
import com.javarush.movie.dto.response.RentalResponseDto;
import com.javarush.movie.entity.FilmRating;
import com.javarush.movie.service.CustomerService;
import com.javarush.movie.service.FilmService;
import com.javarush.movie.service.RentalService;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ScenarioRunner {
    private final CustomerService customerService;
    private final FilmService filmService;
    private final RentalService rentalService;

    private static final long STORE_ID = 1L;
    private static final long STAFF_ID = 1L;

    public void runPipeline() {
        System.out.println("\n================ STARTING BUSINESS PIPELINE ================\n");
        CustomerResponseDto customer = createCustomer();
        FilmResponseDto film = releaseFilm();
        rentAndReturnFilm(customer, film);
        System.out.println("================ PIPELINE COMPLETED SUCCESSFULLY ================\n");
    }

    private static String generateSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    // 1. Register a new customer
    private CustomerResponseDto createCustomer() {
        String suffix = generateSuffix();
        CreateCustomerDto customerDto = new CreateCustomerDto(
                STORE_ID,
                "Alex_" + suffix,
                "Smirnov_" + suffix,
                "alex.smirnov@example.com",
                new AddressDto("10 Oakwood Dr.", null, "Center",
                        1L, "123456", "+79001234567")
        );
        CustomerResponseDto customer = customerService.createCustomer(customerDto);
        printStep(1, "Register New Customer", customer);
        return customer;
    }

    // 2. Release a new film and ship 2 of its copies to store #1
    private FilmResponseDto releaseFilm() {
        CreateFilmDto filmDto = new CreateFilmDto(
                "Cyberpunk_" + generateSuffix(),
                "Sci-fi action movie",
                2026,
                1L,
                null,
                5,
                new BigDecimal("4.99"),
                135,
                new BigDecimal("19.99"),
                FilmRating.PG_13,
                List.of("Trailers", "Behind the Scenes"),
                Set.of(1L, 2L),
                Set.of(1L),
                Map.of(STORE_ID, 2)
        );
        FilmResponseDto film = filmService.releaseNewFilm(filmDto);
        printStep(2, "Release New Film to Rental", film);
        return film;
    }

    // 3. Customer rents and immediately returns a film
    private void rentAndReturnFilm(CustomerResponseDto customer, FilmResponseDto film) {
        RentalResponseDto rented = rentalService.rentFilm(
                new RentFilmDto(customer.id(), film.id(), STORE_ID, STAFF_ID)
        );
        printStep(3, "Rent Film to Customer", rented);

        RentalResponseDto returned = rentalService.returnFilm(customer.id(), film.id());
        printStep(4, "Return Rented Film", returned);
    }

    private void printStep(int stepNumber, String title, Record dto) {
        String formattedFields = dto.toString()
                .replaceFirst("^\\w+\\[", "  ")
                .replaceFirst("]$", "")
                .replace(", ", "\n  ");

        System.out.printf("""
                
                +- [Step %d] %s ---------------------------------------------
                %s
                +------------------------------------------------------------

                """, stepNumber, title, formattedFields);
    }
}
