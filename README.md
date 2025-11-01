# Kompas News App - Technical Test

Aplikasi berita Android menggunakan Jetpack Compose dengan fitur lengkap bookmark, share, dan audio player.

## 📱 Features

### Core Features
- ✅ **Responsive UI** - Material Design 3, sesuai referensi
- ✅ **Share** - Bagikan artikel ke aplikasi lain
- ✅ **Bookmark** - Simpan/hapus artikel (Room Database)
- ✅ **Navigation** - Klik artikel → detail screen dengan judul
- ✅ **Audio Player** - Play audio artikel (bonus feature)

### UI Components
- Hero articles dengan large images
- Article rows dengan thumbnails (80dp, rounded)
- Section headers dengan accent bar
- Hot Topics cards (white cards, elevation)
- Real banner images (ads banner, campaign)
- Breaking News logo (centered, 50dp height)
- Icons right-aligned

## 🏗️ Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material3
- **Architecture:** MVVM
- **DI:** Hilt
- **Database:** Room (bookmarks)
- **Navigation:** Compose Navigation
- **Audio:** ExoPlayer (Media3)
- **Serialization:** Kotlinx Serialization

## 📁 Project Structure

```
app/src/main/
├── java/id/kompas/kompastest/
│   ├── data/              # Repository, Room DB, Models
│   ├── di/                # Hilt modules
│   ├── presentation/      # Screens, ViewModels, Components
│   ├── ui/theme/          # Theme config
│   ├── utlis/             # Extensions, Audio, Images
│   └── MainActivity.kt
│
└── assets/                # JSON data + Images
    ├── *.json (8 files)
    └── *.png (ads, campaign, logo, icons)
```

## 🚀 Installation

```bash
# Clone repository
git clone https://github.com/YOUR_USERNAME/KompasTest.git
cd KompasTest

# Open in Android Studio
# File → Open → Select folder
# Wait for Gradle sync

# Run
# Connect device/emulator → Click Run (▶️)
```

## 📖 How It Works

### Share Article
Klik ikon share → pilih app untuk bagikan

### Bookmark Article
- Klik bookmark → icon berubah (outline → filled)
- Klik lagi → hapus bookmark (filled → outline)
- Data tersimpan di Room Database

### Navigation
Klik artikel → detail screen dengan judul

### Audio Player (Bonus)
Klik headset → audio plays (hardcoded sample URL)

## 🎥 Testing

1. **Launch app** - Check semua section load
2. **Share** - Klik share icon → verify dialog muncul
3. **Bookmark** - Klik icon → verify toggle (● ↔️ ○)
4. **Navigation** - Klik artikel → verify detail screen
5. **Audio** - Klik headset → verify audio plays
6. **Banners** - Klik banner → browser opens

## 📄 License

Created for Kompas Technical Test.

## 👤 Author

Muhammad Hafiz Siregar
