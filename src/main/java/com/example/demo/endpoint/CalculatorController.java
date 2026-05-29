package com.example.demo.endpoint;

import com.example.demo.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calc")
@RequiredArgsConstructor
public class CalculatorController {

    private final CalculatorService calculatorService;

    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return calculatorService.add(a, b);
    }

    @GetMapping("/sub")
    public double sub(@RequestParam double a, @RequestParam double b) {
        return calculatorService.sub(a, b);
    }

    @GetMapping("/mul")
    public double mul(@RequestParam double a, @RequestParam double b) {
        return calculatorService.mul(a, b);
    }

    @GetMapping("/div")
    public double div(@RequestParam double a, @RequestParam double b) {
        return calculatorService.div(a, b);
    }
}