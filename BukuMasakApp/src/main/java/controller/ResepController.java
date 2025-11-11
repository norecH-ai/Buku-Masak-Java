package controller;

import com.bukumasak.model.Resep;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ResepController implements Initializable {
    
    // Komponen dari FXML
    @FXML
    private TableView<Resep> tableResep;
    
    @FXML
    private TableColumn<Resep, String> colNamaResep;
    
    @FXML
    private TableColumn<Resep, String> colKategori;
    
    @FXML
    private TableColumn<Resep, Integer> colPorsi;
    
    @FXML
    private TableColumn<Resep, LocalDate> colTanggal;
    
    @FXML
    private TextField txtNamaResep;
    
    @FXML
    private ComboBox<String> cmbKategori;
    
    @FXML
    private TextArea txtBahan;
    
    @FXML
    private TextArea txtCaraMasak;
    
    @FXML
    private Spinner<Integer> spinPorsi;
    
    @FXML
    private DatePicker dateTanggal;
    
    // ObservableList untuk menyimpan data (tanpa database)
    private ObservableList<Resep> dataResep;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inisialisasi ObservableList
        dataResep = FXCollections.observableArrayList();
        
        // Setup kolom table dengan PropertyValueFactory
        colNamaResep.setCellValueFactory(new PropertyValueFactory<>("namaResep"));
        colKategori.setCellValueFactory(new PropertyValueFactory<>("kategori"));
        colPorsi.setCellValueFactory(new PropertyValueFactory<>("porsi"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggalDibuat"));
        
        // Set data ke table
        tableResep.setItems(dataResep);
        
        // Setup Spinner untuk porsi
        SpinnerValueFactory<Integer> valueFactory = 
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 20, 4);
        spinPorsi.setValueFactory(valueFactory);
        
        // Setup ComboBox kategori
        cmbKategori.setItems(FXCollections.observableArrayList(
            "Makanan Utama", "Makanan Ringan", "Minuman", "Dessert"
        ));
        
        // Event listener ketika baris table diklik
        tableResep.getSelectionModel().selectedItemProperty()
            .addListener((obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    isiFormDariTable(newSelection);
                }
            });
        
        // Tambah data dummy untuk testing
        tambahDataDummy();
    }
    
    // Method untuk menambah resep baru
    @FXML
    private void tambahResep() {
        // Validasi input
        if (txtNamaResep.getText().isEmpty()) {
            showAlert("Error", "Nama resep tidak boleh kosong!");
            return;
        }
        
        if (cmbKategori.getValue() == null) {
            showAlert("Error", "Pilih kategori resep!");
            return;
        }
        
        if (dateTanggal.getValue() == null) {
            showAlert("Error", "Pilih tanggal dibuat!");
            return;
        }
        
        // Buat objek Resep baru
        Resep resepBaru = new Resep();
        resepBaru.setNamaResep(txtNamaResep.getText());
        resepBaru.setKategori(cmbKategori.getValue());
        resepBaru.setBahan(txtBahan.getText());
        resepBaru.setCaraMasak(txtCaraMasak.getText());
        resepBaru.setPorsi(spinPorsi.getValue());
        resepBaru.setTanggalDibuat(dateTanggal.getValue());
        
        // Tambahkan ke ObservableList (table otomatis refresh)
        dataResep.add(resepBaru);
        
        // Clear form
        clearForm();
        
        showAlert("Sukses", "Resep berhasil ditambahkan!");
    }
    
    // Method untuk update resep yang dipilih
    @FXML
    private void updateResep() {
        // Ambil resep yang dipilih dari table
        Resep resepDipilih = tableResep.getSelectionModel().getSelectedItem();
        
        if (resepDipilih == null) {
            showAlert("Error", "Pilih resep yang ingin diupdate!");
            return;
        }
        
        // Validasi input
        if (txtNamaResep.getText().isEmpty()) {
            showAlert("Error", "Nama resep tidak boleh kosong!");
            return;
        }
        
        // Update data resep yang dipilih
        resepDipilih.setNamaResep(txtNamaResep.getText());
        resepDipilih.setKategori(cmbKategori.getValue());
        resepDipilih.setBahan(txtBahan.getText());
        resepDipilih.setCaraMasak(txtCaraMasak.getText());
        resepDipilih.setPorsi(spinPorsi.getValue());
        resepDipilih.setTanggalDibuat(dateTanggal.getValue());
        
        // Refresh table (penting!)
        tableResep.refresh();
        
        clearForm();
        showAlert("Sukses", "Resep berhasil diupdate!");
    }
    
    // Method untuk hapus resep
    @FXML
    private void hapusResep() {
        Resep resepDipilih = tableResep.getSelectionModel().getSelectedItem();
        
        if (resepDipilih == null) {
            showAlert("Error", "Pilih resep yang ingin dihapus!");
            return;
        }
        
        // Konfirmasi hapus
        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi Hapus");
        konfirmasi.setHeaderText("Hapus Resep?");
        konfirmasi.setContentText("Apakah Anda yakin ingin menghapus resep: " 
                                  + resepDipilih.getNamaResep() + "?");
        
        if (konfirmasi.showAndWait().get() == ButtonType.OK) {
            dataResep.remove(resepDipilih);
            clearForm();
            showAlert("Sukses", "Resep berhasil dihapus!");
        }
    }
    
    // Method untuk clear form
    @FXML
    private void clearForm() {
        txtNamaResep.clear();
        cmbKategori.setValue(null);
        txtBahan.clear();
        txtCaraMasak.clear();
        spinPorsi.getValueFactory().setValue(4);
        dateTanggal.setValue(null);
        tableResep.getSelectionModel().clearSelection();
    }
    
    // Method untuk isi form dari data table yang diklik
    private void isiFormDariTable(Resep resep) {
        txtNamaResep.setText(resep.getNamaResep());
        cmbKategori.setValue(resep.getKategori());
        txtBahan.setText(resep.getBahan());
        txtCaraMasak.setText(resep.getCaraMasak());
        spinPorsi.getValueFactory().setValue(resep.getPorsi());
        dateTanggal.setValue(resep.getTanggalDibuat());
    }
    
    // Method untuk show alert/dialog
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    // Method untuk tambah data dummy (untuk testing)
    private void tambahDataDummy() {
        dataResep.add(new Resep(
            "Nasi Goreng Spesial",
            "Makanan Utama",
            "Nasi, Telur, Bawang merah, Kecap, Garam",
            "1. Tumis bawang\n2. Masukkan telur\n3. Tambah nasi\n4. Beri kecap",
            4,
            LocalDate.now()
        ));
        
        dataResep.add(new Resep(
            "Es Teh Manis",
            "Minuman",
            "Teh celup, Gula, Air, Es batu",
            "1. Seduh teh\n2. Tambah gula\n3. Dinginkan\n4. Beri es",
            2,
            LocalDate.now().minusDays(1)
        ));
    }
}