package com.example.inventory.web;

import com.example.inventory.model.Product;
import com.example.inventory.repo.ProductRepository;
import com.example.inventory.repo.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repo;
    private final OrderRepository orderRepo;

    public ProductController(ProductRepository repo, OrderRepository orderRepo) {
        this.repo = repo;
        this.orderRepo = orderRepo;
    }

    @GetMapping
    public List<Product> all() { return repo.findAll(); }

    @GetMapping("/filter")
    public List<Product> filter(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer supplierId,
            @RequestParam(required = false) String stockStatus) {
        return repo.filter(category, minPrice, maxPrice, supplierId, stockStatus);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> one(@PathVariable int id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        Product saved = repo.insert(p);
        return ResponseEntity.created(URI.create("/api/products/" + saved.getProductId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable int id, @RequestBody Product p) {
        p.setProductId(id);
        int updated = repo.update(p);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete order items referencing this product first
        orderRepo.deleteItemsByProductId(id);
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}


