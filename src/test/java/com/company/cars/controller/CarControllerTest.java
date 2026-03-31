package com.company.cars.controller;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.service.CarService;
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
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.*;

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
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.brand", is("Toyota")))
                .andExpect(jsonPath("$.model", is("Corolla")))
                .andExpect(jsonPath("$.year", is(2020)));
    }

    @Test
    void testUpdateCar() throws Exception {
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2021);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2021);

        when(carService.updateCar(eq(1L), any(CarRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/cars/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.brand", is("Toyota")))
                .andExpect(jsonPath("$.model", is("Corolla")))
                .andExpect(jsonPath("$.year", is(2021)));
    }

    @Test
    void testGetAllCars() throws Exception {
        CarResponseDTO responseDTO1 = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO2 = new CarResponseDTO(2L, "Honda", "Civic", 2019);

        when(carService.getAllCars()).thenReturn(List.of(responseDTO1, responseDTO2));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].brand", is("Toyota")))
                .andExpect(jsonPath("$[0].model", is("Corolla")))
                .andExpect(jsonPath("$[0].year", is(2020)))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].brand", is("Honda")))
                .andExpect(jsonPath("$[1].model", is("Civic")))
                .andExpect(jsonPath("$[1].year", is(2019)));
    }
}
