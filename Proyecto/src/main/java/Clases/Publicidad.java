/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author aleja
 */
public class Publicidad {
    private int codPublicidad;
    private String descripcion;
    private Publicista publicista;
    private Seguro seguro;

    public Publicidad(int codPublicidad, String descripcion, Publicista publicista, Seguro seguro) {
        this.codPublicidad = codPublicidad;
        this.descripcion = descripcion;
        this.publicista = publicista;
        this.seguro = seguro;
    }

   

    /**
     * @return the codPublicidad
     */
    public int getCodPublicidad() {
        return codPublicidad;
    }

    /**
     * @param codPublicidad the codPublicidad to set
     */
    public void setCodPublicidad(int codPublicidad) {
        this.codPublicidad = codPublicidad;
    }

    /**
     * @return the descripcion
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion the descripcion to set
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return the publicista
     */
    public Publicista getPublicista() {
        return publicista;
    }

    /**
     * @param publicista the publicista to set
     */
    public void setPublicista(Publicista publicista) {
        this.publicista = publicista;
    }

    /**
     * @return the seguro
     */
    public Seguro getSeguro() {
        return seguro;
    }

    /**
     * @param seguro the seguro to set
     */
    public void setSeguro(Seguro seguro) {
        this.seguro = seguro;
    }
    
}
