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
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.stage.Window;
import Clases.*;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class MantenimientoController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void Mantenimiento(ActionEvent event) {
        try {
            cargarVentana("MantemientoUsu");
        } catch (IOException e) {

        }

    }

    @FXML
    private void Gestion(ActionEvent event) {
        try {
            cargarVentana("Gestion");
        } catch (IOException e) {

        }

    }

    @FXML
    private void Estadisticas(ActionEvent event) {
        if (BaseDeDatos.getEmpleadoAutenticado().getNivel() <= 1) {
            try {
                cargarVentana("Estadisticas");
            } catch (IOException e) {

            }
        } else {
            LoginController.mostrarAlerta("Error", "No tienes suficientes privilegios", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void Utilidades(ActionEvent event) {
        try {
            cargarVentana("Utilidades");
        } catch (IOException e) {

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

    @FXML
    private void CambiarUsu(ActionEvent event) throws IOException {
        cargarVentana("login");
        BaseDeDatos.guardarDatosEnFicheros();
    }

}
