class Customer {
    protected String nama;
    protected String id;
    protected int totalBelanja;

    Customer(String nama, String id, int totalBelanja) {
        this.nama = nama;
        this.id = id;
        this.totalBelanja = totalBelanja;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + this.nama + " | ID: " + this.id + " | Total Belanja: Rp " + this.totalBelanja);
    }
}