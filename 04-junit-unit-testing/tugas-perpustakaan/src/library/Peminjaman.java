package library;

public class Peminjaman {
  private int tarifDendaPerHari;

  public Peminjaman(int tarifDendaPerHari) {
    this.tarifDendaPerHari = tarifDendaPerHari;
  }

  public int hitungDenda(int hariTerlambat) {
    if (hariTerlambat <= 0) {
      return 0;
    }
    return hariTerlambat * tarifDendaPerHari;
  }

  public boolean prosesPinjam(Buku buku, int jumlahPinjam) {
    if (buku.getStok() >= jumlahPinjam) {
      buku.kurangiStok(jumlahPinjam);
      return true;
    }
    return false;
  }
}

