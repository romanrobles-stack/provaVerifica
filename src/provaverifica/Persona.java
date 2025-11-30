/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaverifica;

/**
 *
 * @author Roman
 */
public class Persona {
    private String nome;
    private String cognome;
    private int eta;

    public Persona() {
    }
    public Persona(String nome, String cognome, int eta) throws DatiException {
        if(eta < 0) throw new DatiException("Età non può essere negativa");
        if(nome == null) throw new DatiException();
        if(cognome == null) throw new DatiException();
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    }
    @Override
    public String toString() {
        return "Persona{" + "nome=" + nome + ", cognome=" + cognome + ", eta=" + eta + '}';
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getEta() {
        return eta;
    }
    
}
