package ui.ft.ccit.faculty.transaksi.transaksi;

import java.time.LocalDateTime;

public record TransaksiRequest(
        String kodeTransaksi,
        LocalDateTime tglTransaksi,
        String idPelanggan,
        String idKaryawan) {
}
