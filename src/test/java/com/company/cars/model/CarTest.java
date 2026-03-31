package com.company.cars.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CarTest {

    @Test
    void testCarConstructorAndGetters() {
        Car car = new Car(1L, "Toyota", "Corolla", 2020);
        assertEquals(1L, car.getId());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
        assertEquals(2020, car.getYear());
    }

    @Test
    void testCarSetters() {
        Car car = new Car();
        car.setId(1L);
        car.setBrand("Toyota");
        car.setModel("Corolla");
        car.setYear(2020);
        assertEquals(1L, car.getId());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
        assertEquals(2020, car.getYear());
    }
}
