/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import Clases.*;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class PublicidadController implements Initializable {

    @FXML
    private TextField campoCodPublicidad;
    @FXML
    private TextField campoDescripcion;
    @FXML
    private TextField campoCodPublicista;
    @FXML
    private TextField campoNombrePublicista;
    @FXML
    private TextField campoRegistro;
    @FXML
    private TextField contador;
    private ArrayList<Publicidad> listaNavegable;
    private int indiceActual = -1;
    @FXML
    private Label usuarioLogueado;
    @FXML
    private ImageView imagenPublicidad;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        campoNombrePublicista.setEditable(false);
        contador.setEditable(false);

        actualizarListaNavegacion();

        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
        } else {
            contador.setText("0/0");
            campoRegistro.setText("No hay publicidades registradas.");
        }
    }

    private void actualizarListaNavegacion() {
        listaNavegable = new ArrayList<>();

        if (BaseDeDatos.getListaPublicidades() != null) {
            listaNavegable.addAll(BaseDeDatos.getListaPublicidades());
        }
    }

    private void mostrarPublicidadEnFormulario(Publicidad p) {
        if (p != null) {
            campoCodPublicidad.setText(String.valueOf(p.getCodPublicidad()));
            campoDescripcion.setText(p.getDescripcion());

            if (p.getPublicista() != null) {
                campoCodPublicista.setText(String.valueOf(p.getPublicista().getCodPublicista()));
                campoNombrePublicista.setText(p.getPublicista().getNombre());
            } else {
                campoCodPublicista.clear();
                campoNombrePublicista.setText("Sin publicista");
            }

            campoCodPublicidad.setEditable(false);
            contador.setText((indiceActual + 1) + " / " + listaNavegable.size());
        }
    }

    @FXML
    private void darDeAlta(ActionEvent event) {
        try {
            if (campoCodPublicidad.getText().isEmpty() || campoDescripcion.getText().isEmpty() || campoCodPublicista.getText().isEmpty()) {
                LoginController.mostrarAlerta("Campos vacíos", "Por favor, rellene todos los campos.", Alert.AlertType.WARNING);
                return;
            }

            int codPub = Integer.parseInt(campoCodPublicidad.getText());
            int codPublicista = Integer.parseInt(campoCodPublicista.getText());

            if (!BaseDeDatos.getMapaPublicistas().containsKey(codPublicista)) {
                LoginController.mostrarAlerta("Error", "No existe ningún publicista con el código " + codPublicista, Alert.AlertType.ERROR);
                return;
            }

            actualizarListaNavegacion();
            for (Publicidad p : listaNavegable) {
                if (p.getCodPublicidad() == codPub) {
                    LoginController.mostrarAlerta("Duplicado", "Este código de publicidad ya existe.", Alert.AlertType.WARNING);
                    return;
                }
            }

            Publicista pubAsignado = BaseDeDatos.getMapaPublicistas().get(codPublicista);

            Publicidad nuevaPub = new Publicidad(codPub, campoDescripcion.getText(), pubAsignado, null);

            BaseDeDatos.getListaPublicidades().add(nuevaPub);

            actualizarListaNavegacion();
            indiceActual = listaNavegable.indexOf(nuevaPub);
            mostrarPublicidadEnFormulario(nuevaPub);

            campoRegistro.setText("Publicidad grabada correctamente.");

        } catch (NumberFormatException e) {
            LoginController.mostrarAlerta("Error", "Los campos de código deben ser números enteros.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void darDeBaja(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay publicidades para dar de baja.");
            return;
        }

        Publicidad pubEliminar = listaNavegable.get(indiceActual);
        BaseDeDatos.getListaPublicidades().remove(pubEliminar);

        actualizarListaNavegacion();

        if (listaNavegable.isEmpty()) {
            indiceActual = -1;
            limpiarCampos();
        } else {
            if (indiceActual >= listaNavegable.size()) {
                indiceActual = listaNavegable.size() - 1;
            }
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
        }
        campoRegistro.setText("Publicidad eliminada con éxito.");
    }

    @FXML
    private void modificarDatos(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay registros cargados para modificar.");
            return;
        }

        Publicidad pubMod = listaNavegable.get(indiceActual);
        if (pubMod != null) {
            pubMod.setDescripcion(campoDescripcion.getText());

            actualizarListaNavegacion();
            campoRegistro.setText("Descripción modificada.");
        }
    }

    @FXML
    private void buscarBtn(ActionEvent event) {
        try {
            int codBuscar = Integer.parseInt(campoCodPublicidad.getText());
            actualizarListaNavegacion();

            for (int i = 0; i < listaNavegable.size(); i++) {
                if (listaNavegable.get(i).getCodPublicidad() == codBuscar) {
                    indiceActual = i;
                    mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
                    campoRegistro.setText("Publicidad localizada.");
                    return;
                }
            }
            campoRegistro.setText("No se encontró el código de publicidad " + codBuscar);
        } catch (NumberFormatException e) {
            campoRegistro.setText("Por favor, introduce un número válido.");
        }
    }

    @FXML
    private void irAanterior(ActionEvent event) {
        actualizarListaNavegacion();
        if (indiceActual > 0) {
            indiceActual--;
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando anterior.");
        } else {
            campoRegistro.setText("Primer registro.");
        }
    }

    @FXML
    private void irAsiguiente(ActionEvent event) {
        actualizarListaNavegacion();
        if (indiceActual < listaNavegable.size() - 1) {
            indiceActual++;
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando siguiente.");
        } else {
            campoRegistro.setText("Último registro.");
        }
    }

    @FXML
    private void irAprimero(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Primer registro.");
        }
    }

    @FXML
    private void irAultimo(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = listaNavegable.size() - 1;
            mostrarPublicidadEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Último registro.");
        }
    }

    @FXML
    private void limpiarCampos() {
        campoCodPublicidad.clear();
        campoCodPublicidad.setEditable(true);
        campoDescripcion.clear();
        campoCodPublicista.clear();
        campoNombrePublicista.clear();
        contador.setText("0/" + listaNavegable.size());
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("Gestion");
        BaseDeDatos.guardarDatosEnFicheros();
    }
}
