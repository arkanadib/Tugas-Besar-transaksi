package ui.ft.ccit.faculty.transaksi.pelanggan;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pelanggan")
@Tag(name = "Pelanggan", description = "CRUD operations for Pelanggan (Customer)")
public class PelangganController {

    private final PelangganService service;

    public PelangganController(PelangganService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all pelanggan")
    public List<Pelanggan> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get pelanggan by ID")
    public Pelanggan get(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create new pelanggan")
    public Pelanggan create(@RequestBody Pelanggan pelanggan) {
        return service.save(pelanggan);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update pelanggan")
    public Pelanggan update(@PathVariable String id, @RequestBody Pelanggan pelanggan) {
        return service.update(id, pelanggan);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete pelanggan")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
