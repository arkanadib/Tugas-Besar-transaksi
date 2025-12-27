package ui.ft.ccit.faculty.transaksi.barang;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barang")
@Tag(name = "Barang", description = "CRUD operations for Barang (Products)")
public class BarangController {

    private final BarangService service;

    public BarangController(BarangService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all barang")
    public List<Barang> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get barang by ID")
    public Barang get(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Search barang by nama")
    public List<Barang> search(@RequestParam String q) {
        return service.searchByNama(q);
    }

    @PostMapping
    @Operation(summary = "Create new barang")
    public Barang create(@RequestBody Barang barang) {
        return service.save(barang);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update barang")
    public Barang update(@PathVariable String id, @RequestBody Barang barang) {
        return service.update(id, barang);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete barang")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
