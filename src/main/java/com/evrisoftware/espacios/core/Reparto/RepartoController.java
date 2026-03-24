package com.evrisoftware.espacios.core.Reparto;

import com.evrisoftware.espacios.core.Mesa.MesaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reparto")
@PreAuthorize("hasRole('USER')")
public class RepartoController {

    private final RepartoRepository repartoRepository;
    private final MesaRepository mesaRepository;

    public RepartoController(RepartoRepository repartoRepository, MesaRepository mesaRepository) {
        this.repartoRepository = repartoRepository;
        this.mesaRepository = mesaRepository;
    }

    @GetMapping
    public List<RepartoRecord> getAll() {
        return repartoRepository.findAll().stream()
                .map(this::toRecord)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepartoRecord> getById(@PathVariable Long id) {
        return repartoRepository.findById(id)
                .map(r -> ResponseEntity.ok(toRecord(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RepartoRecord> create(@Valid @RequestBody RepartoRecord record) {
        return mesaRepository.findById(record.mesaId())
                .map(mesa -> {
                    Reparto reparto = new Reparto(record.description(), record.amount(), mesa);
                    return ResponseEntity.ok(toRecord(repartoRepository.save(reparto)));
                })
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<RepartoRecord> update(@PathVariable Long id, @Valid @RequestBody RepartoRecord record) {
        return repartoRepository.findById(id)
                .flatMap(reparto -> mesaRepository.findById(record.mesaId())
                        .map(mesa -> {
                            reparto.setDescription(record.description());
                            reparto.setAmount(record.amount());
                            reparto.setMesa(mesa);
                            return ResponseEntity.ok(toRecord(repartoRepository.save(reparto)));
                        }))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repartoRepository.existsById(id)) {
            repartoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private RepartoRecord toRecord(Reparto reparto) {
        return new RepartoRecord(reparto.getId(), reparto.getDescription(), reparto.getAmount(), reparto.getMesa().getId());
    }
}
