/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import Clases.BaseDeDatos;
import Clases.Cliente;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.TreeMap;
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
public class ClienteController implements Initializable {

    @FXML
    private Button btnSalir;
    @FXML
    private Label labelUsuario;
    @FXML
    private TextField campoNumero;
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
    private ArrayList<Cliente> listaNavegable;
    private int indiceActual = -1;
    @FXML
    private TextField contador;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
        } else {
            contador.setText("0/0");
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
                Cliente nuevo = new Cliente(cod, 0.0f, null, CampoDNI.getText(), CampoSexo.getText().charAt(0), campoEmail.getText(), campoNombre.getText(), Integer.parseInt(CampoCP.getText()));
                BaseDeDatos.getMapaClientes().put(cod, nuevo);
                actualizarListaNavegacion();                  
                indiceActual = listaNavegable.indexOf(nuevo); 
                mostrarClienteEnFormulario(nuevo);
                campoRegistro.setText("Cliente dado de alta de manera correcta");
            }
        } catch (NumberFormatException e) {
            LoginController.mostrarAlerta("Codigo Invalido", "El numero que has introducido no es un numero", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void darDeBaja(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay clientes");
        }
        int cod = Integer.parseInt(campoNumero.getText());
        BaseDeDatos.getMapaClientes().remove(cod);
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            indiceActual = -1;
            limpiarCampos();
        } else {
            if (indiceActual >= listaNavegable.size()) {
                indiceActual = listaNavegable.size() - 1;
            }
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
        }
        campoRegistro.setText("Usuario eliminado");
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("MantemientoUsu");
        BaseDeDatos.guardarDatosEnFicheros();
    }

    private void actualizarListaNavegacion() {
        listaNavegable = new ArrayList<>(BaseDeDatos.getMapaClientes().values());
    }

    private void mostrarClienteEnFormulario(Cliente c) {
        if (c != null) {
            campoNumero.setText(String.valueOf(c.getCod_cliente()));
            campoNombre.setText(c.getNombre());
            campoEmail.setText(c.getEmail());
            CampoDNI.setText(c.getDni());
            CampoSexo.setText(String.valueOf(c.getSexo()));
            CampoCP.setText(String.valueOf(c.getCod_postal()));

            contador.setText((indiceActual + 1) + " / " + listaNavegable.size());
        }
    }

    @FXML
    private void buscarBtn(ActionEvent event) {
        try {
            int cod = Integer.parseInt(campoNumero.getText());
            if (BaseDeDatos.getMapaClientes().containsKey(cod)) {
                Cliente encontrado = BaseDeDatos.getMapaClientes().get(cod);
                actualizarListaNavegacion();
                indiceActual = listaNavegable.indexOf(encontrado);
                mostrarClienteEnFormulario(encontrado);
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
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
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
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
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
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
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
            mostrarClienteEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando el último cliente");
        } else {
            campoRegistro.setText("No hay clientes en el sistema");
        }
    }

    @FXML
    private void modificarDatos(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay clientes");
        }
        try {
            int cod = Integer.parseInt(campoNumero.getText());
            Cliente clientemod = BaseDeDatos.getMapaClientes().get(cod);
            if (clientemod != null) {
                clientemod.setNombre(campoNombre.getText());
                clientemod.setEmail(campoEmail.getText());
                clientemod.setDni(CampoDNI.getText());
                clientemod.setCod_postal(Integer.parseInt(CampoCP.getText()));
                clientemod.setSexo(CampoSexo.getText().charAt(0));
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
        campoNumero.clear();
    }

    @FXML
    private void buscarMouse(MouseEvent event) {
    }

}
