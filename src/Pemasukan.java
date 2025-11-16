public class Pemasukan extends Transaksi {

    public Pemasukan(double nominal, String jenis, String keterangan, String tanggal) {
        super(nominal, jenis, keterangan, tanggal);
    }

    @Override
    public double hitungTotal(double saldoSebelum) {
        return saldoSebelum + nominal;
    }
}
