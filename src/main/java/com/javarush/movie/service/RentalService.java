package com.javarush.movie.service;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.dto.request.RentFilmDto;
import com.javarush.movie.dto.response.RentalResponseDto;
import com.javarush.movie.entity.*;
import com.javarush.movie.mapper.RentalMapper;
import com.javarush.movie.repository.*;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class RentalService {
    private final CustomerRepository customerRepository;
    private final InventoryRepository inventoryRepository;
    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;
    private final StaffRepository staffRepository;
    private final RentalMapper mapper;

    public RentalResponseDto returnFilm(Long customerId, Long filmId) {
        Rental rental = rentalRepository.findActiveRental(customerId, filmId).orElseThrow();
        rental.setReturnDate(LocalDateTime.now());
        rentalRepository.save(rental);
        return mapper.toResponse(rental);
    }

    public RentalResponseDto rentFilm(RentFilmDto dto) {
        Inventory inventory = inventoryRepository.findAvailableInventory(
                dto.filmId(), dto.storeId()).orElseThrow();

        Customer customer = customerRepository.findById(dto.customerId()).orElseThrow();
        Staff staff = staffRepository.findById(dto.staffId()).orElseThrow();
        LocalDateTime now = LocalDateTime.now();

        Rental rental = new Rental();
        rental.setRentalDate(now);
        rental.setInventory(inventory);
        rental.setCustomer(customer);
        rental.setStaff(staff);
        Rental savedRental = rentalRepository.save(rental);

        Payment payment = new Payment();
        payment.setCustomer(customer);
        payment.setStaff(staff);
        payment.setRental(savedRental);
        payment.setAmount(inventory.getFilm().getRentalRate());
        payment.setPaymentDate(now);
        Payment savedPayment = paymentRepository.save(payment);

        return mapper.toResponse(savedRental, savedPayment);
    }
}
