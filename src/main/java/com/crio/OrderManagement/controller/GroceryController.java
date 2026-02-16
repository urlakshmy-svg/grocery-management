package com.crio.OrderManagement.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.crio.OrderManagement.model.Grocery;
import com.crio.OrderManagement.service.GroceryService;

import java.util.List;

@RestController
@RequestMapping("/grocery")
@RequiredArgsConstructor
public class GroceryController {

	@Autowired
	private GroceryService service;

    @PostMapping
    public Grocery create(@RequestBody Grocery item) {
        return service.create(item);
    }

    @GetMapping
    public List<Grocery> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Grocery getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Grocery update(@PathVariable Long id,@RequestBody Grocery item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Item deleted successfully";
    }
}