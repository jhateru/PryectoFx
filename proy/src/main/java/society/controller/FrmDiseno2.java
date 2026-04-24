package society.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import society.model.Empleado;
import society.model.EmpleadoDao;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

public class FrmDiseno2 {
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbNivel;
    @FXML private TableView<Empleado> tblEmpleados;
    @FXML private TableColumn<Empleado, String> colNombre;
    @FXML private TableColumn<Empleado, String> colNivel;
    @FXML private TableColumn<Empleado, Double> colTarifa;

    private EmpleadoDao dao = new EmpleadoDao();
    private ObservableList<Empleado> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNivel.setCellValueFactory(new PropertyValueFactory<>("nivel"));
        colTarifa.setCellValueFactory(new PropertyValueFactory<>("tarifaHora"));
        
        cmbNivel.getItems().addAll("Junior", "SemiSenior", "Senior");
        
        cargarDatos();
        
        tblEmpleados.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtNombre.setText(newVal.getNombre());
                cmbNivel.setValue(newVal.getNivel());
            }
        });
    }

    private void cargarDatos() {
        data.setAll(dao.listarTodos());
        tblEmpleados.setItems(data);
    }

    @FXML
    private void handleAgregar() {
        String nombre = txtNombre.getText();
        String nivel = cmbNivel.getValue();
        if (nombre != null && !nombre.isEmpty() && nivel != null) {
            dao.guardar(new Empleado(nombre, nivel));
            cargarDatos();
            limpiar();
        }
    }

    @FXML
    private void handleActualizar() {
        String nombre = txtNombre.getText();
        String nivel = cmbNivel.getValue();
        if (nombre != null && !nombre.isEmpty() && nivel != null) {
            dao.guardar(new Empleado(nombre, nivel));
            cargarDatos();
            limpiar();
        }
    }

    @FXML
    private void handleEliminar() {
        Empleado selected = tblEmpleados.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dao.eliminar(selected.getNombre());
            cargarDatos();
            limpiar();
        }
    }

    @FXML
    private void handleVolver(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    private void limpiar() {
        txtNombre.clear();
        cmbNivel.setValue(null);
    }
}
