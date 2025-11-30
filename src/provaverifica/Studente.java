/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaverifica;

/**
 *
 * @author Roman
 */
public class Studente extends Persona {
    private double media;
    
    public Studente(String nome, String cognome, int eta, double media) throws DatiException{
        super(nome, cognome, eta);
        this.media = media;
    }
    @Override
    public String toString() {
        return super.toString() + " Studente{" + "media=" + media + '}';
    }
    public double getMedia() {
        return media;
    }
    
}
