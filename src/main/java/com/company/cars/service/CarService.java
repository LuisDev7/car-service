package com.company.cars.service;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;

import java.util.List;

public interface CarService {
    CarResponseDTO createCar(CarRequestDTO request);
    CarResponseDTO updateCar(Long id, CarRequestDTO request);
    List<CarResponseDTO> getAllCars();
}
