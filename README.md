# Code Smell Report & Refactoring

> disclaimer: ini hanya tugas saya aja yang saya upload ke github dikarenakan gabut, and not made by ❤️
---

## Soal 1 — `Soal1/OrderProcessor.java` (The Bloaters)

### Smell Code yang Ditemukan

#### 1. Long Parameter List
Method `processOrder()` semula memiliki **11 parameter** sekaligus:
```
customerName, customerEmail, customerPhone,
shippingAddress, city, postalCode,
productName, quantity, price,
isMember, isExpressShipping
```
Terlalu banyak parameter membuat method sulit dibaca, diuji, dan dirawat.

#### 2. Long Method
Method `processOrder()` melakukan terlalu banyak hal sekaligus:
- Validasi customer
- Kalkulasi total & diskon
- Cetak invoice
- Kirim notifikasi

### Metode Refactoring

| Smell | Metode | Hasil |
|---|---|---|
| Long Parameter List | **Introduce Parameter Object** | Parameter dikelompokkan ke `CustomerInfo`, `ShippingInfo`, `OrderItem` |
| Long Method | **Extract Method** | Logika dipecah jadi `validateCustomer()`, `calculateTotal()`, `printInvoice()`, `sendNotification()` |

### Kode Sebelum Refactoring
```java
public void processOrder(String customerName, String customerEmail, String customerPhone,
                         String shippingAddress, String city, String postalCode,
                         String productName, int quantity, double price,
                         boolean isMember, boolean isExpressShipping) {
    // validate customer
    if (customerName == null || customerName.isEmpty()) { ... }
    if (customerEmail == null || !customerEmail.contains("@")) { ... }
    // calculate total
    double total = price * quantity;
    if (isMember) { total = total * 0.9; }
    if (isExpressShipping) { total += 20; } else { total += 10; }
    // print invoice
    System.out.println("Customer: " + customerName);
    // ... 10+ more lines
    // send notification
    if (customerEmail != null) { ... }
    if (customerPhone != null) { ... }
}
```

---

## Soal 2 — `Soal2/Employee.java` (OO Abusers)

### Smell Code yang Ditemukan

#### 1. Switch Statements
Terdapat **dua switch statement** yang sama-sama mengecek field `type`:
- `calculatePay()` — menghitung gaji berdasarkan tipe
- `getRoleDescription()` — mengembalikan deskripsi berdasarkan tipe

Setiap kali tipe karyawan baru ditambahkan, **semua switch harus diubah** — rawan lupa dan bug.

#### 2. Type Codes
Tipe karyawan direpresentasikan sebagai konstanta integer (`FULL_TIME=1`, `PART_TIME=2`, `CONTRACT=3`) bukan sebagai tipe yang sesungguhnya dalam sistem tipe bahasa.

### Metode Refactoring

| Smell | Metode | Hasil |
|---|---|---|
| Switch Statements + Type Codes | **Replace Conditional with Polymorphism** | `Employee` dijadikan `abstract class`; dibuat subclass `FullTimeEmployee`, `PartTimeEmployee`, `ContractEmployee` yang masing-masing mengoverride `calculatePay()` dan `getRoleDescription()` |

### Kode Sebelum Refactoring
```java
public double calculatePay() {
    switch (type) {
        case FULL_TIME: return salary + (salary * 0.2);
        case PART_TIME: return salary + (salary * 0.1);
        case CONTRACT:  return salary;
        default: throw new IllegalArgumentException("Invalid employee type");
    }
}
public String getRoleDescription() {
    switch (type) {
        case FULL_TIME: return "Full Time Employee with benefits";
        case PART_TIME: return "Part Time Employee with limited benefits";
        case CONTRACT:  return "Contract Employee";
        default: return "Unknown";
    }
}
```

---

## Soal 3 — `Soal3/OrderService.java` (The Dispensables)

### Smell Code yang Ditemukan

#### 1. Duplicate Code
Kondisi yang sama ditulis berulang kali:
- `quantity > 0 && price > 0` — muncul **2 kali** (kalkulasi & cek diskon)
- `customerName != null && !customerName.equals("")` — muncul **2 kali** (print nama & cek panjang)
- `productName != null && !productName.equals("")` — muncul duplikat

### Metode Refactoring

| Smell | Metode | Hasil |
|---|---|---|
| Duplicate Code | **Extract Method** + **Consolidate Conditional Expression** | Kondisi berulang diekstrak ke `isValidOrder()` dan `isValidName()`; blok yang terpisah digabung jadi satu kondisi |

### Kode Sebelum Refactoring
```java
if (quantity > 0 && price > 0) {
    total = quantity * price;
}
if (quantity > 0 && price > 0) {   // duplikat!
    if (quantity > 10) { total = total * 0.9; }
}
if (customerName != null && !customerName.equals("")) {
    System.out.println("Customer: " + customerName);
}
if (customerName != null && !customerName.equals("")) {  // duplikat!
    if (customerName.length() > 5) { ... }
}
```

---

## Soal 4 — `Soal4/` (The Couplers)

### Smell Code yang Ditemukan

#### 1. Message Chains — `OrderService.java`
Akses berantai `order.customer.address.city` (3 tingkat) membuat `OrderService` bergantung pada struktur internal `Customer` **dan** `Address` sekaligus. Jika struktur salah satunya berubah, `OrderService` ikut rusak.

#### 2. Feature Envy — `OrderService.java`
Method `printOrder()` terlalu banyak mengakses dan memproses data milik `Customer` (name, email), seolah-olah logika tersebut seharusnya berada di dalam kelas `Customer` itu sendiri.

#### 3. Inappropriate Intimacy — `Order.java`, `Customer.java`, `Address.java`
Semua field bersifat `public`, sehingga kelas luar bisa mengakses dan mengubah data internal secara langsung — melanggar enkapsulasi.

### Metode Refactoring

| Smell | Metode | Hasil |
|---|---|---|
| Message Chains | **Hide Delegate** | `Customer` menambahkan `getCity()` sehingga pemanggil cukup `customer.getCity()`, tidak perlu tahu soal `Address` |
| Feature Envy | **Move Method** (sebagian) | Akses ke data Customer dilakukan via getter, bukan field langsung |
| Inappropriate Intimacy | **Encapsulate Field** | Semua field diubah `private`, disediakan getter |

### Kode Sebelum Refactoring
```java
// Message Chain — 3 tingkat akses
System.out.println("Customer City: " + order.customer.address.city);

// Inappropriate Intimacy — field public diakses langsung
if (order.customer.name != null && !order.customer.name.equals("")) {
    System.out.println("Customer: " + order.customer.name);
}
```
