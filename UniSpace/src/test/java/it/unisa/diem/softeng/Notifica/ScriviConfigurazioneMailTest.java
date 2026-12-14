package it.unisa.diem.softeng.Notifica;

import java.io.File;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test per ScriviConfigurazioneMail
 * @author Andrea Ubaldo Buscetto
 */
public class ScriviConfigurazioneMailTest 
{
    private String host;
    private int porta;
    private String mittente;
    private String utente;
    private String password;
    private ConfigurazioneMail configurazioneMail;

    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testSalvaConfigurazioneMail1() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: host vuoto");
        
        host = "";
        porta = 587;
        mittente = "unispaceemail@gmail.com";
        utente = "unispaceemail@gmail.com";
        password = "password-di-esempio";
        File file = File.createTempFile("mailSettings", ".bin");

        assertThrows(IllegalArgumentException.class, () -> ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password));
    }
    
    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testSalvaConfigurazioneMail2() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: porta < 0");
        
        host = "smtp.gmail.com";
        porta = -5;
        mittente = "unispaceemail@gmail.com";
        utente = "unispaceemail@gmail.com";
        password = "password-di-esempio";
        File file = File.createTempFile("mailSettings", ".bin");

        assertThrows(IllegalArgumentException.class, () -> ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password));
    }
   
    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testSalvaConfigurazioneMail3() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: mitente vuoto");
        
        host = "smtp.gmail.com";
        porta = 587;
        mittente = "";
        utente = "unispaceemail@gmail.com";
        password = "password-di-esempio";
        File file = File.createTempFile("mailSettings", ".bin");

        assertThrows(IllegalArgumentException.class, () -> ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password));
    }
    
    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testSalvaConfigurazioneMail4() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: utente vuoto");
        
        host = "smtp.gmail.com";
        porta = 587;
        mittente = "unispaceemail@gmail.com";
        utente = "";
        password = "password-di-esempio";
        File file = File.createTempFile("mailSettings", ".bin");

        assertThrows(IllegalArgumentException.class, () -> ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password));
    }
    
    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testSalvaConfigurazioneMail5() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: password vuota");
        
        host = "smtp.gmail.com";
        porta = 587;
        mittente = "unispaceemail@gmail.com";
        utente = "unispaceemail@gmail.com";
        password = "";
        File file = File.createTempFile("mailSettings", ".bin");

        assertThrows(IllegalArgumentException.class, () -> ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password));
    }
   
    /**
     * @brief Verifica di SalvaConfigurazioneMail
     * @post Il test ha successo se viene creato un file.
     */
    @Test
    public void testSalvaConfigurazioneMail6() throws IOException 
    {
        System.out.println("Test di salvaConfigurazioneMail: dati validi");
        
        host = "smtp.gmail.com";
        porta = 587;
        mittente = "unispaceemail@gmail.com";
        utente = "unispaceemail@gmail.com";
        password = "password-di-esempio";
        File file = File.createTempFile("mailSettings", ".bin");

        ScriviConfigurazioneMail.salvaConfigurazioneMail(file,host, porta, mittente, utente, password);
        
        configurazioneMail = new ConfigurazioneMail(file);

        assertEquals(configurazioneMail.getHost(), host);
        assertEquals(configurazioneMail.getPorta(), porta);
        assertEquals(configurazioneMail.getMittente(), mittente);
        assertEquals(configurazioneMail.getUtente(), utente);
        assertEquals(configurazioneMail.getPassword(), password);
    }
    
}
