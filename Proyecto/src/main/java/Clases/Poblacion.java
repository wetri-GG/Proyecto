/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author aleja
 */
public class Poblacion {
    private int cod_postal;
    private String nombre;
    private int numhabitant;
    private Ciudad ciudad;

    public Poblacion(int cod_postal, String nombre, int numhabitant, Ciudad ciudad) {
        this.cod_postal = cod_postal;
        this.nombre = nombre;
        this.numhabitant = numhabitant;
        this.ciudad = ciudad;
    }

    /**
     * @return the cod_postal
     */
    public int getCod_postal() {
        return cod_postal;
    }

    /**
     * @param cod_postal the cod_postal to set
     */
    public void setCod_postal(int cod_postal) {
        this.cod_postal = cod_postal;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the numhabitant
     */
    public int getNumhabitant() {
        return numhabitant;
    }

    /**
     * @param numhabitant the numhabitant to set
     */
    public void setNumhabitant(int numhabitant) {
        this.numhabitant = numhabitant;
    }

    /**
     * @return the ciudad
     */
    public Ciudad getCiudad() {
        return ciudad;
    }

    /**
     * @param ciudad the ciudad to set
     */
    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }
    
}
