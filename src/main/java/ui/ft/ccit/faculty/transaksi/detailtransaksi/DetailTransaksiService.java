package ui.ft.ccit.faculty.transaksi.detailtransaksi;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;
import ui.ft.ccit.faculty.transaksi.transaksi.TransaksiRepository;
import ui.ft.ccit.faculty.transaksi.barang.BarangRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DetailTransaksiService {

    private final DetailTransaksiRepository repository;
    private final TransaksiRepository transaksiRepository;
    private final BarangRepository barangRepository;

    public DetailTransaksiService(DetailTransaksiRepository repository,
            TransaksiRepository transaksiRepository,
            BarangRepository barangRepository) {
        this.repository = repository;
        this.transaksiRepository = transaksiRepository;
        this.barangRepository = barangRepository;
    }

    public List<DetailTransaksi> getAll() {
        return repository.findAll();
    }

    public DetailTransaksi getById(String kodeTransaksi, String idBarang) {
        DetailTransaksiId id = new DetailTransaksiId(kodeTransaksi, idBarang);
        return repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("DetailTransaksi", kodeTransaksi + "/" + idBarang));
    }

    public List<DetailTransaksi> getByTransaksi(String kodeTransaksi) {
        return repository.findByKodeTransaksi(kodeTransaksi);
    }

    public DetailTransaksi save(DetailTransaksiRequest request) {
        if (request.kodeTransaksi() == null || request.idBarang() == null) {
            throw new IllegalArgumentException("kodeTransaksi dan idBarang wajib diisi");
        }

        DetailTransaksiId id = new DetailTransaksiId(request.kodeTransaksi(), request.idBarang());
        if (repository.existsById(id)) {
            throw new DataAlreadyExistsException("DetailTransaksi", request.kodeTransaksi() + "/" + request.idBarang());
        }

        // Validate foreign keys
        if (!transaksiRepository.existsById(request.kodeTransaksi())) {
            throw new DataNotFoundException("Transaksi", request.kodeTransaksi());
        }
        if (!barangRepository.existsById(request.idBarang())) {
            throw new DataNotFoundException("Barang", request.idBarang());
        }

        DetailTransaksi detail = new DetailTransaksi(
                request.kodeTransaksi(),
                request.idBarang(),
                request.jumlah());
        return repository.save(detail);
    }

    public DetailTransaksi update(String kodeTransaksi, String idBarang, DetailTransaksiRequest request) {
        DetailTransaksi existing = getById(kodeTransaksi, idBarang);
        existing.setJumlah(request.jumlah());
        return repository.save(existing);
    }

    public void delete(String kodeTransaksi, String idBarang) {
        DetailTransaksiId id = new DetailTransaksiId(kodeTransaksi, idBarang);
        if (!repository.existsById(id)) {
            throw new DataNotFoundException("DetailTransaksi", kodeTransaksi + "/" + idBarang);
        }
        repository.deleteById(id);
    }
}
