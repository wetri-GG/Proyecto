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
import javafx.stage.Stage;
import javafx.stage.Window;
import Clases.*;
import javafx.scene.control.Alert;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class MantemientoUsuController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void Cliente(ActionEvent event) {
        try {
            cargarVentana("Cliente");
        } catch (IOException e) {
        }
    }

    @FXML
    private void Inventario(ActionEvent event) {
        if (BaseDeDatos.getEmpleadoAutenticado().getNivel() <= 1) {
            try {
                cargarVentana("Inventario");
            } catch (IOException e) {
                
            }
        } else {
            LoginController.mostrarAlerta("Error", "No tienes suficientes privilegios", Alert.AlertType.WARNING);
        }

    }

    @FXML
    private void Empleado(ActionEvent event) {
        if (BaseDeDatos.getEmpleadoAutenticado().getNivel() <= 1) {
            try {
                cargarVentana("Empleado");
            } catch (IOException e) {
                
            }
        } else {
            LoginController.mostrarAlerta("Error", "No tienes suficientes privilegios", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void Publicista(ActionEvent event) {
        if (BaseDeDatos.getEmpleadoAutenticado().getNivel() <= 1) {
            try {
                cargarVentana("Publicista");
            } catch (IOException e) {
                
            }
        } else {
            LoginController.mostrarAlerta("Error", "No tienes suficientes privilegios", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void Volver(ActionEvent event) {
        try {
            cargarVentana("Mantenimiento");
            BaseDeDatos.guardarDatosEnFicheros();
        } catch (IOException e) {

        }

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
}
