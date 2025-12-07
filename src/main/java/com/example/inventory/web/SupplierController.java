package com.example.inventory.web;

import com.example.inventory.model.Supplier;
import com.example.inventory.repo.SupplierRepository;
import com.example.inventory.repo.ProductRepository;
import com.example.inventory.repo.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierRepository repo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    public SupplierController(SupplierRepository repo, ProductRepository productRepo, OrderRepository orderRepo) {
        this.repo = repo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    @GetMapping
    public List<Supplier> all() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public List<Supplier> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String contactPerson) {
        return repo.search(name, email, contactPerson);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> one(@PathVariable int id) {
        return repo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Supplier> create(@RequestBody Supplier s) {
        Supplier saved = repo.insert(s);
        return ResponseEntity.created(URI.create("/api/suppliers/" + saved.getSupplierId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> update(@PathVariable int id, @RequestBody Supplier s) {
        s.setSupplierId(id);
        int updated = repo.update(s);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete order items for all products of this supplier, then products, then supplier
        var products = productRepo.findAll();
        for (var p : products) {
            if (p.getSupplierId() != null && p.getSupplierId() == id) {
                orderRepo.deleteItemsByProductId(p.getProductId());
            }
        }
        productRepo.deleteBySupplierId(id);
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}


