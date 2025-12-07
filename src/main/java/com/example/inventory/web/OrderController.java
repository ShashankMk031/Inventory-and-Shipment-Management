package com.example.inventory.web;

import com.example.inventory.model.Order;
import com.example.inventory.model.OrderItem;
import com.example.inventory.repo.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repo;
    public OrderController(OrderRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Order> all() { return repo.findAll(); }

    @GetMapping("/filter")
    public List<Order> filter(
            @RequestParam(required = false) Integer customerId,
            @RequestParam(required = false) String orderDateFrom,
            @RequestParam(required = false) String orderDateTo,
            @RequestParam(required = false) String deliveryDateFrom,
            @RequestParam(required = false) String deliveryDateTo,
            @RequestParam(required = false) java.math.BigDecimal minAmount,
            @RequestParam(required = false) java.math.BigDecimal maxAmount) {
        
        java.time.LocalDate orderFrom = orderDateFrom != null && !orderDateFrom.isEmpty() 
            ? java.time.LocalDate.parse(orderDateFrom) : null;
        java.time.LocalDate orderTo = orderDateTo != null && !orderDateTo.isEmpty() 
            ? java.time.LocalDate.parse(orderDateTo) : null;
        java.time.LocalDate deliveryFrom = deliveryDateFrom != null && !deliveryDateFrom.isEmpty() 
            ? java.time.LocalDate.parse(deliveryDateFrom) : null;
        java.time.LocalDate deliveryTo = deliveryDateTo != null && !deliveryDateTo.isEmpty() 
            ? java.time.LocalDate.parse(deliveryDateTo) : null;
        
        return repo.filter(customerId, orderFrom, orderTo, deliveryFrom, deliveryTo, minAmount, maxAmount);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> one(@PathVariable int id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody Order o) {
        Order saved = repo.insert(o);
        return ResponseEntity.created(URI.create("/api/orders/" + saved.getOrderId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> update(@PathVariable int id, @RequestBody Order o) {
        o.setOrderId(id);
        int updated = repo.update(o);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(o);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    // Items
    @GetMapping("/{id}/items")
    public List<OrderItem> items(@PathVariable int id) { return repo.findItems(id); }

    @PostMapping("/{id}/items")
    public ResponseEntity<OrderItem> addItem(@PathVariable int id, @RequestBody OrderItem item) {
        item.setOrderId(id);
        OrderItem saved = repo.addItem(item);
        return ResponseEntity.created(URI.create("/api/orders/" + id + "/items/" + saved.getOrderItemId())).body(saved);
    }

    @DeleteMapping("/{id}/items/{itemId}")
    public ResponseEntity<Void> deleteItem(@PathVariable int id, @PathVariable int itemId) {
        repo.deleteItem(itemId, id);
        return ResponseEntity.noContent().build();
    }
}



