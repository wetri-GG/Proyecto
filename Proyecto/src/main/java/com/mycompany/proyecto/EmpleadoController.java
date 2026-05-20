/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

import Clases.BaseDeDatos;
import Clases.Empleado;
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
public class EmpleadoController implements Initializable {

    @FXML
    private Button btnSalir;
    @FXML
    private Label labelUsuario;
    @FXML
    private TextField campoNick;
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
    @FXML
    private TextField campoNivel;
    @FXML
    private TextField CampoContra;
    private ArrayList<Empleado> listaNavegable;
    private int indiceActual = -1;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
        } else {
            contador.setText("0/0");
        }
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("MantemientoUsu");
        BaseDeDatos.guardarDatosEnFicheros();
    }

    private void actualizarListaNavegacion() {
        listaNavegable = new ArrayList<>(BaseDeDatos.getMapaEmpleados().values());
    }

    @FXML
    private void buscarMouse(MouseEvent event) {
    }

    @FXML
    private void buscarBtn(ActionEvent event) {
        try {
            String nick = campoNick.getText();
            if (BaseDeDatos.getMapaClientes().containsKey(nick)) {
                Empleado encontrado = BaseDeDatos.getMapaEmpleados().get(nick);
                actualizarListaNavegacion();
                indiceActual = listaNavegable.indexOf(encontrado);
                mostrarEmpleadoEnFormulario(encontrado);
            } else {
                campoRegistro.setText("No se ha encontrado");
            }
        } catch (NumberFormatException e) {
            campoRegistro.setText("Inserte un nick valido");
        }
    }

    @FXML
    private void irAanterior(ActionEvent event) {
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay empleados");
        }
        if (indiceActual > 0) {
            indiceActual--;
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando empleado anterior");
        } else {
            campoRegistro.setText("Ya estás en el primer empleado");
        }
    }

    @FXML
    private void irAsiguiente(ActionEvent event) {
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay empleados");
            return;
        }
        if (indiceActual < listaNavegable.size() - 1) {
            indiceActual++;
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando siguiente empleado");
        } else {
            campoRegistro.setText("Ya estás en el último empleado");
        }
    }

    @FXML
    private void irAprimero(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0; 
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando el primer empleado");
        } else {
            campoRegistro.setText("No hay empleados en el sistema");
        }
    }

    @FXML
    private void irAultimo(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = listaNavegable.size() - 1;
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando el último empleado");
        } else {
            campoRegistro.setText("No hay empleados en el sistema");
        }
    }

    @FXML
    private void darDeAlta(ActionEvent event) {
        String nick = new String(campoNick.getText());
        try {
            if (BaseDeDatos.getMapaEmpleados().containsKey(campoNick.getText())) {
                LoginController.mostrarAlerta("Nick ya existente", "Ya existe ese nick de usuario", Alert.AlertType.WARNING);
            }
            if (campoNick.getText().isEmpty() || CampoCP.getText().isEmpty() || CampoDNI.getText().isEmpty() || CampoSexo.getText().isEmpty() || campoEmail.getText().isEmpty() || campoNombre.getText().isEmpty() || CampoContra.getText().isEmpty()) {
                LoginController.mostrarAlerta("Campo Invalido", "1 o mas campos incompletos", Alert.AlertType.WARNING);
            }
            if (!campoNick.getText().isEmpty() || CampoCP.getText().isEmpty() || CampoDNI.getText().isEmpty() || CampoSexo.getText().isEmpty() || campoEmail.getText().isEmpty() || campoNombre.getText().isEmpty() || CampoContra.getText().isEmpty()) {
                Empleado nuevo = new Empleado(campoNick.getText(), Integer.parseInt(campoNivel.getText()),CampoContra.getText(),CampoDNI.getText(), CampoSexo.getText().charAt(0), campoEmail.getText(), campoNombre.getText(), Integer.parseInt(CampoCP.getText()));
                BaseDeDatos.getMapaEmpleados().put(nick, nuevo);
                actualizarListaNavegacion();                  
                indiceActual = listaNavegable.indexOf(nuevo); 
                mostrarEmpleadoEnFormulario(nuevo);
                campoRegistro.setText("Empleado dado de alta de manera correcta");
            }
        } catch (NumberFormatException e) {
            LoginController.mostrarAlerta("Nick Invalido", "nick malo", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void darDeBaja(ActionEvent event) {
         if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay empleados");
        }
        String nick = campoNick.getText();
        BaseDeDatos.getMapaEmpleados().remove(nick);
        actualizarListaNavegacion();
        if (listaNavegable.isEmpty()) {
            indiceActual = -1;
            limpiarCampos();
        } else {
            if (indiceActual >= listaNavegable.size()) {
                indiceActual = listaNavegable.size() - 1;
            }
            mostrarEmpleadoEnFormulario(listaNavegable.get(indiceActual));
        }
        campoRegistro.setText("Usuario eliminado");
    }

    @FXML
    private void modificarDatos(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay empleados");
        }
        try {
            String nick = campoNick.getText();
            Empleado empleadoemod = BaseDeDatos.getMapaEmpleados().get(nick);
            if (empleadoemod != null) {
                empleadoemod.setNombre(campoNombre.getText());
                empleadoemod.setNick(campoNick.getText());
                empleadoemod.setEmail(campoEmail.getText());
                empleadoemod.setDni(CampoDNI.getText());
                empleadoemod.setCod_postal(Integer.parseInt(CampoCP.getText()));
                empleadoemod.setSexo(CampoSexo.getText().charAt(0));
                empleadoemod.setNivel(Integer.parseInt(campoNivel.getText()));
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
        campoNivel.clear();
        CampoContra.clear();
    }
    private void mostrarEmpleadoEnFormulario(Empleado e) {
        if (e != null) {
            campoNick.setText(e.getNick());
            campoNombre.setText(e.getNombre());
            campoNivel.setText(String.valueOf(e.getNivel()));
            campoEmail.setText(e.getEmail());
            CampoDNI.setText(e.getDni());
            CampoSexo.setText(String.valueOf(e.getSexo()));
            CampoCP.setText(String.valueOf(e.getCod_postal()));

            contador.setText((indiceActual + 1) + " / " + listaNavegable.size());
        }
    }
}
