package ui.ft.ccit.faculty.transaksi.transaksi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
@Tag(name = "Transaksi", description = "CRUD operations for Transaksi (Transaction)")
public class TransaksiController {

    private final TransaksiService service;

    public TransaksiController(TransaksiService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all transaksi")
    public List<Transaksi> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get transaksi by ID")
    public Transaksi get(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create new transaksi")
    public Transaksi create(@RequestBody TransaksiRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update transaksi")
    public Transaksi update(@PathVariable String id, @RequestBody TransaksiRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete transaksi")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
