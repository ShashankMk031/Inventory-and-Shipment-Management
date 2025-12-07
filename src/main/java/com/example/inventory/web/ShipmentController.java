package com.example.inventory.web;

import com.example.inventory.model.Shipment;
import com.example.inventory.repo.ShipmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {
    private final ShipmentRepository repo;
    public ShipmentController(ShipmentRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Shipment> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Shipment> one(@PathVariable int id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-date")
    public List<Shipment> byDate(@RequestParam String date) {
        return repo.findByDate(LocalDate.parse(date));
    }

    @GetMapping("/by-customer-location")
    public List<Shipment> byCustomerLocation(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String status) {
        return repo.findByCustomerLocation(city, state, status);
    }

    @GetMapping("/by-warehouse-location")
    public List<Shipment> byWarehouseLocation(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String status) {
        return repo.findByWarehouseLocation(city, state, status);
    }

    @PostMapping
    public ResponseEntity<Shipment> create(@RequestBody Shipment s) {
        Shipment saved = repo.insert(s);
        return ResponseEntity.created(URI.create("/api/shipments/" + saved.getShipmentId())).body(saved);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        if (status == null) return ResponseEntity.badRequest().build();
        int updated = repo.updateStatus(id, status);
        if (updated == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        int deleted = repo.deleteById(id);
        if (deleted == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}



