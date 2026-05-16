package com.calculadora.controller;

import com.calculadora.App;
import com.calculadora.dto.OperationRequest;
import com.calculadora.dto.OperationResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CalculatorController {
    @PostMapping("/somar")
    public OperationResponse somar(@Valid @RequestBody OperationRequest request) {
        double resultado = App.somar(request.getA(), request.getB());
        return new OperationResponse("somar", resultado);
    }

    @PostMapping("/subtrair")
    public OperationResponse subtrair(@Valid @RequestBody OperationRequest request) {
        double resultado = App.subtrair(request.getA(), request.getB());
        return new OperationResponse("subtrair", resultado);
    }

    @PostMapping("/multiplicar")
    public OperationResponse multiplicar(@Valid @RequestBody OperationRequest request) {
        double resultado = App.multiplicar(request.getA(), request.getB());
        return new OperationResponse("multiplicar", resultado);
    }

    @PostMapping("/dividir")
    public OperationResponse dividir(@Valid @RequestBody OperationRequest request) {
        double resultado = App.dividir(request.getA(), request.getB());
        return new OperationResponse("dividir", resultado);
    }
}
