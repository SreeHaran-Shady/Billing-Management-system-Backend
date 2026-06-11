package com.example.manufacturingbilling;

import com.example.manufacturingbilling.model.*;
import com.example.manufacturingbilling.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
public class BillController {

    private final BillRepository billRepo;
    private final PartRepository partRepo;
    private final IncomeRepository incomeRepo;

    @GetMapping
    public List<Bill> getAll() { return billRepo.findAll(); }

    @GetMapping("/next-number")
    public Map<String, String> nextBillNumber() {
        String next = billRepo.findTopByOrderByIdDesc()
            .map(b -> {
                int num = Integer.parseInt(b.getBillNo().substring(1));
                return String.format("B%04d", num + 1);
            }).orElse("B0001");
        return Map.of("billNo", next);
    }

    @PostMapping
    public ResponseEntity<Bill> saveBill(@RequestBody Bill bill) {
        bill.getBillItems().forEach(item -> {
            item.setBill(bill);
            item.setAmount(item.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())));
            partRepo.findByPartNo(item.getPartNo()).ifPresent(part -> {
                part.setStock(part.getStock() - item.getQuantity());
                partRepo.save(part);
            });
        });

        Bill saved = billRepo.save(bill);

        Income income = new Income();
        income.setDate(saved.getDate());
        income.setDescription("Sales (Bill No: " + saved.getBillNo() + ")");
        income.setAmount(saved.getTotalAmount());
        incomeRepo.save(income);

        return ResponseEntity.ok(saved);
    }
}
