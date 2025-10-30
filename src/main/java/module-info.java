module com.mahasiswa.mahasiswa {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.mahasiswa.mahasiswa to javafx.fxml;
    exports com.mahasiswa.mahasiswa;
}