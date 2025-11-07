/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package santuccimaicolsmtp;

/**
 *
 * @author Santucci.Maicol
 */
public class SMTPResponse {
    private int code;
    private String message;
    private String rawResponse;

    public SMTPResponse(int code, String message, String rawResponse) {
        this.code = code;
        this.message = message;
        this.rawResponse = rawResponse;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getRawResponse() {
        return rawResponse;
    }

    public boolean isSuccess() {
        return code >= 200 && code < 300;
    }

    public boolean isError() {
        return code >= 400;
    }

    public boolean isIntermediate() {
        return code >= 300 && code < 400;
    }

    @Override
    public String toString() {
        return code + " " + message;
    }

    public String toDetailedString() {
        return "Code: " + code + "\nMessage: " + message + "\nRaw: " + rawResponse;
    }
}
