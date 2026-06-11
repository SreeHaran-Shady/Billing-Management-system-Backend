package com.example.manufacturingbilling;

import com.example.manufacturingbilling.model.Part;
import com.example.manufacturingbilling.repository.PartRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/parts")
@RequiredArgsConstructor
public class PartController {

    private final PartRepository repo;

    @GetMapping
    public List<Part> getAll() { return repo.findAll(); }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Part part) {
        if (repo.existsByPartNo(part.getPartNo()))
            return ResponseEntity.badRequest().body("Part No already exists");
        return ResponseEntity.ok(repo.save(part));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Part part) {
        return repo.findById(id).map(existing -> {
            existing.setDescription(part.getDescription());
            existing.setStock(part.getStock());
            existing.setPrice(part.getPrice());
            existing.setPartNo(part.getPartNo());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
