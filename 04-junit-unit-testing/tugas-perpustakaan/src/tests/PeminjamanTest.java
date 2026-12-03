package tests;

import library.*;
import org.junit.*;
import static org.junit.Assert.*;

public class PeminjamanTest {
  @Test
  public void test_hitungDenda() {
    System.out.println("Test hitungDenda method ...");
    Peminjaman pinjam = new Peminjaman(2000);
    assertEquals(0, pinjam.hitungDenda(0));
    assertEquals(6000, pinjam.hitungDenda(3));
  }

  @Test
  public void test_prosesPinjam() {
    System.out.println("Test prosesPinjam method ...");
    Buku buku = new Buku("Pemrograman Java", 5);
    Peminjaman pinjam = new Peminjaman(2000);

    boolean berhasil = pinjam.prosesPinjam(buku, 2);
    assertTrue(berhasil);
    assertEquals(3, buku.getStok());
  }
}

