package com.javarush.movie.service;

import com.javarush.movie.common.annotation.Service;
import com.javarush.movie.dto.request.RentFilmDto;
import com.javarush.movie.dto.response.RentalResponseDto;
import com.javarush.movie.entity.*;
import com.javarush.movie.mapper.RentalMapper;
import com.javarush.movie.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Service
@Transactional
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
        return mapper.toResponse(rental);
    }

    public RentalResponseDto rentFilm(RentFilmDto dto) {
        Inventory inventory = inventoryRepository
                .findAvailableInventory(dto.filmId(), dto.storeId())
                .orElseThrow();

        Customer customer = customerRepository.findById(dto.customerId()).orElseThrow();
        Staff staff = staffRepository.getReferenceById(dto.staffId());
        Rental rental = mapper.toRental(inventory, customer, staff, LocalDateTime.now());
        Payment payment = mapper.toPayment(rental);

        rental = rentalRepository.save(rental);
        payment = paymentRepository.save(payment);
        return mapper.toResponse(rental, payment);
    }
}
