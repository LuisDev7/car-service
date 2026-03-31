package com.company.cars.service;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.repository.CarRepository;
import com.company.cars.model.Car;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarServiceImpl carService;

    @Test
    void testCreateCar() {
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        Car car = new Car(1L, "Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);

        when(carRepository.save(any(Car.class))).thenReturn(car);

        CarResponseDTO result = carService.createCar(requestDTO);

        assertNotNull(result);
        assertEquals(responseDTO, result);
    }

    @Test
    void testUpdateCar() {
        Long carId = 1L;
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        Car car = new Car(1L, "Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);

        when(carRepository.findById(carId)).thenReturn(java.util.Optional.of(car));
        when(carRepository.save(any(Car.class))).thenReturn(car);

        CarResponseDTO result = carService.updateCar(carId, requestDTO);

        assertNotNull(result);
        assertEquals(responseDTO, result);
    }

    @Test
    void testGetAllCars() {
        List<Car> cars = List.of(new Car(1L, "Toyota", "Corolla", 2020));
        List<CarResponseDTO> responseDTOList = List.of(new CarResponseDTO(1L, "Toyota", "Corolla", 2020));

        when(carRepository.findAll()).thenReturn(cars);

        List<CarResponseDTO> result = carService.getAllCars();

        assertNotNull(result);
        assertEquals(responseDTOList, result);
    }
}
