package com.evrisoftware.espacios.core.Mesa;

import com.evrisoftware.espacios.core.Fiesta.FiestaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mesa")
@PreAuthorize("hasRole('USER')")
public class MesaController {

    private final MesaRepository mesaRepository;
    private final FiestaRepository fiestaRepository;

    public MesaController(MesaRepository mesaRepository, FiestaRepository fiestaRepository) {
        this.mesaRepository = mesaRepository;
        this.fiestaRepository = fiestaRepository;
    }

    @GetMapping
    public List<MesaRecord> getAll() {
        return mesaRepository.findAll().stream()
                .map(this::toRecord)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MesaRecord> getById(@PathVariable Long id) {
        return mesaRepository.findById(id)
                .map(m -> ResponseEntity.ok(toRecord(m)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MesaRecord> create(@Valid @RequestBody MesaRecord record) {
        return fiestaRepository.findById(record.fiestaId())
                .map(fiesta -> {
                    Mesa mesa = new Mesa(record.number(), record.capacity(), fiesta);
                    return ResponseEntity.ok(toRecord(mesaRepository.save(mesa)));
                })
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MesaRecord> update(@PathVariable Long id, @Valid @RequestBody MesaRecord record) {
        return mesaRepository.findById(id)
                .flatMap(mesa -> fiestaRepository.findById(record.fiestaId())
                        .map(fiesta -> {
                            mesa.setNumber(record.number());
                            mesa.setCapacity(record.capacity());
                            mesa.setFiesta(fiesta);
                            return ResponseEntity.ok(toRecord(mesaRepository.save(mesa)));
                        }))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (mesaRepository.existsById(id)) {
            mesaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private MesaRecord toRecord(Mesa mesa) {
        return new MesaRecord(mesa.getId(), mesa.getNumber(), mesa.getCapacity(), mesa.getFiesta().getId());
    }
}
