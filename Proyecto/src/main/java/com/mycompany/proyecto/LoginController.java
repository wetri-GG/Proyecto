/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import Clases.*;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Window;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class LoginController implements Initializable {

    @FXML
    private PasswordField CampoContra;
    @FXML
    private TextField CampoUsu;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void Iniciar(ActionEvent event) {
        String nickI = CampoUsu.getText();
        String contraI = CampoContra.getText();
        try {
            if (nickI.isEmpty() || contraI.isEmpty()) {
                mostrarAlerta("Campos vacios", "Porfavor rellena los campos", AlertType.WARNING);
            }
            if (BaseDeDatos.getMapaEmpleados().containsKey(nickI)) {
                Empleado emp = BaseDeDatos.getMapaEmpleados().get(nickI);
                if (emp.getContraseña().equals(contraI)) {
                    BaseDeDatos.setEmpleadoAutenticado(emp);
                    cargarVentana("Mantenimiento");
                } else {
                    mostrarAlerta("Error", "Contraseña Incorrecta", AlertType.ERROR);
                }

            } else {
                mostrarAlerta("Error", "No existe el usuario", AlertType.ERROR);
            }
        } catch (IOException e) {
            mostrarAlerta("Error crítico", "No se pudo cargar el panel principal.", AlertType.ERROR);
        }
    }

    @FXML
    private void Salir(ActionEvent event) {
        System.exit(0);
    }

    public static void cargarVentana(String v) throws IOException {
        Stage stageActual = null;
        for (Window window : Window.getWindows()) {
            if (window instanceof Stage && window.isShowing()) {
                stageActual = (Stage) window;
                break; // Ya encontramos la ventana que el usuario está viendo
            }
        }
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(v + ".fxml"));
        Scene escena = new Scene(fxmlLoader.load());

        Stage escenario = new Stage();
        escenario.setTitle(v);
        escenario.setResizable(false);
        escenario.setScene(escena);
        if (stageActual != null) {
            stageActual.close();
        }
        escenario.close();
        escenario.show();

        //Evitamos que esta ventana se cierre pulsando X 
        escenario.setOnCloseRequest(ev -> {
            ev.consume();
        });

    }

    public static void mostrarAlerta(String titulo, String contenido, AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }

}
