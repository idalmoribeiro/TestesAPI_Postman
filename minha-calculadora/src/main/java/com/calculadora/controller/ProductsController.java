package com.calculadora.controller;

import com.calculadora.dto.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class ProductsController {
    private final List<Product> produtos = new ArrayList<>();

    public ProductsController() {
        produtos.add(new Product("p1", "Camiseta", "vestuario", 59.90));
        produtos.add(new Product("p2", "Tenis", "calcados", 199.90));
        produtos.add(new Product("p3", "Calca", "vestuario", 129.90));
    }

    @GetMapping
    public List<Product> listar(@RequestParam(required = false) String categoria) {
        if (categoria == null || categoria.isBlank()) {
            return produtos;
        }

        String filtro = categoria.toLowerCase(Locale.ROOT);
        List<Product> filtrados = new ArrayList<>();
        for (Product produto : produtos) {
            if (produto.getCategoria().toLowerCase(Locale.ROOT).equals(filtro)) {
                filtrados.add(produto);
            }
        }
        return filtrados;
    }
}
