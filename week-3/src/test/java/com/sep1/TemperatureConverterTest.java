package com.sep1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private TemperatureConverter converter;

    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

    // Tests for fahrenheitToCelsius

    @Test
    void testFahrenheitToCelsius_BoilingPoint() {
        assertEquals(100.0, converter.fahrenheitToCelsius(212.0), 0.01);
    }

    @Test
    void testFahrenheitToCelsius_FreezingPoint() {
        assertEquals(0.0, converter.fahrenheitToCelsius(32.0), 0.01);
    }

    @Test
    void testFahrenheitToCelsius_BodyTemperature() {
        assertEquals(37.0, converter.fahrenheitToCelsius(98.6), 0.01);
    }

    @Test
    void testFahrenheitToCelsius_NegativeValue() {
        assertEquals(-40.0, converter.fahrenheitToCelsius(-40.0), 0.01);
    }

    // Tests for celsiusToFahrenheit

    @Test
    void testCelsiusToFahrenheit_BoilingPoint() {
        assertEquals(212.0, converter.celsiusToFahrenheit(100.0), 0.01);
    }

    @Test
    void testCelsiusToFahrenheit_FreezingPoint() {
        assertEquals(32.0, converter.celsiusToFahrenheit(0.0), 0.01);
    }

    @Test
    void testCelsiusToFahrenheit_BodyTemperature() {
        assertEquals(98.6, converter.celsiusToFahrenheit(37.0), 0.01);
    }

    @Test
    void testCelsiusToFahrenheit_NegativeValue() {
        assertEquals(-40.0, converter.celsiusToFahrenheit(-40.0), 0.01);
    }

    // Tests for isExtremeTemperature

    @Test
    void testIsExtremeTemperature_BelowMinus40() {
        assertTrue(converter.isExtremeTemperature(-41.0));
    }

    @Test
    void testIsExtremeTemperature_ExactlyMinus40() {
        assertFalse(converter.isExtremeTemperature(-40.0));
    }

    @Test
    void testIsExtremeTemperature_Above50() {
        assertTrue(converter.isExtremeTemperature(51.0));
    }

    @Test
    void testIsExtremeTemperature_Exactly50() {
        assertFalse(converter.isExtremeTemperature(50.0));
    }

    @Test
    void testIsExtremeTemperature_NormalTemperature() {
        assertFalse(converter.isExtremeTemperature(25.0));
    }
}
