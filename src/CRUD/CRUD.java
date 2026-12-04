package CRUD;

import java.sql.*;
import javax.swing.JOptionPane;

public class CRUD {

    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/jasa_2410010062";
    public Connection koneksidb;

    // pelanggan
    public String VAR_ID_PELANGGAN, VAR_KODE_PELANGGAN, VAR_NAMA_PELANGGAN, VAR_JENIS_KELAMIN_PELANGGAN,
            VAR_NO_TELP_PELANGGAN, VAR_ALAMAT_PELANGGAN = null;
    // paket
    public String VAR_ID_PAKET, VAR_NAMA_PAKET, VAR_HARGA_PAKET = null;
    // transaksi
    public String VAR_ID_TRX, VAR_KODE_TRX, VAR_TGL_TRX, VAR_TOTAL_BAYAR, VAR_STATUS,
            VAR_ID_PELANGGAN_TRX, VAR_USER_ID, VAR_TRX_SELESAI = null;
    // detail_transaksi
    public String VAR_DETAIL_ID, VAR_ID_TRX_DETAIL, VAR_ID_PAKET_DETAIL, VAR_JUMLAH, VAR_SUB_TOTAL = null;
    // users
    public String VAR_USERNAME, VAR_NO_TELP, VAR_PASSWORD, VAR_NAME, VAR_ROLE = null;

    public boolean DUPLIKASI = false;

    public CRUD() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public CRUD(String username, String password) {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== pelanggan =====================
    // id_pelanggan AUTO_INCREMENT -> tidak diisi saat simpan
    public void simpanPelanggan(String kode, String nama, String jenisKelamin, String noTelp, String alamat) {
        try {
            String sqlSimpan = "insert into pelanggan (kode_pelanggan, nama_pelanggan, jenis_kelamin_pelanggan, "
                    + "no_telp_pelanggan, alamat_pelanggan) values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM pelanggan WHERE kode_pelanggan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PELANGGAN = data.getString("id_pelanggan");
                this.VAR_KODE_PELANGGAN = data.getString("kode_pelanggan");
                this.VAR_NAMA_PELANGGAN = data.getString("nama_pelanggan");
                this.VAR_JENIS_KELAMIN_PELANGGAN = data.getString("jenis_kelamin_pelanggan");
                this.VAR_NO_TELP_PELANGGAN = data.getString("no_telp_pelanggan");
                this.VAR_ALAMAT_PELANGGAN = data.getString("alamat_pelanggan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, nama);
                perintah.setString(3, jenisKelamin);
                perintah.setString(4, noTelp);
                perintah.setString(5, alamat);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePelanggan(String kode, String nama, String jenisKelamin, String noTelp, String alamat) {
        try {
            String sql = "INSERT INTO pelanggan (kode_pelanggan,nama_pelanggan,jenis_kelamin_pelanggan,no_telp_pelanggan,alamat_pelanggan) value"
                    + "('" + kode + "', '" + nama + "', '" + jenisKelamin + "', '" + noTelp + "', '" + alamat + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPelanggan(int idPelanggan, String kode, String nama, String jenisKelamin, String noTelp, String alamat) {
        try {
            String sqlUbah = "update pelanggan set kode_pelanggan=?, nama_pelanggan=?, jenis_kelamin_pelanggan=?, "
                    + "no_telp_pelanggan=?, alamat_pelanggan=? where id_pelanggan=?";

            // <=> = perbandingan aman untuk kolom yang boleh NULL
            String duplikasi = "SELECT * FROM pelanggan WHERE id_pelanggan = ? AND kode_pelanggan = ? AND nama_pelanggan = ? "
                    + "AND jenis_kelamin_pelanggan <=> ? AND no_telp_pelanggan <=> ? AND alamat_pelanggan <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idPelanggan);
            cekduplikasi.setString(2, kode);
            cekduplikasi.setString(3, nama);
            cekduplikasi.setString(4, jenisKelamin);
            cekduplikasi.setString(5, noTelp);
            cekduplikasi.setString(6, alamat);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PELANGGAN = data.getString("id_pelanggan");
                this.VAR_KODE_PELANGGAN = data.getString("kode_pelanggan");
                this.VAR_NAMA_PELANGGAN = data.getString("nama_pelanggan");
                this.VAR_JENIS_KELAMIN_PELANGGAN = data.getString("jenis_kelamin_pelanggan");
                this.VAR_NO_TELP_PELANGGAN = data.getString("no_telp_pelanggan");
                this.VAR_ALAMAT_PELANGGAN = data.getString("alamat_pelanggan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, kode);
                perintah.setString(2, nama);
                perintah.setString(3, jenisKelamin);
                perintah.setString(4, noTelp);
                perintah.setString(5, alamat);
                perintah.setInt(6, idPelanggan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPelanggan(int idPelanggan) {
        try {
            String sqlHapus = "delete from pelanggan where id_pelanggan = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idPelanggan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== paket =====================
    public void simpanPaket(String namaPaket, double hargaPaket) {
        try {
            String sqlSimpan = "insert into paket (nama_paket, harga_paket) values(?,?)";

            String duplikasi = "SELECT * FROM paket WHERE nama_paket = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, namaPaket);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PAKET = data.getString("id_paket");
                this.VAR_NAMA_PAKET = data.getString("nama_paket");
                this.VAR_HARGA_PAKET = data.getString("harga_paket");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, namaPaket);
                perintah.setDouble(2, hargaPaket);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePaket(String namaPaket, double hargaPaket) {
        try {
            String sql = "INSERT INTO paket (nama_paket,harga_paket) value"
                    + "('" + namaPaket + "', '" + hargaPaket + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPaket(int idPaket, String namaPaket, double hargaPaket) {
        try {
            String sqlUbah = "update paket set nama_paket=?, harga_paket=? where id_paket=?";

            String duplikasi = "SELECT * FROM paket WHERE id_paket = ? AND nama_paket = ? AND harga_paket = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idPaket);
            cekduplikasi.setString(2, namaPaket);
            cekduplikasi.setDouble(3, hargaPaket);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_PAKET = data.getString("id_paket");
                this.VAR_NAMA_PAKET = data.getString("nama_paket");
                this.VAR_HARGA_PAKET = data.getString("harga_paket");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, namaPaket);
                perintah.setDouble(2, hargaPaket);
                perintah.setInt(3, idPaket);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPaket(int idPaket) {
        try {
            String sqlHapus = "delete from paket where id_paket = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idPaket);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== transaksi =====================
    // tgl_trx & trx_selesai bertipe DATETIME -> pakai java.sql.Timestamp (trxSelesai boleh null)
    public void simpanTransaksi(String kodeTrx, Timestamp tglTrx, double totalBayar, String status,
            int idPelanggan, int userId, Timestamp trxSelesai) {
        try {
            String sqlSimpan = "insert into transaksi (kode_trx, tgl_trx, total_bayar, status, id_pelanggan, user_id, trx_selesai) "
                    + "values(?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM transaksi WHERE kode_trx = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kodeTrx);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_TRX = data.getString("id_trx");
                this.VAR_KODE_TRX = data.getString("kode_trx");
                this.VAR_TGL_TRX = data.getString("tgl_trx");
                this.VAR_TOTAL_BAYAR = data.getString("total_bayar");
                this.VAR_STATUS = data.getString("status");
                this.VAR_ID_PELANGGAN_TRX = data.getString("id_pelanggan");
                this.VAR_USER_ID = data.getString("user_id");
                this.VAR_TRX_SELESAI = data.getString("trx_selesai");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kodeTrx);
                perintah.setTimestamp(2, tglTrx);
                perintah.setDouble(3, totalBayar);
                perintah.setString(4, status);
                perintah.setInt(5, idPelanggan);
                perintah.setInt(6, userId);
                perintah.setTimestamp(7, trxSelesai);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveTransaksi(String kodeTrx, Timestamp tglTrx, double totalBayar, String status,
            int idPelanggan, int userId, Timestamp trxSelesai) {
        try {
            String selesai = (trxSelesai == null) ? "NULL" : "'" + trxSelesai + "'";
            String sql = "INSERT INTO transaksi (kode_trx,tgl_trx,total_bayar,status,id_pelanggan,user_id,trx_selesai) value"
                    + "('" + kodeTrx + "', '" + tglTrx + "', '" + totalBayar + "', '" + status + "', '"
                    + idPelanggan + "', '" + userId + "', " + selesai + ")";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTransaksi(int idTrx, String kodeTrx, Timestamp tglTrx, double totalBayar, String status,
            int idPelanggan, int userId, Timestamp trxSelesai) {
        try {
            String sqlUbah = "update transaksi set kode_trx=?, tgl_trx=?, total_bayar=?, status=?, "
                    + "id_pelanggan=?, user_id=?, trx_selesai=? where id_trx=?";

            String duplikasi = "SELECT * FROM transaksi WHERE id_trx = ? AND kode_trx = ? AND tgl_trx = ? "
                    + "AND total_bayar <=> ? AND status <=> ? AND id_pelanggan <=> ? AND user_id <=> ? AND trx_selesai <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idTrx);
            cekduplikasi.setString(2, kodeTrx);
            cekduplikasi.setTimestamp(3, tglTrx);
            cekduplikasi.setDouble(4, totalBayar);
            cekduplikasi.setString(5, status);
            cekduplikasi.setInt(6, idPelanggan);
            cekduplikasi.setInt(7, userId);
            cekduplikasi.setTimestamp(8, trxSelesai);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_TRX = data.getString("id_trx");
                this.VAR_KODE_TRX = data.getString("kode_trx");
                this.VAR_TGL_TRX = data.getString("tgl_trx");
                this.VAR_TOTAL_BAYAR = data.getString("total_bayar");
                this.VAR_STATUS = data.getString("status");
                this.VAR_ID_PELANGGAN_TRX = data.getString("id_pelanggan");
                this.VAR_USER_ID = data.getString("user_id");
                this.VAR_TRX_SELESAI = data.getString("trx_selesai");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, kodeTrx);
                perintah.setTimestamp(2, tglTrx);
                perintah.setDouble(3, totalBayar);
                perintah.setString(4, status);
                perintah.setInt(5, idPelanggan);
                perintah.setInt(6, userId);
                perintah.setTimestamp(7, trxSelesai);
                perintah.setInt(8, idTrx);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTransaksi(int idTrx) {
        try {
            // detail_transaksi ikut terhapus otomatis (ON DELETE CASCADE)
            String sqlHapus = "delete from transaksi where id_trx = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idTrx);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== detail_transaksi =====================
    public void simpanDetailTransaksi(int idTrx, int idPaket, int jumlah, double subTotal) {
        try {
            String sqlSimpan = "insert into detail_transaksi (id_trx, id_paket, jumlah, sub_total) values(?,?,?,?)";

            String duplikasi = "SELECT * FROM detail_transaksi WHERE id_trx = ? AND id_paket = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idTrx);
            cekduplikasi.setInt(2, idPaket);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_DETAIL_ID = data.getString("detail_id");
                this.VAR_ID_TRX_DETAIL = data.getString("id_trx");
                this.VAR_ID_PAKET_DETAIL = data.getString("id_paket");
                this.VAR_JUMLAH = data.getString("jumlah");
                this.VAR_SUB_TOTAL = data.getString("sub_total");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idTrx);
                perintah.setInt(2, idPaket);
                perintah.setInt(3, jumlah);
                perintah.setDouble(4, subTotal);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveDetailTransaksi(int idTrx, int idPaket, int jumlah, double subTotal) {
        try {
            String sql = "INSERT INTO detail_transaksi (id_trx,id_paket,jumlah,sub_total) value"
                    + "('" + idTrx + "', '" + idPaket + "', '" + jumlah + "', '" + subTotal + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahDetailTransaksi(int detailId, int idTrx, int idPaket, int jumlah, double subTotal) {
        try {
            String sqlUbah = "update detail_transaksi set id_trx=?, id_paket=?, jumlah=?, sub_total=? where detail_id=?";

            String duplikasi = "SELECT * FROM detail_transaksi WHERE detail_id = ? AND id_trx <=> ? AND id_paket <=> ? "
                    + "AND jumlah = ? AND sub_total <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, detailId);
            cekduplikasi.setInt(2, idTrx);
            cekduplikasi.setInt(3, idPaket);
            cekduplikasi.setInt(4, jumlah);
            cekduplikasi.setDouble(5, subTotal);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_DETAIL_ID = data.getString("detail_id");
                this.VAR_ID_TRX_DETAIL = data.getString("id_trx");
                this.VAR_ID_PAKET_DETAIL = data.getString("id_paket");
                this.VAR_JUMLAH = data.getString("jumlah");
                this.VAR_SUB_TOTAL = data.getString("sub_total");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idTrx);
                perintah.setInt(2, idPaket);
                perintah.setInt(3, jumlah);
                perintah.setDouble(4, subTotal);
                perintah.setInt(5, detailId);
                int hasil = perintah.executeUpdate();
                if (hasil > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusDetailTransaksi(int detailId) {
        try {
            String sqlHapus = "delete from detail_transaksi where detail_id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, detailId);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== users =====================
    public void simpanUser(String username, String noTelp, String password, String name, String role) {
        try {
            String sqlSimpan = "insert into users (username, no_telp, password, name, role) values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM users WHERE username = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, username);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_USERNAME = data.getString("username");
                this.VAR_NO_TELP = data.getString("no_telp");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_NAME = data.getString("name");
                this.VAR_ROLE = data.getString("role");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, username);
                perintah.setString(2, noTelp);
                perintah.setString(3, password);
                perintah.setString(4, name);
                perintah.setString(5, role);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveUser(String username, String noTelp, String password, String name, String role) {
        try {
            String sql = "INSERT INTO users (username,no_telp,password,name,role) value"
                    + "('" + username + "', '" + noTelp + "', '" + password + "', '" + name + "', '" + role + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

        public void ubahUser(int userId, String username, String noTelp, String password, String name, String role) {
        try {
            String sqlUbah = "update users set username=?, no_telp=?, password=?, name=?, role=? where user_id=?";

            String duplikasi = "SELECT * FROM users WHERE user_id = ? AND username = ? AND no_telp <=> ? AND password = ? "
                    + "AND name <=> ? AND role <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, userId);
            cekduplikasi.setString(2, username);
            cekduplikasi.setString(3, noTelp);
            cekduplikasi.setString(4, password);
            cekduplikasi.setString(5, name);
            cekduplikasi.setString(6, role);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_USERNAME = data.getString("username");
                this.VAR_NO_TELP = data.getString("no_telp");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_NAME = data.getString("name");
                this.VAR_ROLE = data.getString("role");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, username);
                perintah.setString(2, noTelp);
                perintah.setString(3, password);
                perintah.setString(4, name);
                perintah.setString(5, role);
                perintah.setInt(6, userId);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

            public void hapusUser(int userId) {
        try {
            String sqlHapus = "delete from users where user_id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, userId);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}