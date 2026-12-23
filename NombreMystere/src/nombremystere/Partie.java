/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nombremystere;

/**
 *
 * @author ddhar
 */
public class Partie {
    private int nombreSecret;
    private int essais;
    
    public Partie(int nombreSecret){
        this.nombreSecret = nombreSecret;
        this.essais = 0;
    }
    public void proposer (int nombre){
        essais++;
        if (nombre < nombreSecret){
            System.out.println(nombre + " : c'est plus grand");
        }else if (nombre > nombreSecret){
            System.out.println(nombre + " : c'est plus petit");
        }else {
            System.out.println( nombre + ": Bravo c'est le bon nombre");
        }
    }
    public void afficher (){
        System.out.println("Nombre d'essais: "+ essais);
    }
}
