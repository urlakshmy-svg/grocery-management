package com.crio.OrderManagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.crio.OrderManagement.model.Grocery;
import com.crio.OrderManagement.repository.GroceryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GroceryService {

	@Autowired
	private GroceryRepository repository;

    public Grocery create(Grocery item) {
        return repository.save(item);
    }

    public List<Grocery> getAll() {
        return repository.findAll();
    }

    public Grocery getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grocery Item not found"));
    }

    public Grocery update(Long id, Grocery item) {
        Grocery groc = getById(id);
        groc.setName(item.getName());
        groc.setCategory(item.getCategory());
        groc.setPrice(item.getPrice());
        groc.setQuantity(item.getQuantity());
        return repository.save(groc);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
