TikTok TV Lite V4 — Android WebView experiment
Ini SOURCE PROJECT, bukan APK siap instal.

Aplikasi membuka TikTok For You di Android WebView. Saat halaman menampilkan teks popup promosi tertentu, JavaScript mencoba mencari dan mengeklik tombol close/X yang terlihat. TikTok dapat mengubah DOM sehingga auto-close tidak dijamin. Ini hanya bekerja di WebView aplikasi ini, bukan Chrome/TV browser lain.

Feed, video, dan LIVE tetap berasal dari TikTok; jadi tidak menjamin lebih ringan saat konten diputar. Tidak melewati login, DRM, atau pembatasan akses.

Build dengan Android Studio + Android SDK: buka folder proyek, lalu Build > Build APK(s). Instal APK di TV. D-Pad diteruskan ke WebView; tombol Back menelusuri halaman sebelumnya.
