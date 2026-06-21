# Kalkulator Zakat Emas 🪙

A mobile application developed for Android to calculate **Gold Zakat (Zakat Emas)** based on standard Malaysian Islamic rules and calculations. 

The application distinguishes between two main categories of gold: **Emas Disimpan (Kept Gold)** and **Emas Dipakai (Worn Gold/Jewelry)**, applying the respective *Nisab* and *Uruf* rules correctly.

---

## 🚀 Ciri-Ciri Utama (Features)

- **Dua Kategori Pengiraan**: Sokongan penuh untuk pengiraan zakat bagi **Emas Disimpan** dan **Emas Dipakai**.
- **Logik Nisab & Uruf Tepat**:
  - **Emas Disimpan**: Nilai ambang (nisab) sebanyak **85g**. Zakat sebanyak **2.5%** dikenakan ke atas **keseluruhan** nilai emas jika beratnya mencapai/melebihi nisab.
  - **Emas Dipakai**: Nilai pengecualian (uruf) sebanyak **200g** (lalai/default). Zakat sebanyak **2.5%** dikenakan hanya ke atas **berat yang melebihi** had uruf sahaja.
- **Reka Bentuk Responsif**: Menggunakan reka bentuk mesra pengguna dengan skrin tatal (*ScrollView*) bagi memastikan keserasian semua saiz skrin.
- **Pengendalian Ralat Teguh (Robust Error Handling)**: Mengesahkan input kosong dan input tidak sah (bukan nombor) secara automatik bagi mengelakkan crash aplikasi.
- **Butang Perkongsian & Info**: Ciri berkongsi aplikasi dan halaman info mengenai pemangun.

---

## 📐 Formula Pengiraan Zakat Emas

Aplikasi ini menggunakan formula rasmi yang digunapakai oleh institusi zakat di Malaysia (cth. Lembaga Zakat Selangor):

### 1. Emas Disimpan (Kept Gold)
*Nisab: 85 gram*
- **Jika Berat < 85g**: Zakat = RM 0.00
- **Jika Berat ≥ 85g**:
  $$\text{Zakat} = \text{Berat Emas (g)} \times \text{Harga Semasa (RM/g)} \times 2.5\%$$

### 2. Emas Dipakai (Worn Gold/Jewelry)
*Had Uruf: 200 gram (lalai)*
- **Jika Berat ≤ 200g**: Zakat = RM 0.00
- **Jika Berat > 200g**:
  $$\text{Zakat} = (\text{Berat Emas} - 200\text{g}) \times \text{Harga Semasa (RM/g)} \times 2.5\%$$

---

## 🛠️ Cara Pemasangan & Pembinaan (Setup & Build)

### Prasyarat:
- [Android Studio Jellyfish / Koala](https://developer.android.com/studio) atau versi terkini.
- JDK 17 ke atas.
- Android SDK API 24 (minSdk) hingga API 36 (targetSdk).

### Langkah-langkah:
1. **Klon Repositori**:
   ```bash
   git clone https://github.com/Pamie09/ZakatEmasCalculator.git
   ```
2. **Buka Projek**:
   Buka folder projek menggunakan **Android Studio**.
3. **Bina Aplikasi**:
   Gunakan arahan Gradle wrapper berikut untuk membina APK:
   - **Windows (PowerShell/CMD)**:
     ```powershell
     .\gradlew.bat assembleDebug
     ```
   - **Linux / macOS**:
     ```bash
     ./gradlew assembleDebug
     ```

---

## 👨‍💻 Maklumat Pembangun

- **Nama**: Muhammad Fahmi bin Md Saini
- **No. Matrik**: 2024764375
- **Kursus**: Pembangunan Aplikasi Android

---

## 📄 Lesen

Projek ini dilesenkan di bawah lesen MIT. Sila rujuk fail [LICENSE](LICENSE) (jika ada) untuk maklumat lanjut.
