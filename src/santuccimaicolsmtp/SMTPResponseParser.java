/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package santuccimaicolsmtp;

/**
 *
 * @author Santucci.Maicol
 */
public final class SMTPResponseParser {

    private SMTPResponseParser() { }

    
    public static SMTPResponse parse(String rawResponse) {

        rawResponse = rawResponse.trim();
        int code = -1;
        String message = "";

        
        if (rawResponse.length() >= 3) {
         String codeStr = rawResponse.substring(0, 3);
         code = Integer.parseInt(codeStr);
             if (rawResponse.length() > 4) {
             message = rawResponse.substring(4);
            }
        }
           


        return new SMTPResponse(code, message, rawResponse);
    }

   
    public static SMTPResponse parseMultiLine(String rawResponse) {
       

        String[] lines = rawResponse.split("\r?\n");
        int code = -1;
        StringBuilder messageBuilder = new StringBuilder();

        for (String line : lines) {
            line = line.trim();

            
            if (line.length() >= 3) {
                String codeStr = line.substring(0, 3);
                try {
                code = Integer.parseInt(codeStr);
                } 
                catch (NumberFormatException e) {
        
                }

    if (line.length() > 4) {
        messageBuilder.append(line.substring(4)).append(" ");
    }
}
        }

        String message = messageBuilder.toString().trim();
        return new SMTPResponse(code, message, rawResponse);
    }
}
