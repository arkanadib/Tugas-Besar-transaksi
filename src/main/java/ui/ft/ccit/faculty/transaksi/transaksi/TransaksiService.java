package ui.ft.ccit.faculty.transaksi.transaksi;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;
import ui.ft.ccit.faculty.transaksi.pelanggan.Pelanggan;
import ui.ft.ccit.faculty.transaksi.pelanggan.PelangganRepository;
import ui.ft.ccit.faculty.transaksi.karyawan.Karyawan;
import ui.ft.ccit.faculty.transaksi.karyawan.KaryawanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TransaksiService {

    private final TransaksiRepository repository;
    private final PelangganRepository pelangganRepository;
    private final KaryawanRepository karyawanRepository;

    public TransaksiService(TransaksiRepository repository,
            PelangganRepository pelangganRepository,
            KaryawanRepository karyawanRepository) {
        this.repository = repository;
        this.pelangganRepository = pelangganRepository;
        this.karyawanRepository = karyawanRepository;
    }

    public List<Transaksi> getAll() {
        return repository.findAll();
    }

    public Transaksi getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Transaksi", id));
    }

    public Transaksi save(TransaksiRequest request) {
        if (request.kodeTransaksi() == null || request.kodeTransaksi().isBlank()) {
            throw new IllegalArgumentException("kodeTransaksi wajib diisi");
        }
        if (repository.existsById(request.kodeTransaksi())) {
            throw new DataAlreadyExistsException("Transaksi", request.kodeTransaksi());
        }

        Pelanggan pelanggan = pelangganRepository.findById(request.idPelanggan())
                .orElseThrow(() -> new DataNotFoundException("Pelanggan", request.idPelanggan()));
        Karyawan karyawan = karyawanRepository.findById(request.idKaryawan())
                .orElseThrow(() -> new DataNotFoundException("Karyawan", request.idKaryawan()));

        Transaksi transaksi = new Transaksi(
                request.kodeTransaksi(),
                request.tglTransaksi(),
                pelanggan,
                karyawan);
        return repository.save(transaksi);
    }

    public Transaksi update(String id, TransaksiRequest request) {
        Transaksi existing = getById(id);

        Pelanggan pelanggan = pelangganRepository.findById(request.idPelanggan())
                .orElseThrow(() -> new DataNotFoundException("Pelanggan", request.idPelanggan()));
        Karyawan karyawan = karyawanRepository.findById(request.idKaryawan())
                .orElseThrow(() -> new DataNotFoundException("Karyawan", request.idKaryawan()));

        existing.setTglTransaksi(request.tglTransaksi());
        existing.setPelanggan(pelanggan);
        existing.setKaryawan(karyawan);
        return repository.save(existing);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new DataNotFoundException("Transaksi", id);
        }
        repository.deleteById(id);
    }
}
