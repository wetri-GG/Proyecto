/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.ArrayList;

/**
 *
 * @author aleja
 */
public class Cliente extends Persona {
    private int cod_cliente;
    private float descuento;
    private ArrayList<Seguro> misSeguros;

    public Cliente(int cod_cliente, float descuento, ArrayList<Seguro> misSeguros, String dni, char sexo, String email, String nombre, int cod_postal) {
        super(dni, sexo, email, nombre, cod_postal);
        this.cod_cliente = cod_cliente;
        this.descuento = descuento;
        this.misSeguros = new ArrayList<>();
    }

  

    /**
     * @return the cod_cliente
     */
    public int getCod_cliente() {
        return cod_cliente;
    }

    /**
     * @param cod_cliente the cod_cliente to set
     */
    public void setCod_cliente(int cod_cliente) {
        this.cod_cliente = cod_cliente;
    }

    /**
     * @return the descuento
     */
    public float getDescuento() {
        return descuento;
    }

    /**
     * @param descuento the descuento to set
     */
    public void setDescuento(float descuento) {
        this.descuento = descuento;
    }
    public void agregarSeguro(Seguro nuevoSeguro) {
        this.getMisSeguros().add(nuevoSeguro);
        
        // REGLA DE NEGOCIO: Si tras añadir este seguro tiene más de 1, aplicamos descuento
        if (this.getMisSeguros().size() > 1) {
            this.setDescuento(10.0f); // 10% de descuento
        } else {
            this.setDescuento(0.0f);
        }
    }
    @Override
    public String toString() {
        return this.getNombre() + " (Cod: " + this.getCod_cliente() + ")";
    }

    /**
     * @return the misSeguros
     */
    public ArrayList<Seguro> getMisSeguros() {
        return misSeguros;
    }

    /**
     * @param misSeguros the misSeguros to set
     */
    public void setMisSeguros(ArrayList<Seguro> misSeguros) {
        this.misSeguros = misSeguros;
    }
    
}
