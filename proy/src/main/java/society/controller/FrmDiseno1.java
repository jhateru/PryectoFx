package society.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.event.ActionEvent;
import society.App;
import society.model.Empleado;
import society.model.EmpleadoDao;
import society.model.Proyecto;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

public class FrmDiseno1 {
    @FXML private ComboBox<Empleado> cmbEmpleado;
    @FXML private TextField txtProyecto;
    @FXML private ComboBox<String> cmbComplejidad;
    @FXML private TextField txtHoras;
    @FXML private TextArea txtResultado;

    private EmpleadoDao dao = new EmpleadoDao();

    @FXML
    public void initialize() {
        cargarEmpleados();
        cmbComplejidad.getItems().addAll("Baja", "Media", "Alta");
    }

    private void cargarEmpleados() {
        cmbEmpleado.setItems(FXCollections.observableArrayList(dao.listarTodos()));
    }

    @FXML
    public void handleCalcular() {
        try {
            Empleado emp = cmbEmpleado.getValue();
            String nombreProy = txtProyecto.getText();
            String comp = cmbComplejidad.getValue();
            int horas = Integer.parseInt(txtHoras.getText());

            if (emp == null || nombreProy.isEmpty() || comp == null) {
                txtResultado.setText("Por favor complete todos los campos.");
                return;
            }

            Proyecto proy = new Proyecto(nombreProy, comp, horas, emp);
            txtResultado.setText(proy.getDetalleCalculos());
        } catch (NumberFormatException e) {
            txtResultado.setText("Error: Las horas deben ser un número entero.");
        } catch (Exception e) {
            txtResultado.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    public void handleAdministrar(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("FrmDiseno2.fxml"));
            if (loader.getLocation() == null) {
                throw new IOException("No se encontro el archivo FrmDiseno2.fxml.");
            }

            Parent root = loader.load();
            Stage ownerStage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            Stage adminStage = new Stage();
            adminStage.setTitle("Gestion de Empleados");
            adminStage.setScene(new Scene(root));
            adminStage.initOwner(ownerStage);
            adminStage.initModality(Modality.WINDOW_MODAL);
            adminStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de Carga");
            alert.setHeaderText("Error al abrir la ventana de gestion");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
