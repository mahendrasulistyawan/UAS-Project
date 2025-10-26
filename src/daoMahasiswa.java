import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class daoMahasiswa {
    final String NAMA_TABEL = "students";
    final String INSERT = "INSERT INTO " + NAMA_TABEL + " (nim, NmMhs, Email) VALUES(?, ?, ?)";
    final String UPDATE = "UPDATE students " + NAMA_TABEL + " SET NmMhs = ?, Email = ? WHERE nim = ?";
    final String DELETE = "DELETE FROM " + NAMA_TABEL + " WHERE nim = ?";
    final String SELECT = "SELECT * FROM " + NAMA_TABEL;
    final String CARI = "SELECT * FROM " + NAMA_TABEL + " WHERE nim = ?";

    //konstruktor
    public daoMahasiswa() {

    }

    public void insert(modelMahasiswa mhs){
        PreparedStatement statementCari = null;
        PreparedStatement statementInsert = null;
        Connection conn =  null;
        try{
            conn = DatabaseConnection.KoneksiDB();
            statementCari = conn.prepareStatement(CARI);
            statementCari.setString(1, mhs.getNim());
            ResultSet rs = statementCari.executeQuery();
            if(rs.next()){
                JOptionPane.showMessageDialog(null, "Data Sudah Ada");
            }else{
                statementInsert = conn.prepareStatement(INSERT);
                statementInsert.setString(1, mhs.getNim());
                statementInsert.setString(2, mhs.getNamaMhs());
                statementInsert.setString(3, mhs.getEmailMhs());
                statementInsert.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
                System.out.println("Melakukan Insert Data");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }finally {
            try{
                if (statementCari != null)statementCari.close();
                if (statementInsert != null)statementInsert.close();
                if(conn != null)conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(daoMahasiswa.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }

    public void update(modelMahasiswa mhs){
        PreparedStatement statementUpdate = null;
        Connection conn =  null;
        try{
            conn = DatabaseConnection.KoneksiDB();
            statementUpdate = conn.prepareStatement(UPDATE);
            statementUpdate.setString(1, mhs.getNamaMhs());
            statementUpdate.setString(2, mhs.getEmailMhs());
            statementUpdate.setString(3, mhs.getNim());
            statementUpdate.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah");
            System.out.println("Melakukan Update Data");
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }finally {
            try {
                if(!statementUpdate.isClosed())statementUpdate.close();
                if(!conn.isClosed())conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(daoMahasiswa.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    public void delete(String id){
        PreparedStatement statementDelete = null;
        Connection conn =  null;
        try{
            conn = DatabaseConnection.KoneksiDB();
            statementDelete = conn.prepareStatement(DELETE);
            statementDelete.setString(1,id);
            statementDelete.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil dihapus");
            System.out.println("Melakukan Delete Data");
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        finally {
            try {
                if(!statementDelete.isClosed())statementDelete.close();
                if(!conn.isClosed())conn.close();
            }
            catch (SQLException ex) {
                Logger.getLogger(daoMahasiswa.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public List<modelMahasiswa> getAll(){
        List<modelMahasiswa> list = null;
        Connection conn =  DatabaseConnection.KoneksiDB();
        PreparedStatement statement = null;
        try{
            list = new ArrayList<>();
            conn = DatabaseConnection.KoneksiDB();
            statement = conn.prepareStatement(SELECT);
            ResultSet rs = statement.executeQuery();
            while(rs.next()){
                modelMahasiswa mhs = new modelMahasiswa();
                mhs.setNim(rs.getString("nim"));
                mhs.setNamaMhs(rs.getString("NmMhs"));
                mhs.setEmailMhs(rs.getString("Email"));
                list.add(mhs);
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        finally {
            try{
                if(statement != null)statement.close();
                if(conn != null)conn.close();
            }
            catch (SQLException ex) {
                Logger.getLogger(daoMahasiswa.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }

    public List<modelMahasiswa> getCari(String keys){
        List<modelMahasiswa> list = null;
        Connection conn =  DatabaseConnection.KoneksiDB();
        PreparedStatement statement = null;
        try{
            list = new ArrayList<>();
            conn = DatabaseConnection.KoneksiDB();
            statement = conn.prepareStatement(CARI);
            statement.setString(1,keys);
            ResultSet rs = statement.executeQuery();
            while(rs.next()){
                modelMahasiswa mhs = new modelMahasiswa();
                mhs.setNim(rs.getString("nim"));
                mhs.setNamaMhs(rs.getString("NmMhs"));
                mhs.setEmailMhs(rs.getString("Email"));
                list.add(mhs);
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }finally {
            try{
                if(statement != null)statement.close();
                if(conn != null)conn.close();
            }
            catch (SQLException ex) {
                Logger.getLogger(daoMahasiswa.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }
}
