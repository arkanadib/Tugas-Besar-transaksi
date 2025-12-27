package ui.ft.ccit.faculty.transaksi.karyawan;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/karyawan")
@Tag(name = "Karyawan", description = "CRUD operations for Karyawan (Employee)")
public class KaryawanController {

    private final KaryawanService service;

    public KaryawanController(KaryawanService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all karyawan")
    public List<Karyawan> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get karyawan by ID")
    public Karyawan get(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create new karyawan")
    public Karyawan create(@RequestBody Karyawan karyawan) {
        return service.save(karyawan);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update karyawan")
    public Karyawan update(@PathVariable String id, @RequestBody Karyawan karyawan) {
        return service.update(id, karyawan);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete karyawan")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
