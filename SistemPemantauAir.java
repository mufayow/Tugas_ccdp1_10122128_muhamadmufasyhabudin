/**
 * Kelas {@code SistemPemantauAir} berfungsi untuk memantau ketinggian air
 * menggunakan sensor ultrasonik dan mengontrol pompa air secara otomatis
 * berdasarkan level ketinggian yang terdeteksi.
 * <p>
 * Sistem ini merupakan implementasi sederhana dari teknologi Internet of Things (IoT)
 * yang dapat digunakan untuk memantau kondisi air secara real-time dan mengirimkan
 * data ke server atau aplikasi monitoring.
 * </p>
 *
 * @author Muhamad Mufa Syhabudin
 * @version 1.0
 * @since 2025-11-10
 */
public class SistemPemantauAir {

    private double ketinggianAir;
    private boolean statusPompa;

    /**
     * Konstruktor untuk membuat objek {@code SistemPemantauAir} dengan nilai awal ketinggian air.
     *
     * @param ketinggianAwal nilai awal ketinggian air dalam satuan sentimeter.
     */
    public SistemPemantauAir(double ketinggianAwal) {
        this.ketinggianAir = ketinggianAwal;
        this.statusPompa = false;
    }

    /**
     * Mengembalikan nilai ketinggian air terkini.
     *
     * @return ketinggian air dalam satuan sentimeter.
     */
    public double getKetinggianAir() {
        return ketinggianAir;
    }

    /**
     * Mengatur nilai ketinggian air baru berdasarkan pembacaan sensor.
     *
     * @param ketinggianAir nilai baru ketinggian air dalam satuan sentimeter.
     */
    public void setKetinggianAir(double ketinggianAir) {
        this.ketinggianAir = ketinggianAir;
    }

    /**
     * Mengontrol pompa air secara otomatis berdasarkan nilai ketinggian air.
     *
     * @param batasMin ambang batas minimum ketinggian air (cm).
     * @param batasMax ambang batas maksimum ketinggian air (cm).
     * @throws IllegalArgumentException jika batas minimum lebih besar dari batas maksimum.
     */
    public void kontrolPompa(double batasMin, double batasMax) throws IllegalArgumentException {
        if (batasMin > batasMax) {
            throw new IllegalArgumentException("Batas minimum tidak boleh lebih besar dari batas maksimum.");
        }

        if (ketinggianAir < batasMin) {
            statusPompa = true;
        } else if (ketinggianAir > batasMax) {
            statusPompa = false;
        }
    }

    /**
     * Mengecek apakah pompa dalam keadaan menyala.
     *
     * @return {@code true} jika pompa menyala, {@code false} jika pompa mati.
     */
    public boolean isPompaAktif() {
        return statusPompa;
    }

    /**
     * Menampilkan informasi status sistem pemantauan air ke layar konsol.
     */
    public void tampilkanStatus() {
        System.out.println("Ketinggian air: " + ketinggianAir + " cm");
        System.out.println("Status pompa: " + (statusPompa ? "MENYALA" : "MATI"));
    }
}
