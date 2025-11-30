/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaverifica;
import java.util.ArrayList;
/**
 *
 * @author Roman
 */
public class Classe {
    private String nomeClasse;
    private ArrayList<Persona> persone;
    
    public Classe(String nomeClasse){
        this.nomeClasse = nomeClasse;
        persone = new ArrayList<Persona>();
    }
    public void addPersona(Persona p){
        persone.add(p);
    }
    @Override
    public String toString() {
        return "Classe{" + "nomeClasse=" + nomeClasse + ", persone=" + persone + '}';
    }
    public int countStudenti() throws DatiException{
        if(persone.size() <= 0) throw new DatiException("Non ci sono persone");
        int count = 0;
        for(Persona p : persone){
            if(p instanceof Studente){
                count++;
            }
        }
        return count;
    }
    public String MediaSopra(){
        String txt = "";
        for(Persona p : persone){
            if(p instanceof Studente){
                if(((Studente) p).getMedia() >= 7.0){
                    txt += p.getNome() +", ";
                }
            }
        }
        return txt;
    }
    public String isInformatica(){
        String txt = "";
        for(Persona p : persone){
            if(p instanceof Professore){
                if(((Professore)p).getMateria() == "Informatica"){
                    txt += p.getCognome() + ", ";
                }
            }
        }
        return txt;
    }
}
