/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author aleja
 */
public class Persona {
    private String dni;
    private char sexo;
    private String email;
    private String nombre;
    private int cod_postal;

    public Persona(String dni, char sexo, String email, String nombre, int cod_postal) {
        this.dni = dni;
        this.sexo = sexo;
        this.email = email;
        this.nombre = nombre;
        this.cod_postal = cod_postal;
    }

    /**
     * @return the dni
     */
    public String getDni() {
        return dni;
    }

    /**
     * @param dni the dni to set
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * @return the sexo
     */
    public char getSexo() {
        return sexo;
    }

    /**
     * @param sexo the sexo to set
     */
    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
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
    
}
