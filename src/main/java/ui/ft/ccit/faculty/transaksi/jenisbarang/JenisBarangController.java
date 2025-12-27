package ui.ft.ccit.faculty.transaksi.jenisbarang;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jenis-barang")
@Tag(name = "Jenis Barang", description = "CRUD operations for Jenis Barang")
public class JenisBarangController {

    private final JenisBarangService service;

    public JenisBarangController(JenisBarangService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all jenis barang")
    public List<JenisBarang> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get jenis barang by ID")
    public JenisBarang get(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create new jenis barang")
    public JenisBarang create(@RequestBody JenisBarang jenisBarang) {
        return service.save(jenisBarang);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update jenis barang")
    public JenisBarang update(@PathVariable Integer id, @RequestBody JenisBarang jenisBarang) {
        return service.update(id, jenisBarang);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete jenis barang")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
