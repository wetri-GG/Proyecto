/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author aleja
 */
public class Publicista extends Persona {
    private int codPublicista;
    private String nick;

    public Publicista(int codPublicista, String nick, String dni, char sexo, String email, String nombre, int cod_postal) {
        super(dni, sexo, email, nombre, cod_postal);
        this.codPublicista = codPublicista;
        this.nick = nick;
    }

    /**
     * @return the codPublicista
     */
    public int getCodPublicista() {
        return codPublicista;
    }

    /**
     * @param codPublicista the codPublicista to set
     */
    public void setCodPublicista(int codPublicista) {
        this.codPublicista = codPublicista;
    }

    /**
     * @return the nick
     */
    public String getNick() {
        return nick;
    }

    /**
     * @param nick the nick to set
     */
    public void setNick(String nick) {
        this.nick = nick;
    }
    
}
