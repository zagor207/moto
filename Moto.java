 
package moto;
import java.util.*;
 
public class Moto {
private String marca;
private String colore;
private String motore;
private String numero;
private int gare;
private double carburante;
private int marce;
private boolean acceso;
public Moto(){

}
public Moto(String marca,String colore,String motore,String numero,int gare,double carburante,int marce,boolean acceso){
  this.marca=marca;
  this.colore=colore;
  this.motore=motore;
  
  this.numero=numero;
  this.gare=gare;
  this.carburante=carburante;
  this. marce=marce;
  this.acceso=acceso;
}
public void  setMarca(String marca){
    this.marca=marca;
}
public void setColore(String colore){
    this .colore=colore;
}
public void setMotore(String  motore){
    this.motore=motore;
}
public void setNumero(String numero){
    this.numero=numero;
}
 
public void setGare(int gare){
    this. gare=gare;
}
public void setCarburante(double carburante){
    this .carburante=carburante;
}
public void setMarce(int marce){
    this.marce=marce;
}
public void setAcceso(boolean acceso) { this.acceso = acceso; }
public String getMarca(){
    return marca;
}
public String getColore(){
    return colore;
}
public String getMotore(){
    return motore;
}
 

public String getNumero(){
    return numero;
    
}
public int getGare(){
    return gare;
}
public double getCarburante(){
    return carburante;
}
public int getMarce(){
    return marce;
}
public boolean getAcceso(){
    return acceso;
}
//  Metodo per accendere la moto
    public void accendi() {
        if (!acceso) {
            acceso = true;
            System.out.println("La moto è stata accesa.");
        } else {
            System.out.println("La moto è già accesa.");
        }
    }

    //  Metodo per spegnere la moto
    public void spegni() {
        if (acceso) {
            acceso = false;
            System.out.println("La moto è stata spenta.");
        } else {
            System.out.println("La moto è già spenta.");
        }
    }

    //  Metodo per rifornire
    public void rifornire(double litri) {
        if (litri > 0) {
            carburante += litri;
            System.out.println("Hai rifornito " + litri + " litri. Totale carburante: " + carburante + " litri.");
        } else {
            System.out.println("Quantità non valida!");
        }
    }

    //  Metodo per gareggiare
    public void gareggia() {
        if (acceso && carburante > 0) {
            gare++;
            carburante -= 1; // consumo simbolico
            System.out.println("Hai corso una gara! Gare totali: " + gare + ", carburante rimasto: " + carburante);
        } else {
            System.out.println("Impossibile gareggiare: la moto è spenta o senza carburante.");
        }
    }
public void Stampa(){
 System.out.println(
    "-marca \t\t " + this.marca +
    "\n-colore \t " + this.colore +
    "\n-motore \t " + this.motore +
     
    "\n-numero \t " + this.numero +
    "\n-gare \t\t " + this.gare +
    "\n-carburante \t " + this.carburante +
    "\n-marce \t\t " + this.marce+
         "\n-acceso \t " + this.acceso 
);
}
    public static void main(String[] args) {
      Moto moto1 = new Moto("Ducati", "Rosso", "Elettrico", "32",  14, 5.0,6 ,false);
    moto1.Stampa();    
    System.out.println("\n------------------------------\n");
    Moto moto2=new Moto();
    moto2.setMarca("honda");
    moto2.setColore("gialla");
    moto2.setMotore("benzina");
    moto2.setAcceso(true);
    moto2.setNumero("45");
    moto2.setGare(3);
    moto2.setCarburante(2.0);
    moto2.setMarce(5);
    moto2.Stampa();
    System.out.println("\n------------------------------\n");
    Moto moto3=new Moto("kawasaki","verde","diesel","54",19,3.0,7,false);
    moto3.Stampa();
}
}