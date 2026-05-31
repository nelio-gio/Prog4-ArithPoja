package com.example.demo.conf.service;

import static org.junit.jupiter.api.Assertions.*;

import com.example.demo.service.CalculatorService;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

  private final CalculatorService calculatorService = new CalculatorService();

  @Test
  void add_shouldReturnSum() {
    assertEquals(8.0, calculatorService.add(5, 3));
    assertEquals(-2.0, calculatorService.add(-5, 3));
    assertEquals(0.0, calculatorService.add(0, 0));
  }

  @Test
  void sub_shouldReturnDifference() {
    assertEquals(2.0, calculatorService.sub(5, 3));
    assertEquals(-8.0, calculatorService.sub(-5, 3));
    assertEquals(0.0, calculatorService.sub(0, 0));
  }

  @Test
  void mul_shouldReturnProduct() {
    assertEquals(15.0, calculatorService.mul(5, 3));
    assertEquals(-15.0, calculatorService.mul(-5, 3));
    assertEquals(0.0, calculatorService.mul(5, 0));
  }

  @Test
  void div_shouldReturnQuotient() {
    assertEquals(2.5, calculatorService.div(5, 2));
    assertEquals(-2.0, calculatorService.div(-4, 2));
    assertEquals(0.0, calculatorService.div(0, 5));
  }

  @Test
  void div_byZero_shouldThrowException() {
    assertThrows(IllegalArgumentException.class, () -> calculatorService.div(5, 0));
  }
}
