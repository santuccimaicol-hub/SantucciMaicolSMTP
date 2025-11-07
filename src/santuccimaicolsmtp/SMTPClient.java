/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package santuccimaicolsmtp;



import java.io.*;
import java.net.Socket;

public class SMTPClient {

    private BufferedReader reader;
    private BufferedWriter writer;
    private Socket socket;
    private SMTPResponse lastResponse;

   
    public SMTPClient(String server, int port) {
        try {
            socket = new Socket(server, port);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            
            String banner = readServerResponse();
            System.out.println("SERVER: " + banner);
        } catch (IOException e) {
            System.out.println("Errore di connessione: " + e.getMessage());
        }
    }

    
    private String readServerResponse() {
        StringBuilder response = new StringBuilder();
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line).append("\n");
             
                if (line.length() < 4 || line.charAt(3) != '-') {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura della risposta: " + e.getMessage());
        }

        String respStr = response.toString().trim();
        lastResponse = SMTPResponseParser.parseMultiLine(respStr);
        return respStr;
    }

  
    private SMTPResponse sendCommand(String command) {
        try {
            System.out.println("CLIENT: " + command);
            writer.write(command + "\r\n");
            writer.flush();

            String resp = readServerResponse();
            System.out.println("SERVER: " + resp);
        } catch (IOException e) {
            System.out.println("Errore durante l'invio del comando: " + e.getMessage());
        }
        return lastResponse;
    }

    
    public SMTPResponse helo(String host) {
        return sendCommand("HELO " + host);
    }

    public SMTPResponse from(String from) {
        return sendCommand("MAIL FROM:<" + from + ">");
    }

    public SMTPResponse to(String to) {
        return sendCommand("RCPT TO:<" + to + ">");
    }

    public SMTPResponse data(String subject, String message) {
        sendCommand("DATA");
        try {
            writer.write("Subject: " + subject + "\r\n");
            writer.write("\r\n" + message + "\r\n.\r\n");
            writer.flush();
        } catch (IOException e) {
            System.out.println("Errore durante l'invio del messaggio: " + e.getMessage());
        }
        return SMTPResponseParser.parse(readServerResponse());
    }

    public SMTPResponse quit() {
        SMTPResponse response = sendCommand("QUIT");
        closeConnection();
        return response;
    }

    public void closeConnection() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Connessione chiusa.");
            }
        } catch (IOException e) {
            System.out.println("Errore durante la chiusura della connessione: " + e.getMessage());
        }
    }

    public SMTPResponse getLastResponse() {
        return lastResponse;
    }
}
