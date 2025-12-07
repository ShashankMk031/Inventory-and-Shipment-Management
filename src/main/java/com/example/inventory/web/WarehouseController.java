package com.example.inventory.web;

import com.example.inventory.model.Warehouse;
import com.example.inventory.repo.WarehouseRepository;
import com.example.inventory.repo.ShipmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
    private final WarehouseRepository repo;
    private final ShipmentRepository shipmentRepo;

    public WarehouseController(WarehouseRepository repo, ShipmentRepository shipmentRepo) { this.repo = repo; this.shipmentRepo = shipmentRepo; }

    @GetMapping
    public List<Warehouse> all() { return repo.findAll(); }

    @GetMapping("/filter")
    public List<Warehouse> filter(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) Integer minCapacity,
            @RequestParam(required = false) Integer maxCapacity,
            @RequestParam(required = false) String email) {
        return repo.filter(city, state, minCapacity, maxCapacity, email);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> one(@PathVariable int id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Warehouse> create(@RequestBody Warehouse w) {
        Warehouse saved = repo.insert(w);
        return ResponseEntity.created(URI.create("/api/warehouses/" + saved.getWarehouseId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> update(@PathVariable int id, @RequestBody Warehouse w) {
        w.setWarehouseId(id);
        int updated = repo.update(w);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(w);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete shipments for this warehouse
        shipmentRepo.deleteByWarehouseId(id);
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}



