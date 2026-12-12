package it.unisa.diem.softeng.Notifica;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ScriviConfigurazioneMail 
{

    public static void salvaConfigurazioneMail(String host, int porta, String mittente, String utente, String password) 
    {
        if(host == null || host.isEmpty()) throw new IllegalArgumentException("L'host deve essere valorizzato!");
        if(porta < 0) throw new IllegalArgumentException("La porta deve essere >= 0!");
        if(mittente == null || mittente.isEmpty()) throw new IllegalArgumentException("Il mittente deve essere valorizzato!");
        if(utente == null || utente.isEmpty()) throw new IllegalArgumentException("L'utente deve essere valorizzato!");
        if(password == null || password.isEmpty()) throw new IllegalArgumentException("La password deve essere valorizzata!");

        File fileConfigurazione = new File("config-mail.bin");
        
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(fileConfigurazione)))) 
        {
            dos.writeUTF(host);
            dos.writeInt(porta);
            dos.writeUTF(mittente);
            dos.writeUTF(utente);
            dos.writeUTF(password);
        } 
        catch (IOException ex) 
        {
            System.err.println("Errore durante il salvataggio della configurazione: " + ex.getMessage());
        }
    }
}