import javax.swing.table.AbstractTableModel;
import java.util.List;

public class tabelModelMahasiswa extends AbstractTableModel {
    List<modelMahasiswa> list;

    public tabelModelMahasiswa(List<modelMahasiswa> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return list.get(rowIndex).getNim();
                case 1:
                    return list.get(rowIndex).getNamaMhs();
                    case 2:
                        return list.get(rowIndex).getEmailMhs();
                        default:
                            return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "NIM";
                case 1:
                    return "Nama Mahasiswa";
                    case 2:
                        return "Email Mahasiswa";
                        default:
                            return null;
        }
    }
}
