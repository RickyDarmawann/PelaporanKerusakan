package com.mycompany.pelaporankerusakan.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Kelas bantu untuk membaca dan menulis satu baris CSV.
 * Setiap kolom dibungkus tanda kutip supaya aman jika isinya
 * mengandung koma atau tanda kutip.
 */
public final class CsvUtil {

    private CsvUtil() {
        // Kelas utilitas, tidak perlu dibuat objeknya
    }

    // Menggabungkan beberapa kolom menjadi satu baris CSV
    public static String gabung(String... kolom) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            String isi = kolom[i].replace("\r", " ").replace("\n", " ");
            sb.append('"').append(isi.replace("\"", "\"\"")).append('"');
        }
        return sb.toString();
    }

    // Memecah satu baris CSV menjadi daftar kolom
    public static List<String> pisah(String baris) {
        List<String> hasil = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean dalamKutip = false;

        for (int i = 0; i < baris.length(); i++) {
            char c = baris.charAt(i);

            if (dalamKutip) {
                if (c == '"') {
                    if (i + 1 < baris.length() && baris.charAt(i + 1) == '"') {
                        sb.append('"');
                        i++;
                    } else {
                        dalamKutip = false;
                    }
                } else {
                    sb.append(c);
                }
            } else if (c == '"') {
                dalamKutip = true;
            } else if (c == ',') {
                hasil.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        hasil.add(sb.toString());
        return hasil;
    }
}
