# 🧪 Java Software Quality Assurance (SQA) & Testing Lab

Kumpulan implementasi praktik **Software Quality Assurance (SQA)** berbasis **Java**, mencakup otomatisasi proses *build*, pemeriksaan standar penulisan kode (*coding conventions*), analisis kode statis (*static analysis*), pengujian unit otomatis (*unit testing*), pengukuran ketercakupan kode (*code coverage*), serta teknik *code refactoring*.

---

## 📂 Struktur Repositori

```text
java-sqa-testing-lab/
├── README.md
├── 01-ant-build-automation/       # Otomatisasi siklus build (clean, compile, jar, run)
├── 02-checkstyle-conventions/     # Pemeriksaan konvensi kode Java (Sun Checks) & JUnit
├── 03-findbugs-static-analysis/   # Deteksi bug patterns & perbaikan kode berbasis bytecode
├── 04-junit-unit-testing/         # Pengujian unit terisolasi (Bicycle & Sistem Perpustakaan)
├── 05-cobertura-code-coverage/    # Pengukuran line & branch coverage via instrumentasi
└── 06-code-refactoring/           # Restrukturisasi kode internal tanpa mengubah perilaku
```

---

## 🔍 Ringkasan Modul & Implementasi

### 1. `01-ant-build-automation` — Apache Ant Build Automation
* **Fokus:** Mengotomatiskan proses *clean*, kompilasi (`javac`), pemaketan arsip (`.jar` dengan manifes), hingga eksekusi program melalui skrip konfigurasi `build.xml`.
* **Kelas Utama:** `HelloWorld`, `Perkalian`, serta proyek multi-file `Matematika` & `Utama`.

### 2. `02-checkstyle-conventions` — Coding Conventions dengan Checkstyle
* **Fokus:** Validasi kesesuaian gaya penulisan kode sumber Java terhadap standar konvensi Sun Microsystems (`sun_checks.xml`) yang terintegrasi dengan Apache Ant dan JUnit 4.
* **Penerapan:** Enkapsulasi atribut (`private`), parameter `final`, konstanta `private static final`, dokumentasi komentar Javadoc lengkap (`@param`, `@return`), serta penataan panjang baris hingga mencapai status **0 errors**.
* **Kelas Utama:** `Bicycle`, `BicycleMain`, dan `BicycleTest`.

### 3. `03-findbugs-static-analysis` — Static Analysis dengan FindBugs
* **Fokus:** Analisis statis pada level *bytecode* (`.class`) menggunakan FindBugs GUI dan Ant Task untuk melacak potensi cacat kode yang tidak tertangkap oleh kompilator.
* **Studi Kasus:**
  * Mendeteksi dan memperbaiki *bug pattern* `RV_RETURN_VALUE_IGNORED` (pemanggilan `String.replace()` pada objek *immutable*) dan `DLS_DEAD_LOCAL_STORE` pada kelas `Bicycle` hingga bersih (*zero bugs*).
  * Menganalisis temuan konvensi penamaan metode (`NM_METHOD_NAMING_CONVENTION`) serta alokasi memori berlebih (*dead local store*) pada struktur *Max-Heap* (`Job` & `PQHeap`).

### 4. `04-junit-unit-testing` — Unit Testing dengan JUnit 4
* **Fokus:** Verifikasi fungsionalitas setiap metode dan kelas secara terisolasi menggunakan anotasi `@Test` serta metode asersi (`assertEquals`, `assertTrue`) yang dijalankan otomatis melalui target `ant test`.
* **Studi Kasus:**
  * **`vehicles`:** Pengembangan dan pengujian metode `applyBrake`, `speedUp`, dan `gearUp` pada `Bicycle` melalui `BicycleTest`.
  * **`library`:** Sistem perpustakaan sederhana (`Buku` dan `Peminjaman`) yang diuji mencakup manajemen stok buku, transaksi peminjaman, dan perhitungan denda keterlambatan melalui `BukuTest` dan `PeminjamanTest`.

### 5. `05-cobertura-code-coverage` — White Box Code Coverage dengan Cobertura
* **Fokus:** Mengukur kelengkapan cakupan pengujian (*line coverage* dan *branch coverage*) melalui instrumentasi *bytecode* menggunakan Cobertura, JUnit 4, dan konfigurasi terpisah (`build.xml` & `build.properties`).
* **Studi Kasus:** Peningkatan cakupan pengujian dari kelas tanpa *unit test* (`Car` — 0%) menjadi teruji penuh (100%) melalui `CarTest`, serta analisis cakupan perulangan pada `Calculator` & `CalculatorTest`.

### 6. `06-code-refactoring` — Code Refactoring di Apache NetBeans
* **Fokus:** Meningkatkan keterbacaan (*readability*), struktur, dan kemudahan pemeliharaan (*maintainability*) kode tanpa mengubah perilaku eksternal program.
* **Penerapan:**
  * *Rename* paket, kelas (`PraktikSQA`), dan metode (`getSpeed` $\rightarrow$ `bacaKecepatan`) beserta pembaruan otomatis seluruh referensinya.
  * *Move Inner to Outer Level* untuk memisahkan `InnerClass` menjadi kelas mandiri di tingkat paket.
  * Implementasi *inner class* `HitungLuas` di dalam kelas `Segitiga` (`LuasSegitigaMain`).

---

## 🛠️ Tech Stack & Tools
* **Bahasa Pemrograman:** Java (JDK)
* **Build Automation:** Apache Ant (`build.xml`, `build.properties`)
* **Testing & Quality Assurance Tools:** JUnit 4, Checkstyle, FindBugs, Cobertura
* **IDE:** Apache NetBeans & Visual Studio Code

---

## 🚀 Cara Menjalankan (Berbasis Apache Ant)
1. Pastikan **JDK** dan **Apache Ant** sudah terinstal serta terdaftar di *environment variable* (`JAVA_HOME`, `ANT_HOME`, dan `PATH`).
2. Masuk ke direktori modul yang ingin dijalankan, misalnya:
   ```bash
   cd 04-junit-unit-testing
   ```
3. Jalankan perintah Ant sesuai target pada `build.xml` modul terkait:
   ```bash
   ant test
   ```
   *(Untuk modul yang menggunakan tool eksternal seperti FindBugs atau Cobertura, pastikan path instalasi tool pada `build.xml` atau `build.properties` serta file `.jar` di folder `lib/` telah disesuaikan dengan lingkungan lokal).*

---

## 👩‍💻 Author
**Octovia Ayu Pusparani** — Information Systems Student @ Universitas Teknologi Digital Indonesia (UTDI)  
GitHub: [@octoviaayu-codes](https://github.com/octoviaayu-codes)