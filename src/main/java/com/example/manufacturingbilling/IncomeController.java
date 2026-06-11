package com.example.manufacturingbilling;

import com.example.manufacturingbilling.model.Income;
import com.example.manufacturingbilling.repository.IncomeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/income")
@RequiredArgsConstructor
public class IncomeController {

    private final IncomeRepository repo;

    @GetMapping
    public List<Income> getByDate(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return date != null ? repo.findByDate(date) : repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Income> create(@Valid @RequestBody Income income) {
        return ResponseEntity.ok(repo.save(income));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
