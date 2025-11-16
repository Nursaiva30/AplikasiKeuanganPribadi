# AplikasiKeuanganPribadi
Nur Saiva Putri-2310010179-UTS
# Aplikasi Keuangan Pribadi

Aplikasi Keuangan Pribadi adalah program berbasis Java Swing yang digunakan untuk mencatat pemasukan dan pengeluaran uang, menghitung total saldo, serta mengekspor data ke dalam format PDF. Program ini juga menerapkan konsep **OOP (Object-Oriented Programming)** seperti class, objek, inheritance, polymorphism, abstraction, dan encapsulation.

---

##  Fitur Utama
- Input pemasukan atau pengeluaran lengkap dengan nominal, jenis uang, keterangan, dan tanggal.
- Menampilkan data dalam tabel.
- Menghitung total saldo secara otomatis.
- Ekspor data ke format **PDF** menggunakan iText.
- Menerapkan **konsep OOP lengkap** dengan class:
  - `Transaksi` (abstract class)
  - `Pemasukan` (inheritance)
  - `Pengeluaran` (inheritance & polymorphism)

---

## Struktur Kelas OOP

### 1. **Class AplikasiKeuanganPribadi (GUI utama)**
Berisi:
- Komponen UI (JTextField, JComboBox, JButton, JTable)
- Logika penambahan data
- Perhitungan saldo
- Ekspor PDF

### 2. **Abstract Class: Transaksi**
```java
public abstract class Transaksi {
    protected double nominal;
    protected String jenis;
    protected String keterangan;
    protected String tanggal;

    public Transaksi(double nominal, String jenis, String keterangan, String tanggal) {
        this.nominal = nominal;
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.tanggal = tanggal;
    }

    public abstract double hitungTotal(double saldoSebelum);

    public double getNominal() { return nominal; }
    public String getJenis() { return jenis; }
    public String getKeterangan() { return keterangan; }
    public String getTanggal() { return tanggal; }
}
```

### Konsep OOP pada class `Transaksi`
- **Abstraction**: class dibuat abstract untuk menyembunyikan detail perhitungan.
- **Encapsulation**: atribut dilindungi (`protected`), akses melalui getter.

---

### 3. **Class Pemasukan**
```java
public class Pemasukan extends Transaksi {

    public Pemasukan(double nominal, String jenis, String keterangan, String tanggal) {
        super(nominal, jenis, keterangan, tanggal);
    }

    @Override
    public double hitungTotal(double saldoSebelum) {
        return saldoSebelum + nominal;
    }
}
```

### OOP Concepts:
- **Inheritance**: mewarisi dari `Transaksi`
- **Polymorphism**: override `hitungTotal()` untuk pemasukan

---

### 4. **Class Pengeluaran**
```java
public class Pengeluaran extends Transaksi {

    public Pengeluaran(double nominal, String jenis, String keterangan, String tanggal) {
        super(nominal, jenis, keterangan, tanggal);
    }

    @Override
    public double hitungTotal(double saldoSebelum) {
        return saldoSebelum - nominal;
    }
}
```

### OOP Concepts:
- **Inheritance** dari `Transaksi`
- **Polymorphism** melalui override metode

---

## Objek yang Dibuat dalam Program

Objek GUI:
- JTextField → `jTextField1`, `jTextField3`, `jTextField4`
- JComboBox → `jComboBox1`
- JDateChooser → `jDateChooser1`
- JButton → `jButton1`, `jButton2`
- JTable → `jTable1`
- DefaultTableModel → tabel transaksi
- JFrame → `new AplikasiKeuanganPribadi()` (objek utama)

Objek OOP:
- `new Pemasukan(...)`
- `new Pengeluaran(...)`

---

##  Cara Kerja Program
1. User mengisi data transaksi di form.
2. Sistem membuat objek **Pemasukan** atau **Pengeluaran**.
3. Sistem menjalankan:
   ```java
   transaksi.hitungTotal(totalUang);
   ```
4. Data masuk tabel dan saldo otomatis bertambah/berkurang.
5. Data dapat diekspor menjadi PDF.

---

## 📤 Ekspor PDF
Program menggunakan library **iText**:

```java
Document document = new Document();
PdfWriter.getInstance(document, new FileOutputStream(path));
document.open();
document.add(pdfTable);
document.close();
```

---

## Teknologi yang Digunakan
- Java Swing (GUI)
- iText PDF (export)
- JCalendar (date picker)
- OOP (Abstraction, Encapsulation, Inheritance, Polymorphism)

---

## Cara Menjalankan Program
1. Import project ke IDE (NetBeans, IntelliJ, Eclipse)
2. Tambahkan library:
   - `itextpdf.jar`
   - `jcalendar.jar`
3. Run:
   ```
   AplikasiKeuanganPribadi.java

 # Nur Ssiva Putri
 2310010179

---

##  Author
**Nursaiva Putri**  
Program dibuat untuk pembelajaran OOP dan Java Swing.

