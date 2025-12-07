class UjiBarang {
    public static void main(String[] args) {
        System.out.println("=== INVENTARIS TOKO NADAKITA ===");

        Barang gitar = new Barang("GTR-001", "Gitar Akustik Yamaha");
        gitar.ubahHarga(1500000.0);
        gitar.tambahStok(5);
        gitar.tampilInfo();

        Barang drum = new Barang("DRM-001", "Drum Set Pearl", 8500000.0, 3);
        drum.tampilInfo();
    }
}