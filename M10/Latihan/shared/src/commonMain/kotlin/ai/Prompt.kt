package ai

fun susunPrompt(deskripsi: String) = buildString {
    // PERAN
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    // KONTEKS
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi: " + URGENSI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    // FORMAT
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    // CONTOH
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("Kategori Listrik, gedung GKU 2, urgensi Rendah.")
    // DESKRIPSI PELAPOR
    appendLine("Deskripsi pelapor: $deskripsi")
}
