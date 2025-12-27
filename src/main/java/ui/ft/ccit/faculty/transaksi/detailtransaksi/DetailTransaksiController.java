package ui.ft.ccit.faculty.transaksi.detailtransaksi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detail-transaksi")
@Tag(name = "Detail Transaksi", description = "CRUD operations for Detail Transaksi (Transaction Items)")
public class DetailTransaksiController {

    private final DetailTransaksiService service;

    public DetailTransaksiController(DetailTransaksiService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all detail transaksi")
    public List<DetailTransaksi> list() {
        return service.getAll();
    }

    @GetMapping("/{kodeTransaksi}/{idBarang}")
    @Operation(summary = "Get detail transaksi by composite key")
    public DetailTransaksi get(@PathVariable String kodeTransaksi, @PathVariable String idBarang) {
        return service.getById(kodeTransaksi, idBarang);
    }

    @GetMapping("/transaksi/{kodeTransaksi}")
    @Operation(summary = "Get all detail by transaksi")
    public List<DetailTransaksi> getByTransaksi(@PathVariable String kodeTransaksi) {
        return service.getByTransaksi(kodeTransaksi);
    }

    @PostMapping
    @Operation(summary = "Create new detail transaksi")
    public DetailTransaksi create(@RequestBody DetailTransaksiRequest request) {
        return service.save(request);
    }

    @PutMapping("/{kodeTransaksi}/{idBarang}")
    @Operation(summary = "Update detail transaksi (only jumlah can be updated)")
    public DetailTransaksi update(@PathVariable String kodeTransaksi,
            @PathVariable String idBarang,
            @RequestBody DetailTransaksiRequest request) {
        return service.update(kodeTransaksi, idBarang, request);
    }

    @DeleteMapping("/{kodeTransaksi}/{idBarang}")
    @Operation(summary = "Delete detail transaksi")
    public void delete(@PathVariable String kodeTransaksi, @PathVariable String idBarang) {
        service.delete(kodeTransaksi, idBarang);
    }
}
