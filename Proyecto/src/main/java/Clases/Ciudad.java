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
public class Ciudad {
    private int cod_ciudad;
    private String nombre;
    private int nHabitantes;

    public Ciudad(int cod_ciudad, String nombre, int nHabitantes) {
        this.cod_ciudad = cod_ciudad;
        this.nombre = nombre;
        this.nHabitantes = nHabitantes;
    }
    public int calcularNHabitantes(ArrayList<Poblacion> p) {
        int total = 0;
        for (Poblacion poblacion : p) {
            if (poblacion.getCiudad() != null && poblacion.getCiudad().getCod_ciudad() == this.cod_ciudad) {
                total += poblacion.getNumhabitant();
            }
        }
        this.nHabitantes = total; 
        return total;
    }
    /**
     * @return the cod_ciudad
     */
    public int getCod_ciudad() {
        return cod_ciudad;
    }

    /**
     * @param cod_ciudad the cod_ciudad to set
     */
    public void setCod_ciudad(int cod_ciudad) {
        this.cod_ciudad = cod_ciudad;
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
     * @return the nHabitantes
     */
    public int getnHabitantes() {
        return nHabitantes;
    }

    /**
     * @param nHabitantes the nHabitantes to set
     */
    public void setnHabitantes(int nHabitantes) {
        this.nHabitantes = nHabitantes;
    }
    
}
