package com.bickynani.colorshop.controller;

import com.bickynani.colorshop.model.ColorProduct;
import com.bickynani.colorshop.repository.ColorProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/colors")
public class ColorController {
    private final ColorProductRepository repository;
    public ColorController(ColorProductRepository repository) { this.repository = repository; }
    @GetMapping
    public List<ColorProduct> allColors() { return repository.findAll(); }
}
