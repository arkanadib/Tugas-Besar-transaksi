package ui.ft.ccit.faculty.transaksi.pemasok;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pemasok")
@Tag(name = "Pemasok", description = "CRUD operations for Pemasok (Supplier)")
public class PemasokController {

    private final PemasokService service;

    public PemasokController(PemasokService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all pemasok")
    public List<Pemasok> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get pemasok by ID")
    public Pemasok get(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create new pemasok")
    public Pemasok create(@RequestBody Pemasok pemasok) {
        return service.save(pemasok);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update pemasok")
    public Pemasok update(@PathVariable String id, @RequestBody Pemasok pemasok) {
        return service.update(id, pemasok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete pemasok")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
