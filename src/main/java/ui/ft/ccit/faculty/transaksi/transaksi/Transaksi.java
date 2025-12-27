package ui.ft.ccit.faculty.transaksi.transaksi;

import jakarta.persistence.*;
import ui.ft.ccit.faculty.transaksi.pelanggan.Pelanggan;
import ui.ft.ccit.faculty.transaksi.karyawan.Karyawan;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaksi")
public class Transaksi {

    @Id
    @Column(name = "kode_transaksi", length = 4)
    private String kodeTransaksi;

    @Column(name = "tgl_transaksi", nullable = false)
    private LocalDateTime tglTransaksi;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pelanggan", nullable = false)
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Pelanggan pelanggan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_karyawan", nullable = false)
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Karyawan karyawan;

    protected Transaksi() {
    }

    public Transaksi(String kodeTransaksi, LocalDateTime tglTransaksi, Pelanggan pelanggan, Karyawan karyawan) {
        this.kodeTransaksi = kodeTransaksi;
        this.tglTransaksi = tglTransaksi;
        this.pelanggan = pelanggan;
        this.karyawan = karyawan;
    }

    // Getters & Setters
    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public void setKodeTransaksi(String kodeTransaksi) {
        this.kodeTransaksi = kodeTransaksi;
    }

    public LocalDateTime getTglTransaksi() {
        return tglTransaksi;
    }

    public void setTglTransaksi(LocalDateTime tglTransaksi) {
        this.tglTransaksi = tglTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public Karyawan getKaryawan() {
        return karyawan;
    }

    public void setKaryawan(Karyawan karyawan) {
        this.karyawan = karyawan;
    }
}
