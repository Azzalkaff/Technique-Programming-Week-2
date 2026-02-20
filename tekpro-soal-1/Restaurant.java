public class Restaurant {

    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private static byte id = 0;

    public Restaurant() {
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
    }

    public void setStok(int id, int stokBaru) {
        if (stokBaru >= 0) {
            this.stok[id] = stokBaru;
        } else {
            System.out.println("Gagal: Stok tidak boleh negatif!");
        }
    }

    public int getStok(int id) {
        return this.stok[id];
    }

    public void tambahMenuMakanan(String nama, double harga, int stok) {
        this.nama_makanan[id] = nama;
        this.harga_makanan[id] = harga;
        setStok(id, stok); // Menggunakan setter agar tervalidasi
    }

    public void tampilMenuMakanan() {
        for (int i = 0; i <= id; i++) {
            if (!isOutOfStock(i) && nama_makanan[i] != null) {
                System.out.println(nama_makanan[i] + "[" + getStok(i) + "]" + "\tRp. " + harga_makanan[i]);
            }
        }
    }

    public boolean isOutOfStock(int id) {
        return getStok(id) == 0;
    }

    public static void nextId() {
        id++;
    }

    // 4. Pengembangan Fitur (Mini Case): Pemesanan Menu
    public void pesanMenu(String namaPesanan, int jumlahPesan) {
        boolean menuDitemukan = false;
        for (int i = 0; i <= id; i++) {
            if (nama_makanan[i] != null && nama_makanan[i].equalsIgnoreCase(namaPesanan)) {
                menuDitemukan = true;
                // c) Pesan ditolak jika stok tidak mencukupi
                if (getStok(i) >= jumlahPesan) {
                    // b) Stok otomatis berkurang setelah pemesanan
                    setStok(i, getStok(i) - jumlahPesan); 
                    System.out.println("Pesanan berhasil: " + jumlahPesan + " porsi " + nama_makanan[i]);
                } else {
                    System.out.println("Pesanan ditolak: stok " + nama_makanan[i] + " tidak cukup. Sisa stok: " + getStok(i));
                }
                break;
            }
        }
        if (!menuDitemukan) {
            System.out.println("Menu " + namaPesanan + " tidak ditemukan.");
        }
    }
}