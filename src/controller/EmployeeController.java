package controller;

import dao.EmployeeDAO;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Employee;

public class EmployeeController {

    @FXML private TextField nameField;
    @FXML private TextField deptField;
    @FXML private TextField desigField;

    @FXML private TableView<Employee> employeeTable;
    @FXML private TableColumn<Employee, Integer> idCol;
    @FXML private TableColumn<Employee, String> nameCol;
    @FXML private TableColumn<Employee, String> deptCol;
    @FXML private TableColumn<Employee, String> desigCol;

    private int selectedId = -1;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getEmpId()).asObject());
        nameCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        deptCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDepartment()));
        desigCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDesignation()));

        loadEmployees();

        employeeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedId = newVal.getEmpId();
                nameField.setText(newVal.getName());
                deptField.setText(newVal.getDepartment());
                desigField.setText(newVal.getDesignation());
            }
        });
    }

    private void loadEmployees() {
        ObservableList<Employee> list = EmployeeDAO.getAllEmployees();
        employeeTable.setItems(list);
    }

    @FXML
    private void addEmployee() {
        EmployeeDAO.insertEmployee(
                nameField.getText(),
                deptField.getText(),
                desigField.getText()
        );
        clearFields();
        loadEmployees();
    }

    @FXML
    private void updateEmployee() {
        if (selectedId != -1) {
            EmployeeDAO.updateEmployee(
                    selectedId,
                    nameField.getText(),
                    deptField.getText(),
                    desigField.getText()
            );
            clearFields();
            loadEmployees();
        }
    }

    @FXML
    private void deleteEmployee() {
        if (selectedId != -1) {
            EmployeeDAO.deleteEmployee(selectedId);
            clearFields();
            loadEmployees();
        }
    }

    private void clearFields() {
        nameField.clear();
        deptField.clear();
        desigField.clear();
        selectedId = -1;
    }
}
