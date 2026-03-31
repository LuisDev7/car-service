package com.company.cars.controller;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.service.CarService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CarService carService;

    private CarRequestDTO carRequestDTO;
    private CarResponseDTO carResponseDTO;

    @BeforeEach
    void setUp() {
        carRequestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        carResponseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);
    }

    @Test
    void testCreateCar() throws Exception {
        when(carService.createCar(any(CarRequestDTO.class))).thenReturn(carResponseDTO);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/cars")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(carRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(carResponseDTO.id()));
    }

    @Test
    void testUpdateCar() throws Exception {
        when(carService.updateCar(any(Long.class), any(CarRequestDTO.class))).thenReturn(carResponseDTO);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/cars/1")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(carRequestDTO)))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(carResponseDTO.id()));
    }

    @Test
    void testGetAllCars() throws Exception {
        when(carService.getAllCars()).thenReturn(List.of(carResponseDTO));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/cars"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].id").value(carResponseDTO.id()));
    }
}
