package com.company.cars.service;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.model.Car;
import com.company.cars.repository.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarServiceImplTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarServiceImpl carServiceImpl;

    private Car car;
    private CarRequestDTO carRequestDTO;

    @BeforeEach
    void setUp() {
        car = new Car(1L, "Toyota", "Corolla", 2020);
        carRequestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
    }

    @Test
    void testCreateCar() {
        when(carRepository.save(any(Car.class))).thenReturn(car);

        CarResponseDTO responseDTO = carServiceImpl.createCar(carRequestDTO);

        assertNotNull(responseDTO);
        assertEquals(car.getId(), responseDTO.id());
        assertEquals(car.getBrand(), responseDTO.brand());
        assertEquals(car.getModel(), responseDTO.model());
        assertEquals(car.getYear(), responseDTO.year());
    }

    @Test
    void testUpdateCar() {
        when(carRepository.findById(eq(1L))).thenReturn(Optional.of(car));
        when(carRepository.save(any(Car.class))).thenReturn(car);

        CarResponseDTO responseDTO = carServiceImpl.updateCar(1L, carRequestDTO);

        assertNotNull(responseDTO);
        assertEquals(car.getId(), responseDTO.id());
        assertEquals(car.getBrand(), responseDTO.brand());
        assertEquals(car.getModel(), responseDTO.model());
        assertEquals(car.getYear(), responseDTO.year());
    }

    @Test
    void testGetAllCars() {
        when(carRepository.findAll()).thenReturn(List.of(car));

        List<CarResponseDTO> cars = carServiceImpl.getAllCars();

        assertNotNull(cars);
        assertEquals(1, cars.size());
        assertEquals(car.getId(), cars.get(0).id());
    }
}
