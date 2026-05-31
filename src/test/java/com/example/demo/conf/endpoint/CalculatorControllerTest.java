package com.example.demo.conf.endpoint;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.demo.endpoint.CalculatorController;
import com.example.demo.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CalculatorController.class)
class CalculatorControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockBean private CalculatorService calculatorService;

  @Test
  void add_shouldReturnServiceResult() throws Exception {
    when(calculatorService.add(5, 3)).thenReturn(8.0);

    mockMvc
        .perform(get("/api/calc/add").param("a", "5").param("b", "3"))
        .andExpect(status().isOk())
        .andExpect(content().string("8.0"));
  }

  @Test
  void sub_shouldReturnServiceResult() throws Exception {
    when(calculatorService.sub(10, 4)).thenReturn(6.0);

    mockMvc
        .perform(get("/api/calc/sub").param("a", "10").param("b", "4"))
        .andExpect(status().isOk())
        .andExpect(content().string("6.0"));
  }

  @Test
  void mul_shouldReturnServiceResult() throws Exception {
    when(calculatorService.mul(7, 6)).thenReturn(42.0);

    mockMvc
        .perform(get("/api/calc/mul").param("a", "7").param("b", "6"))
        .andExpect(status().isOk())
        .andExpect(content().string("42.0"));
  }

  @Test
  void div_shouldReturnServiceResult() throws Exception {
    when(calculatorService.div(20, 4)).thenReturn(5.0);

    mockMvc
        .perform(get("/api/calc/div").param("a", "20").param("b", "4"))
        .andExpect(status().isOk())
        .andExpect(content().string("5.0"));
  }

  @Test
  void div_byZero_shouldReturnBadRequest() throws Exception {
    when(calculatorService.div(anyDouble(), anyDouble()))
        .thenThrow(new IllegalArgumentException("Division par zéro"));

    mockMvc
        .perform(get("/api/calc/div").param("a", "5").param("b", "0"))
        .andExpect(status().isBadRequest());
  }
}
