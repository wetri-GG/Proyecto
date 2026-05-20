/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import Clases.*;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class PublicistaController implements Initializable {

    @FXML
    private Button btnSalir;
    @FXML
    private Label labelUsuario;
    @FXML
    private Button btnBuscar;
    @FXML
    private TextField campoNombre;
    @FXML
    private TextField campoEmail;
    @FXML
    private Button btnAnterior;
    @FXML
    private Button btnSiguiente;
    @FXML
    private Button btnPrimero;
    @FXML
    private Button btnUltimo;
    @FXML
    private TextField campoRegistro;
    @FXML
    private Button btnAlta;
    @FXML
    private Button btnBaja;
    @FXML
    private Button btnModificar;
    @FXML
    private Label usuarioLogueado;
    @FXML
    private Button bntLimpiar;
    @FXML
    private TextField CampoDNI;
    @FXML
    private TextField CampoSexo;
    @FXML
    private TextField CampoCP;
    @FXML
    private TextField contador;
    private ArrayList<Publicista> listaNavegable;
    private int indiceActual = -1;
    @FXML
    private TextField campoNumero;
    @FXML
    private TextField campoNick;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
        } else {
            contador.setText("0/0");
        }
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("MantemientoUsu");
        BaseDeDatos.guardarDatosEnFicheros();
    }

    @FXML
    private void buscarMouse(MouseEvent event) {
    }

    @FXML
    private void buscarBtn(ActionEvent event) {
        try {
            int cod = Integer.parseInt(campoNumero.getText());
            if (BaseDeDatos.getMapaClientes().containsKey(cod)) {
                Publicista encontrado = BaseDeDatos.getMapaPublicistas().get(cod);
                actualizarListaNavegacion();
                indiceActual = listaNavegable.indexOf(encontrado);
                mostrarPublicistaEnFormulario(encontrado);
            } else {
                campoRegistro.setText("No se ha encontrado");
            }
        } catch (NumberFormatException e) {
            campoRegistro.setText("Inserte un numero valido");
        }
    }

    @FXML
    private void irAanterior(ActionEvent event) {
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay clientes");
        }
        if (indiceActual > 0) {
            indiceActual--;
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando cliente anterior");
        } else {
            campoRegistro.setText("Ya estás en el primer cliente");
        }
    }

    @FXML
    private void irAsiguiente(ActionEvent event) {
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay clientes");
            return;
        }
        if (indiceActual < listaNavegable.size() - 1) {
            indiceActual++;
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando siguiente cliente");
        } else {
            campoRegistro.setText("Ya estás en el último cliente");
        }
    }

    @FXML
    private void irAprimero(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0; 
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando el primer cliente");
        } else {
            campoRegistro.setText("No hay clientes en el sistema");
        }
    }

    @FXML
    private void irAultimo(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = listaNavegable.size() - 1; 
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando el último cliente");
        } else {
            campoRegistro.setText("No hay clientes en el sistema");
        }
    }

    @FXML
    private void darDeAlta(ActionEvent event) {
        try {
            int cod = Integer.parseInt(campoNumero.getText());
            if (BaseDeDatos.getMapaClientes().containsKey(cod)) {
                LoginController.mostrarAlerta("Codigo ya existente", "Ya existe ese codigo de usuario", Alert.AlertType.WARNING);
            }
            if (CampoCP.getText().isEmpty() || CampoCP.getText().isEmpty() || CampoDNI.getText().isEmpty() || CampoSexo.getText().isEmpty() || campoEmail.getText().isEmpty() || campoNombre.getText().isEmpty() || campoNumero.getText().isEmpty()) {
                LoginController.mostrarAlerta("Campo Invalido", "1 o mas campos incompletos", Alert.AlertType.WARNING);
            }
            if (!CampoCP.getText().isEmpty() || CampoCP.getText().isEmpty() || CampoDNI.getText().isEmpty() || CampoSexo.getText().isEmpty() || campoEmail.getText().isEmpty() || campoNombre.getText().isEmpty() || campoNumero.getText().isEmpty()) {
                Publicista nuevo = new Publicista(cod,campoNick.getText(),CampoDNI.getText(), CampoSexo.getText().charAt(0), campoEmail.getText(), campoNombre.getText(), Integer.parseInt(CampoCP.getText()));
                BaseDeDatos.getMapaPublicistas().put(cod, nuevo);
                actualizarListaNavegacion();
                indiceActual = listaNavegable.indexOf(nuevo);
                mostrarPublicistaEnFormulario(nuevo);
                campoRegistro.setText("Publicista dado de alta de manera correcta");
            }
        } catch (NumberFormatException e) {
            LoginController.mostrarAlerta("Codigo Invalido", "El numero que has introducido no es un numero", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void darDeBaja(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay publicistas");
        }
        int cod = Integer.parseInt(campoNumero.getText());
        BaseDeDatos.getMapaPublicistas().remove(cod);
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            indiceActual = -1;
            limpiarCampos();
        } else {
            if (indiceActual >= listaNavegable.size()) {
                indiceActual = listaNavegable.size() - 1;
            }
            mostrarPublicistaEnFormulario(listaNavegable.get(indiceActual));
        }
        campoRegistro.setText("Usuario eliminado");
    }

    @FXML
    private void modificarDatos(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay Publicistas");
        }
        try {
            int cod = Integer.parseInt(campoNumero.getText());
            Publicista publimod = BaseDeDatos.getMapaPublicistas().get(cod);
            if (publimod != null) {
                publimod.setNombre(campoNombre.getText());
                publimod.setNick(campoNick.getText());
                publimod.setEmail(campoEmail.getText());
                publimod.setDni(CampoDNI.getText());
                publimod.setCod_postal(Integer.parseInt(CampoCP.getText()));
                publimod.setSexo(CampoSexo.getText().charAt(0));
                actualizarListaNavegacion();
                campoRegistro.setText("Usuario Modificado");
            }
        } catch (NumberFormatException e) {
            campoRegistro.setText("El Codigo postal esta mal");
        }
    }

    @FXML
    private void limpiarCampos() {
        CampoCP.clear();
        CampoDNI.clear();
        CampoSexo.clear();
        campoEmail.clear();
        campoNombre.clear();
        campoNick.clear();
        campoNumero.clear();
    }

    private void actualizarListaNavegacion() {
        listaNavegable = new ArrayList<>(BaseDeDatos.getMapaPublicistas().values());
    }

    private void mostrarPublicistaEnFormulario(Publicista p) {
        if (p != null) {
            campoNumero.setText(String.valueOf(p.getCodPublicista()));
            campoNombre.setText(p.getNombre());
            campoNick.setText(p.getNick());
            campoEmail.setText(p.getEmail());
            CampoDNI.setText(p.getDni());
            CampoSexo.setText(String.valueOf(p.getSexo()));
            CampoCP.setText(String.valueOf(p.getCod_postal()));

            contador.setText((indiceActual + 1) + " / " + listaNavegable.size());
        }
    }

}
