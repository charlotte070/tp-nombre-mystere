/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nombremystere;

/**
 *
 * @author ddhar
 */
public class NombreMystere {
    public static void main(String[] args) {
        // TODO code application logic here
    System.out.println("   Le nombre Mystere   ");
   Partie partie = new Partie (42);
   partie.proposer(50);
   partie.proposer(25);
   partie.proposer(42);
   partie.afficher();
    }
    
}
