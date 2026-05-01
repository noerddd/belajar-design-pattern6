# Mediator Design Pattern sebagai Orchestrator pada Sistem Pemesanan Barang

## 📌 Deskripsi Studi Kasus

Proyek ini mengimplementasikan **Mediator Design Pattern** pada skenario sistem pemesanan barang yang melibatkan beberapa proses utama:

* Pembuatan pesanan (*Order Creation*)
* Pembuatan invoice (*Invoice Generation*)
* Pembaruan stok (*Stock Update*)

Dalam sistem transaksi nyata, ketiga proses tersebut memiliki keterkaitan erat. Setiap kali terjadi pemesanan:

1. Sistem harus membuat invoice
2. Sistem harus memperbarui stok barang

Pendekatan langsung (tanpa mediator) akan menyebabkan setiap komponen saling berkomunikasi secara eksplisit, yang berujung pada:

* **Tight coupling** antar class
* Kompleksitas dependensi (many-to-many relationship)
* Sulitnya maintenance dan scalability

---

## 🧠 Pendekatan Solusi

Untuk mengatasi permasalahan tersebut, digunakan **Mediator Design Pattern** dengan pendekatan yang lebih advanced, yaitu:

> **Mediator tidak hanya sebagai penghubung, tetapi sebagai orchestrator yang mengatur alur bisnis (business workflow orchestration).**

Dalam implementasi ini:

* Mediator bertindak sebagai pusat kontrol proses
* Komponen lain tidak saling berinteraksi langsung
* Alur bisnis dikendalikan secara terpusat

---

## ⚙️ Peran Mediator sebagai Orchestrator

Berbeda dengan implementasi mediator klasik (misalnya chat room), pada studi kasus ini mediator memiliki tanggung jawab tambahan:

* Mengatur urutan eksekusi proses
* Mengoordinasikan beberapa use case
* Menjadi pusat logika workflow

Dengan kata lain, mediator berperan sebagai:

> **Application-level orchestrator dalam arsitektur berbasis use case**

---

## 🏗️ Arsitektur Sistem

Implementasi ini mengadopsi pendekatan **Use Case Driven Architecture**, dengan pembagian sebagai berikut:

### 1. Mediator Layer

#### `OrderCreationMediator`

* Interface yang mendefinisikan kontrak komunikasi

#### `OrderCreationMediatorImpl`

* Implementasi mediator
* Mengatur alur:

  * Pembuatan invoice
  * Update stok

---

### 2. Use Case Layer

Layer ini berfungsi sebagai representasi logika bisnis utama.

#### `OrderCreationUseCase`

* Entry point proses pemesanan
* Menggunakan mediator untuk menjalankan workflow

#### `InvoiceCreationUseCase`

* Menangani proses pembuatan invoice

#### `StockUpdaterUseCase`

* Menangani pembaruan stok barang

---

### 3. Domain / Service Layer

#### `OrderCreation`

* Representasi proses pembuatan pesanan

#### `InvoiceCreation`

* Service untuk membuat invoice

#### `StockUpdater`

* Service untuk memperbarui stok

#### `Ordering`

* Model/data yang merepresentasikan transaksi pemesanan

---

### 4. Entry Point

#### `Main`

* Digunakan untuk mensimulasikan alur sistem

---

## 🔄 Alur Proses (Sequence Flow)

Alur sistem dengan mediator:

1. `Main` memanggil `OrderCreationUseCase`
2. `OrderCreationUseCase` mengirim request ke `OrderCreationMediator`
3. `OrderCreationMediatorImpl` mengatur:

   * Eksekusi `InvoiceCreationUseCase`
   * Eksekusi `StockUpdaterUseCase`
4. Hasil dikembalikan ke caller

---

## 📁 Struktur File

```
.
├── Main.java
├── OrderCreationMediator.java
├── OrderCreationMediatorImpl.java
├── OrderCreation.java
├── OrderCreationUseCase.java
├── InvoiceCreation.java
├── InvoiceCreationUseCase.java
├── StockUpdater.java
├── StockUpdaterUseCase.java
├── Ordering.java
└── README.md
```

---

## 🔍 Perbandingan Pendekatan

### Tanpa Mediator

* OrderCreation berinteraksi langsung dengan:

  * InvoiceCreation
  * StockUpdater
* Relasi menjadi kompleks (many-to-many)
* Sulit dilakukan perubahan

### Dengan Mediator

* Semua komunikasi melalui mediator
* Relasi menjadi terpusat (hub-and-spoke)
* Lebih mudah dikontrol dan diuji

---

## ✅ Keunggulan Pendekatan Ini

* **Loose Coupling**: antar komponen tidak saling bergantung langsung
* **Centralized Workflow**: logika bisnis terpusat pada mediator
* **Scalability**: mudah menambahkan proses baru (misalnya notifikasi, logging)
* **Testability**: mediator dapat diuji secara terpisah (mock use case)
* **Maintainability**: perubahan tidak berdampak luas

---

## ⚠️ Trade-offs

* Mediator berpotensi menjadi kompleks (*God Object*) jika tidak dikontrol
* Seluruh alur bergantung pada mediator
* Perlu desain yang baik untuk menjaga modularitas

---

## 🎯 Kesimpulan

Implementasi ini menunjukkan bahwa **Mediator Design Pattern** dapat digunakan lebih dari sekadar penghubung objek, yaitu sebagai:

> **Orchestrator dalam sistem berbasis workflow**

Dengan pendekatan ini:

* Kompleksitas interaksi antar komponen dapat dikurangi
* Logika bisnis menjadi lebih terstruktur
* Sistem menjadi lebih fleksibel dan mudah dikembangkan

Studi kasus ini relevan dengan sistem nyata seperti:

* E-commerce checkout system
* Payment processing
* Workflow automation
* Microservices orchestration

---

## 🚀 Catatan Akhir

Pendekatan ini merupakan kombinasi dari:

* **Mediator Pattern**
* **Use Case Architecture**
* **Separation of Concerns**

Sehingga menghasilkan desain yang lebih modular, scalable, dan mendekati implementasi pada sistem enterprise.
