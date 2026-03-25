package com.company.cars.service;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.model.Car;
import com.company.cars.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    @Override
    public CarResponseDTO createCar(CarRequestDTO request) {
        Car car = new Car();
        car.setBrand(request.brand());
        car.setModel(request.model());
        car.setYear(request.year());

        Car savedCar = carRepository.save(car);
        return mapToResponseDTO(savedCar);
    }

    @Override
    public CarResponseDTO updateCar(Long id, CarRequestDTO request) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));

        car.setBrand(request.brand());
        car.setModel(request.model());
        car.setYear(request.year());

        Car updatedCar = carRepository.save(car);
        return mapToResponseDTO(updatedCar);
    }

    @Override
    public List<CarResponseDTO> getAllCars() {
        return carRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private CarResponseDTO mapToResponseDTO(Car car) {
        return new CarResponseDTO(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getYear()
        );
    }
}
