class Mahasiswa {
    // Data disembunyikan (data hiding)
    private String nama;
    private int umur;

    // protected (bisa diakses turunan / package tertentu)
    protected String jurusan;

    // public (bisa diakses dari mana saja)
    public String kampus;

    // Constructor
    public Mahasiswa(String nama, int umur, String jurusan, String kampus) {
        this.nama = nama;
        this.umur = umur;
        this.jurusan = jurusan;
        this.kampus = kampus;
    }

    // Getter (ambil data)
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    // Setter (ubah data dengan validasi)
    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        } else {
            System.out.println("Umur tidak valid!");
        }
    }

    // Method tampilkan data
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("Kampus: " + kampus);
    }
}