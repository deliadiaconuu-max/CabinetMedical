package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;



 abstract class Client {

    protected String nume;
    protected String email;
    protected String parola;
    protected String specializare;

    public Client(String nume, String email, String parola) {
        this.nume = nume;
        this.email = email;
        this.parola = parola;
    }

    public Client(String nume, String email, String parola, String specializare) {
        this.nume = nume;
        this.email = email;
        this.parola = parola;
        this.specializare=specializare;
    }



    public String getEmail() {
        return email;
    }

    public boolean verificaParola(String parola) {
        return this.parola.equals(parola);
    }

    public abstract String getRol();

}

class Doctor extends Client {
    public Doctor(String nume, String email, String parola,String specializare) {
        super(nume, email, parola,specializare);
    }

    @Override
    public String getRol() {
        return "doctor";
    }

    class Pacient extends Client {
        public Pacient(String nume, String email, String parola) {
            super(nume, email, parola);
        }

        @Override
        public String getRol() {
            return "pacient";
        }
    }

}

