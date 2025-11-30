/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaverifica;

/**
 *
 * @author Roman
 */
public class Professore extends Persona {
    private String materia;
    
    public Professore(String nome, String cognome, int eta, String materia) throws DatiException{
        super(nome, cognome, eta);
        this.materia = materia;
    }
    @Override
    public String toString() {
        return super.toString() + " Professore{" + "materia=" + materia + '}';
    }
    public String getMateria() {
        return materia;
    }
    
}
