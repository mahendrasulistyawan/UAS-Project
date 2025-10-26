
import java.util.List;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author IMBA PC
 */
public class ControllerMahasiswa {
    MainFrame form;
    daoMahasiswa dao;
    List<modelMahasiswa> listMahasiswa;
    public ControllerMahasiswa(MainFrame form){
        this.form = form;
        dao = new daoMahasiswa();
    }
    public void reset(){
        form.getTxtNim().setText("");
        form.getTxtNama().setText("");
        form.getTxtEmail().setText("");
        form.getBtnSimpan().setEnabled(true);
        form.getBtnBatal().setEnabled(true);
        form.getBtnHapus().setEnabled(false);
        form.getBtnUbah().setEnabled(false);
        form.getBtnCetak().setEnabled(true);
        form.getTxtNim().setEditable(true);
        form.getBtnRefresh().setEnabled(true);
        form.getTxtNim().requestFocus();
    }
    public void tampiltabel(){
        listMahasiswa = dao.getAll();
        tabelModelMahasiswa tabel = new tabelModelMahasiswa(listMahasiswa);
        form.getTblStudent().setModel(tabel);
    }
    public void isiField(int row){
        form.getTxtNim().setText(String.valueOf(listMahasiswa.get(row).getNim()));
        form.getTxtNama().setText(String.valueOf(listMahasiswa.get(row).getNamaMhs()));
        form.getTxtEmail().setText(String.valueOf(listMahasiswa.get(row).getEmailMhs()));
        form.getTxtNim().setEnabled(false);
        form.getBtnSimpan().setEnabled(true);
        form.getBtnBatal().setEnabled(true);
        form.getBtnCetak().setEnabled(true);
        form.getBtnUbah().setEnabled(true);
        form.getBtnHapus().setEnabled(true);
        form.getBtnRefresh().setEnabled(true);
    }
    private modelMahasiswa getDataFromMahasiswa(){
        modelMahasiswa mhs = new modelMahasiswa();
        mhs.setNim(form.getTxtNim().getText().trim());
        mhs.setNamaMhs(form.getTxtNama().getText().trim());
        mhs.setEmailMhs(form.getTxtEmail().getText().trim());
        return mhs;
    }
    public void insert(){
        modelMahasiswa mhs = getDataFromMahasiswa();
        if(mhs.getNim().isEmpty()){
            JOptionPane.showMessageDialog(form, "Nim Tidak Boleh Kosong!!");
        }else{
            dao.insert(mhs);
        }
    }public void update(){
        modelMahasiswa mhs = getDataFromMahasiswa();
        dao.update(mhs);
    }
    public void delete(){
        if(!form.getTxtNim().getText().isEmpty()){
            String nim = form.getTxtNim().getText();
            dao.delete(nim);
        }else{
            JOptionPane.showMessageDialog(form, "Pilih Data yang akan dihapus!!");
        }
    }
    public void cari(){
        listMahasiswa = dao.getCari(form.getTxtNim().getText().trim());
        tabelModelMahasiswa tabel = new tabelModelMahasiswa(listMahasiswa);
        form.getTblStudent().setModel(tabel);
    }
}
