package ui.ft.ccit.faculty.transaksi.detailtransaksi;

public record DetailTransaksiRequest(
        String kodeTransaksi,
        String idBarang,
        Short jumlah) {
}
