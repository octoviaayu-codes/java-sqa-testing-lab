package tests;

import library.*;
import org.junit.*;
import static org.junit.Assert.*;

public class BukuTest {
  @Test
  public void test_tambahStok() {
    System.out.println("Test tambahStok method ...");
    Buku buku = new Buku("Rekayasa Perangkat Lunak", 5);
    assertEquals("Rekayasa Perangkat Lunak", buku.getJudul());
    assertEquals(5, buku.getStok());

    buku.tambahStok(3);
    assertEquals(8, buku.getStok());
  }

  @Test
  public void test_kurangiStok() {
    System.out.println("Test kurangiStok method ...");
    Buku buku = new Buku("Basis Data", 10);
    buku.kurangiStok(4);
    assertEquals(6, buku.getStok());
  }
}

