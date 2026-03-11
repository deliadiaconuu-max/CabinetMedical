package org.example;

import java.util.*;

public class Pacient {

    private String nume;
    private String email;
    private String parola;

    // Fișa medicală
    public static List<Programare> programari;       // programările făcute
    public static List<String> diagnostice;           // diagnostice puse de doctor
    public static List<String> tratamentePrescrise;  // tratamente prescrise

    public Pacient(String nume, String email, String parola) {
        this.nume = nume;
        this.email = email;
        this.parola = parola;
        this.programari = new ArrayList<>();
        this.diagnostice = new ArrayList<>();
        this.tratamentePrescrise = new ArrayList<>();
    }

    // --- Metode pentru adăugare ---
    public static void adaugaProgramare(Programare p) {
        programari.add(p);
    }

    public static void adaugaDiagnostic(String diagnostic) {
        diagnostice.add(diagnostic);
    }

    public static void adaugaTratament(String tratament) {
        tratamentePrescrise.add(tratament);
    }

    // --- Metode pentru vizualizare ---
    public static void afiseazaIstoricProgramari(String nume) {
        System.out.println("Istoric programari pentru pacientul " + nume + ":");
        if (programari.isEmpty()) {
            System.out.println("Nu exista programari.");
            return;
        }
        for (Programare p : programari) {
            System.out.println("- " + p);
        }
    }

    public static void afiseazaDiagnostice() {
        System.out.println("Diagnostice:");
        if (diagnostice.isEmpty()) {
            System.out.println("Nu exista diagnostice.");
            return;
        }
        for (String d : diagnostice) {
            System.out.println("- " + d);
        }
    }

    public static void afiseazaTratamente() {
        System.out.println("Tratamente prescrise:");
        if (tratamentePrescrise.isEmpty()) {
            System.out.println("Nu exista tratamente prescrise.");
            return;
        }
        for (String t : tratamentePrescrise) {
            System.out.println("- " + t);
        }
    }
    public String getNume() {
        return nume;
    }

    public String getEmail() {
        return email;
    }

    public String getParola() {
        return parola;
    }

    // toString pentru afișare rapidă
    @Override
    public String toString() {
        return "Pacient: " + nume + ", Email: " + email + "Parola: "+parola;
    }
}