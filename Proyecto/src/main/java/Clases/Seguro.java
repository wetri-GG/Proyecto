/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.Calendar;

/**
 *
 * @author aleja
 */
public class Seguro {
    private int codSeguro;
    private String tipo;
    private Calendar fecha;
    
    private Empleado empleado; 
    private Cliente cliente;   
    private Publicidad publicidad;

    public Seguro(int codSeguro, String tipo, Calendar fecha, Empleado empleado, Cliente cliente, Publicidad publicidad) {
        this.codSeguro = codSeguro;
        this.tipo = tipo;
        this.fecha = fecha;
        this.empleado = empleado;
        this.cliente = cliente;
        this.publicidad = publicidad;
    }

    

    /**
     * @return the codSeguro
     */
    public int getCodSeguro() {
        return codSeguro;
    }

    /**
     * @param codSeguro the codSeguro to set
     */
    public void setCodSeguro(int codSeguro) {
        this.codSeguro = codSeguro;
    }

    /**
     * @return the tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * @return the fecha
     */
    public Calendar getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(Calendar fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the empleado
     */
    public Empleado getEmpleado() {
        return empleado;
    }

    /**
     * @param empleado the empleado to set
     */
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    /**
     * @return the cliente
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * @param cliente the cliente to set
     */
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * @return the publicidad
     */
    public Publicidad getPublicidad() {
        return publicidad;
    }

    /**
     * @param publicidad the publicidad to set
     */
    public void setPublicidad(Publicidad publicidad) {
        this.publicidad = publicidad;
    }
    
}
