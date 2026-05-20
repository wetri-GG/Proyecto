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
import javafx.fxml.Initializable;
import Clases.*;
import javafx.scene.control.Alert;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class GestionController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void Seguros(ActionEvent event) {
        try {
            App.cargarVentana("Seguros");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void Publicidad(ActionEvent event) {
        if (BaseDeDatos.getEmpleadoAutenticado().getNivel() <= 1) {
            try {
                App.cargarVentana("Publicidad");
            } catch (IOException e) {

            }
        } else {
            LoginController.mostrarAlerta("Error", "No tiene suficientes privilegios", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void Volver(ActionEvent event) {
        try {
            App.cargarVentana("Mantenimiento");
            BaseDeDatos.guardarDatosEnFicheros();
        } catch (IOException e) {

        }
    }

}
