public abstract class Transaksi {
    protected double nominal;
    protected String jenis;
    protected String keterangan;
    protected String tanggal;

    public Transaksi(double nominal, String jenis, String keterangan, String tanggal) {
        this.nominal = nominal;
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.tanggal = tanggal;
    }

    public abstract double hitungTotal(double saldoSebelum);

    public double getNominal() { return nominal; }
    public String getJenis() { return jenis; }
    public String getKeterangan() { return keterangan; }
    public String getTanggal() { return tanggal; }
}
