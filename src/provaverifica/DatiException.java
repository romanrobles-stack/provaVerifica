/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaverifica;

/**
 *
 * @author Roman
 */
public class DatiException extends Exception {
    public DatiException(String msg){
        super(msg);
    }
    public DatiException(){
        super("Non ci sono i dati");
    }
}
