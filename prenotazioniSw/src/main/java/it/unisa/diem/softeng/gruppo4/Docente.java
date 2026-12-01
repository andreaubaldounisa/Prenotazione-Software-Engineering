/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.gruppo4;

/**
 *
 * @author Franc
 */
public class Docente {
    private String nome;
    private String cognome;
    private String email;
    public Docente(String nome,String cognome,String email){
        this.nome=nome;
        this.cognome=cognome;
        this.email=email;
    }
    public String getNome(){
        return nome;
    }
        public String getCognome(){
        return cognome;
    }
    public String getEmail(){
        return email;
    }
    public void setNome(String nome){
        
    }
    public void setCognome(String cognome){
    
    }
    public void setEMail(String email){
    
    }
    @Override
    public boolean equals(Object o){
        
    }
    @Override
    public int hashCode(){
    
    }
}
