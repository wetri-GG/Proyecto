/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyecto;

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
import Clases.*;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class SegurosController implements Initializable {

    @FXML
    private TextField campoCodSeguro;
    @FXML
    private TextField campoTipo;
    @FXML
    private TextField campoFecha;
    @FXML
    private TextField campoCodCliente;
    @FXML
    private TextField campoRegistro;
    @FXML
    private TextField contador;

    private ArrayList<Seguro> listaNavegable;
    private int indiceActual = -1;
    @FXML
    private Button btnBuscar;
    @FXML
    private Button bntLimpiar;
    @FXML
    private Button btnPrimero;
    @FXML
    private Button btnAnterior;
    @FXML
    private Button btnSiguiente;
    @FXML
    private Button btnUltimo;
    @FXML
    private Button btnAlta;
    @FXML
    private Button btnBaja;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnSalir;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        campoFecha.setEditable(false);
        contador.setEditable(false);


        actualizarListaNavegacion();

        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
        } else {
            contador.setText("0/0");
            campoRegistro.setText("No hay seguros emitidos.");
        }
    }

    private void actualizarListaNavegacion() {
        listaNavegable = new ArrayList<>();
        for (Cliente c : BaseDeDatos.getMapaClientes().values()) {
            if (c.getMisSeguros() != null) {
                listaNavegable.addAll(c.getMisSeguros());
            }
        }
    }

    private void mostrarSeguroEnFormulario(Seguro s) {
        if (s != null) {
            campoCodSeguro.setText(String.valueOf(s.getCodSeguro()));
            campoTipo.setText(s.getTipo());

            if (s.getFecha() != null) {
                int dia = s.getFecha().get(Calendar.DAY_OF_MONTH);
                int mes = s.getFecha().get(Calendar.MONTH) + 1; 
                int anio = s.getFecha().get(Calendar.YEAR);
                campoFecha.setText(dia + "/" + mes + "/" + anio);
            }

            if (s.getCliente() != null) {
                campoCodCliente.setText(String.valueOf(s.getCliente().getCod_cliente()));
            }

            campoCodSeguro.setEditable(false);
            contador.setText((indiceActual + 1) + " / " + listaNavegable.size());
        }
    }

    @FXML
    private void darDeAlta(ActionEvent event) {
        try {
            if (campoCodSeguro.getText().isEmpty() || campoTipo.getText().isEmpty() || campoCodCliente.getText().isEmpty()) {
                LoginController.mostrarAlerta("Campos vacíos", "Faltan rellenar campos obligatorios.", Alert.AlertType.WARNING);
                return;
            }

            int codSeguro = Integer.parseInt(campoCodSeguro.getText());
            int codCliente = Integer.parseInt(campoCodCliente.getText());

            if (!BaseDeDatos.getMapaClientes().containsKey(codCliente)) {
                LoginController.mostrarAlerta("Cliente no existe", "No existe ningún cliente con el código especificado.", Alert.AlertType.ERROR);
                return;
            }

            actualizarListaNavegacion();
            for (Seguro s : listaNavegable) {
                if (s.getCodSeguro() == codSeguro) {
                    LoginController.mostrarAlerta("Código duplicado", "Ya existe una póliza con este número de seguro.", Alert.AlertType.WARNING);
                    return;
                }
            }
            Cliente clienteDestino = BaseDeDatos.getMapaClientes().get(codCliente);
            Empleado empCreador = BaseDeDatos.getEmpleadoAutenticado();

            Seguro nuevoSeguro = new Seguro(codSeguro, campoTipo.getText().trim(), Calendar.getInstance(), empCreador, clienteDestino, null);

            clienteDestino.agregarSeguro(nuevoSeguro);

            actualizarListaNavegacion();
            indiceActual = listaNavegable.indexOf(nuevoSeguro);
            mostrarSeguroEnFormulario(nuevoSeguro);

            campoRegistro.setText("Seguro asignado correctamente al cliente " + clienteDestino.getNombre());

        } catch (NumberFormatException e) {
            LoginController.mostrarAlerta("Datos inválidos", "Los campos 'Código' y 'Número Cliente' deben ser numéricos.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void darDeBaja(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay seguros para eliminar.");
            return;
        }

        Seguro seguroAEliminar = listaNavegable.get(indiceActual);
        Cliente clienteAsociado = seguroAEliminar.getCliente();

        if (clienteAsociado != null) {

            clienteAsociado.getMisSeguros().remove(seguroAEliminar);

            if (clienteAsociado.getMisSeguros().size() <= 1) {
                clienteAsociado.setDescuento(0.0f);
            }
        }

        actualizarListaNavegacion();

        if (listaNavegable.isEmpty()) {
            indiceActual = -1;
            limpiarCampos();
        } else {
            if (indiceActual >= listaNavegable.size()) {
                indiceActual = listaNavegable.size() - 1;
            }
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
        }
        campoRegistro.setText("Póliza de seguro eliminada.");
    }

    @FXML
    private void modificarDatos(ActionEvent event) {
        if (indiceActual == -1 || listaNavegable.isEmpty()) {
            campoRegistro.setText("No hay ningún seguro seleccionado.");
            return;
        }

        Seguro seguroMod = listaNavegable.get(indiceActual);
        if (seguroMod != null) {

            seguroMod.setTipo(campoTipo.getText());

            actualizarListaNavegacion();
            campoRegistro.setText("Seguro modificado con éxito.");
        }
    }

    @FXML
    private void buscarBtn(ActionEvent event) {
        try {
            int codBuscar = Integer.parseInt(campoCodSeguro.getText());
            actualizarListaNavegacion();

            for (Seguro s : listaNavegable) {
                if (s.getCodSeguro() == codBuscar) {
                    indiceActual = listaNavegable.indexOf(s);
                    mostrarSeguroEnFormulario(s);
                    campoRegistro.setText("Seguro encontrado.");
                    return;
                }
            }
            campoRegistro.setText("No se encontró ningún seguro con código " + codBuscar);
        } catch (NumberFormatException e) {
            campoRegistro.setText("Introduce un código numérico válido.");
        }
    }

    @FXML
    private void irAanterior(ActionEvent event) {
        actualizarListaNavegacion();
        if (indiceActual > 0) {
            indiceActual--;
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando seguro anterior.");
        } else {
            campoRegistro.setText("Primer registro alcanzado.");
        }
    }

    @FXML
    private void irAsiguiente(ActionEvent event) {
        actualizarListaNavegacion();
        if (indiceActual < listaNavegable.size() - 1) {
            indiceActual++;
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Mostrando siguiente seguro.");
        } else {
            campoRegistro.setText("Último registro alcanzado.");
        }
    }

    @FXML
    private void irAprimero(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = 0;
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Primer seguro.");
        }
    }

    @FXML
    private void irAultimo(ActionEvent event) {
        actualizarListaNavegacion();
        if (!listaNavegable.isEmpty()) {
            indiceActual = listaNavegable.size() - 1;
            mostrarSeguroEnFormulario(listaNavegable.get(indiceActual));
            campoRegistro.setText("Último seguro.");
        }
    }

    @FXML
    private void limpiarCampos() {
        campoCodSeguro.clear();
        campoCodSeguro.setEditable(true);
        campoTipo.clear();
        campoFecha.clear();
        campoCodCliente.clear();
        contador.setText("0/" + listaNavegable.size());
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("Gestion");
        BaseDeDatos.guardarDatosEnFicheros();
    }
}
