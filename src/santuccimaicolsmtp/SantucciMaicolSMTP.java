/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package santuccimaicolsmtp;

import java.io.IOException;

/**
 *
 * @author Santucci.Maicol
 */
public class SantucciMaicolSMTP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        
          try {
            
            SMTPClient client = new SMTPClient("localhost", 25);
            client.helo("maicol");

           
            client.from("SantucciMaicol@localhost");

           
            client.to("Santucci@localhost");

            
            client.data("Prova PaperCut SMTP", 
                        "Ciao\nQuesta è una mail da Netbeans");

           
            client.quit();
            client.closeConnection();

           

        } catch (Exception e) {
            System.err.println("Errore durante l'invio della mail:");
            e.printStackTrace();
        }
    }
    
}
