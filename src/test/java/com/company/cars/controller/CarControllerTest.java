package com.company.cars.controller;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.service.CarService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CarService carService;

    @Test
    void testCreateCar() throws Exception {
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);

        when(carService.createCar(any(CarRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(responseDTO)));
    }

    @Test
    void testUpdateCar() throws Exception {
        Long carId = 1L;
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);

        when(carService.updateCar(any(Long.class), any(CarRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/cars/" + carId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(responseDTO)));
    }

    @Test
    void testGetAllCars() throws Exception {
        List<CarResponseDTO> responseDTOList = List.of(new CarResponseDTO(1L, "Toyota", "Corolla", 2020));

        when(carService.getAllCars()).thenReturn(responseDTOList);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(responseDTOList)));
    }
}
