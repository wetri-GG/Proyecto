/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import Clases.BaseDeDatos;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class UtilidadesController implements Initializable {

    @FXML
    private TextField campoNum1;
    @FXML
    private TextField campoNum2;
    @FXML
    private TextField campoResultado;

    @FXML
    private TextArea areaNotas;
    @FXML
    private TextField campoEstadoNotas;

    private static String textoGuardadoPermanente = "Escribe aquí tus apuntes del día...";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        campoResultado.setEditable(false);
        campoEstadoNotas.setEditable(false);
        areaNotas.setText(textoGuardadoPermanente);
    }

    @FXML
    private void operacionSumar(ActionEvent event) {
        try {
            double n1 = Double.parseDouble(campoNum1.getText());
            double n2 = Double.parseDouble(campoNum2.getText());
            double res = n1 + n2;
            campoResultado.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            campoResultado.setText("Error: introduce números");
        }
    }

    @FXML
    private void operacionMultiplicar(ActionEvent event) {
        try {
            double n1 = Double.parseDouble(campoNum1.getText());
            double n2 = Double.parseDouble(campoNum2.getText());
            double res = n1 * n2;
            campoResultado.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            campoResultado.setText("Error: introduce números");
        }
    }

    @FXML
    private void limpiarCalculadora(ActionEvent event) {
        campoNum1.clear();
        campoNum2.clear();
        campoResultado.clear();
    }

    @FXML
    private void guardarNotas(ActionEvent event) {
        textoGuardadoPermanente = areaNotas.getText();
        campoEstadoNotas.setText("¡Notas guardadas en memoria!");
    }

    @FXML
    private void borrarNotas(ActionEvent event) {
        areaNotas.clear();
        textoGuardadoPermanente = "";
        campoEstadoNotas.setText("Bloc de notas limpio.");
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("Mantenimiento");
        BaseDeDatos.guardarDatosEnFicheros();
    }
}
