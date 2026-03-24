package com.evrisoftware.espacios.core.Fiesta;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fiesta")
@PreAuthorize("hasRole('USER')")
public class FiestaController {

    private final FiestaRepository fiestaRepository;

    public FiestaController(FiestaRepository fiestaRepository) {
        this.fiestaRepository = fiestaRepository;
    }

    @GetMapping
    public List<FiestaRecord> getAll() {
        return fiestaRepository.findAll().stream()
                .map(this::toRecord)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FiestaRecord> getById(@PathVariable Long id) {
        return fiestaRepository.findById(id)
                .map(f -> ResponseEntity.ok(toRecord(f)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public FiestaRecord create(@Valid @RequestBody FiestaRecord record) {
        Fiesta fiesta = new Fiesta(record.name(), record.date());
        return toRecord(fiestaRepository.save(fiesta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FiestaRecord> update(@PathVariable Long id, @Valid @RequestBody FiestaRecord record) {
        return fiestaRepository.findById(id)
                .map(fiesta -> {
                    fiesta.setName(record.name());
                    fiesta.setDate(record.date());
                    return ResponseEntity.ok(toRecord(fiestaRepository.save(fiesta)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (fiestaRepository.existsById(id)) {
            fiestaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private FiestaRecord toRecord(Fiesta fiesta) {
        return new FiestaRecord(fiesta.getId(), fiesta.getName(), fiesta.getDate());
    }
}
