package com.crio.OrderManagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crio.OrderManagement.model.Customer;
import com.crio.OrderManagement.model.Grocery;
import com.crio.OrderManagement.model.Order;
import com.crio.OrderManagement.repository.CustomerRepository;
import com.crio.OrderManagement.repository.GroceryRepository;
import com.crio.OrderManagement.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
	@Autowired
    private CustomerRepository customerRepository;
	@Autowired
    private GroceryRepository groceryRepository;

    public Order createOrder(Long customerId, List<Long> itemIds) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Grocery> items = groceryRepository.findAllById(itemIds);
        int totalprice = items.stream()
        		.mapToInt(Grocery::getPrice)
                .sum();

        Order order = new Order();
        order.setCustomer(customer);		
        order.setItems(items);
        order.setOrderDate(java.time.LocalDateTime.now());
        order.setTotalPrice(totalprice);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
