public class Pengeluaran extends Transaksi {

    public Pengeluaran(double nominal, String jenis, String keterangan, String tanggal) {
        super(nominal, jenis, keterangan, tanggal);
    }

    @Override
    public double hitungTotal(double saldoSebelum) {
        return saldoSebelum - nominal;
    }
}
