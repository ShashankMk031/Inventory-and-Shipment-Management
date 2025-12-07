package com.example.inventory.web;

import com.example.inventory.model.Customer;
import com.example.inventory.repo.CustomerRepository;
import com.example.inventory.repo.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerRepository repo;
    private final OrderRepository orderRepo;

    public CustomerController(CustomerRepository repo, OrderRepository orderRepo) { this.repo = repo; this.orderRepo = orderRepo; }

    @GetMapping
    public List<Customer> all() { return repo.findAll(); }

    @GetMapping("/search")
    public List<Customer> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String phone) {
        return repo.search(name, city, state, phone);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> one(@PathVariable int id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer c) {
        Customer saved = repo.insert(c);
        return ResponseEntity.created(URI.create("/api/customers/" + saved.getCustomerId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable int id, @RequestBody Customer c) {
        c.setCustomerId(id);
        int updated = repo.update(c);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete orders of this customer (cascades to items and shipments)
        orderRepo.deleteByCustomerId(id);
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    // Phones
    @GetMapping("/{id}/phones")
    public List<String> phones(@PathVariable int id) { return repo.findPhones(id); }

    @PostMapping("/{id}/phones")
    public ResponseEntity<Void> addPhone(@PathVariable int id, @RequestBody String phone) {
        repo.addPhone(id, phone.replace("\"",""));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/phones/{phone}")
    public ResponseEntity<Void> deletePhone(@PathVariable int id, @PathVariable String phone) {
        repo.deletePhone(id, phone);
        return ResponseEntity.noContent().build();
    }
}


