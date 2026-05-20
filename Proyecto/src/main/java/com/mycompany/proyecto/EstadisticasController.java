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
import javafx.scene.control.TextField;
import Clases.*;

/**
 * FXML Controller class
 *
 * @author aleja
 */
public class EstadisticasController implements Initializable {

    @FXML
    private TextField txtTotalClientes;
    @FXML
    private TextField txtTotalSeguros;
    @FXML
    private TextField txtTotalPublicidades;

    @FXML
    private TextField txtCodClienteBuscar;
    @FXML
    private TextField txtNombreClienteFiltrado;
    @FXML
    private TextField txtSegurosDelCliente;
    @FXML
    private TextField txtPublicidadesDelCliente;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtTotalClientes.setEditable(false);
        txtTotalSeguros.setEditable(false);
        txtTotalPublicidades.setEditable(false);
        txtNombreClienteFiltrado.setEditable(false);
        txtSegurosDelCliente.setEditable(false);
        txtPublicidadesDelCliente.setEditable(false);

        calcularMetricasGlobales();
    }

    private void calcularMetricasGlobales() {
        int totalClientes = BaseDeDatos.getMapaClientes().size();
        txtTotalClientes.setText(String.valueOf(totalClientes));

        int contadorSeguros = 0;
        for (Cliente c : BaseDeDatos.getMapaClientes().values()) {
            if (c.getMisSeguros() != null) {
                contadorSeguros = contadorSeguros + c.getMisSeguros().size();
            }
        }
        txtTotalSeguros.setText(String.valueOf(contadorSeguros));

        int totalPub = 0;
        if (BaseDeDatos.getListaPublicidades() != null) {
            totalPub = BaseDeDatos.getListaPublicidades().size();
        }
        txtTotalPublicidades.setText(String.valueOf(totalPub));
    }

    @FXML
    private void analizarCliente(ActionEvent event) {
        try {
            if (txtCodClienteBuscar.getText().isEmpty()) {
                txtNombreClienteFiltrado.setText("Introduce un código");
                return;
            }

            int codBuscado = Integer.parseInt(txtCodClienteBuscar.getText());

            if (BaseDeDatos.getMapaClientes().containsKey(codBuscado)) {
                Cliente encontrado = BaseDeDatos.getMapaClientes().get(codBuscado);

                txtNombreClienteFiltrado.setText(encontrado.getNombre());

                if (encontrado.getMisSeguros() != null) {
                    txtSegurosDelCliente.setText(String.valueOf(encontrado.getMisSeguros().size()));
                } else {
                    txtSegurosDelCliente.setText("0");
                }

                int pubCoincidentes = 0;
                if (BaseDeDatos.getListaPublicidades() != null) {
                    for (int i = 0; i < BaseDeDatos.getListaPublicidades().size(); i++) {
                        Publicidad p = BaseDeDatos.getListaPublicidades().get(i);
                        if (p.getSeguro() != null && p.getSeguro().getCliente() != null) {
                            if (p.getSeguro().getCliente().getCod_cliente() == codBuscado) {
                                pubCoincidentes++;
                            }
                        }
                    }
                }
                txtPublicidadesDelCliente.setText(String.valueOf(pubCoincidentes));

            } else {
                txtNombreClienteFiltrado.setText("No encontrado");
                txtSegurosDelCliente.setText("-");
                txtPublicidadesDelCliente.setText("-");
            }

        } catch (NumberFormatException e) {
            txtNombreClienteFiltrado.setText("ID Inválido");
        }
    }

    @FXML
    private void Volver(ActionEvent event) throws IOException {
        App.cargarVentana("Mantenimiento");
    }
}
