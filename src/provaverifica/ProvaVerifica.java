/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaverifica;

/**
 *
 * @author Roman
 */
public class ProvaVerifica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try{
            Persona p1 = new Studente("Ciao", "Buongiorno", 17, 5.5);
            Persona p2 = new Studente("Uno", "Due", 17, 9.5);
            Persona p3 = new Studente("Sale", "Pepe", 17, 9.5);
            Persona p4 = new Studente("Sborra", "Pene", 17, 7.5);
            Persona p5 = new Professore("Laura", "Andreatta", 50, "Informatica");
            Persona p6 = new Professore("Rocco", "Intini", 50, "Informatica");
            Persona p7 = new Professore("Cristina", "Mosna", 50, "Matematica");
            System.out.println(p1.toString());
            System.out.println(p2.toString());
            System.out.println(p3.toString());

            Classe c1 = new Classe("4INC");
            c1.addPersona(p1);
            c1.addPersona(p2);
            c1.addPersona(p3);
            c1.addPersona(p4);
            c1.addPersona(p5);
            c1.addPersona(p6);
            c1.addPersona(p7);
            System.out.println(c1.toString());
            System.out.println("Studenti presenti: " + c1.countStudenti());
            System.out.println("Studenti con la media sopra al 7: " + c1.MediaSopra());
            System.out.println("Professori che fanno informatica: " + c1.isInformatica());
        } catch(DatiException e){
            System.err.println("Errore: " + e.getMessage());
        } finally{
            System.out.println("codice eseguito");
        }
        /*try{
            Persona p = new Persona("Dio", "Cane", 16);
        } catch(DatiException e){
            System.err.println("Errore" + e.getMessage());
        } finally {
            System.out.println("Codice eseguito");
        }*/
        
    }
    
}
