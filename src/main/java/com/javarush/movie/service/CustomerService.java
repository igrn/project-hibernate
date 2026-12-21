package com.javarush.movie.service;

import com.javarush.movie.common.annotation.Service;
import com.javarush.movie.dto.request.CreateCustomerDto;
import com.javarush.movie.dto.response.CustomerResponseDto;
import com.javarush.movie.entity.City;
import com.javarush.movie.entity.Customer;
import com.javarush.movie.entity.Store;
import com.javarush.movie.mapper.CustomerMapper;
import com.javarush.movie.repository.CityRepository;
import com.javarush.movie.repository.CustomerRepository;
import com.javarush.movie.repository.StoreRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomerService {
    private final CityRepository cityRepository;
    private final CustomerRepository customerRepository;
    private final StoreRepository storeRepository;
    private final CustomerMapper mapper;

    public CustomerResponseDto createCustomer(CreateCustomerDto dto) {
        Store store = storeRepository.getReferenceById(dto.storeId());
        City city = cityRepository.findById(dto.address().cityId()).orElseThrow();

        Customer customer = mapper.toEntity(dto);
        customer.setStore(store);
        customer.getAddress().setCity(city);

        customer = customerRepository.save(customer);
        return mapper.toResponse(customer);
    }
}
