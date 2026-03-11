package org.example;

import java.util.*;

import static org.example.Pacient.adaugaDiagnostic;
import static org.example.Pacient.*;
import static org.example.Client.*;

public class Main {

    static List<Client> utilizatori = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    private static List<Doctor> doctori = new ArrayList<>();
    private static List<Pacient> pacienti = new ArrayList<>();
    private static Map<String, List<String>> oreDisponibile = new HashMap<>();
    Set<String> specializari = new HashSet<>();
    List<String> listaSpecializari = new ArrayList<>(specializari);


    public static void main(String[] args) {


        while (true) {
            System.out.println("\n=== MENIU PRINCIPAL ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Iesire");
            System.out.print("Alege o optiune: ");
            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    System.out.println("La revedere!");
                    return;
                default:
                    System.out.println("Optiune invalida!");
            }
        }
    }

    private static void register() {
        System.out.println("\n--- Inregistrare ---");
        System.out.print("Nume: ");
        String nume = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Parola: ");
        String parola = scanner.nextLine();
        System.out.print("Rol (pacient/doctor): ");
        String rol = scanner.nextLine().toLowerCase();
        String specializare=new String();
        if(rol.equalsIgnoreCase("doctor"))
            {
                System.out.print("Specializare: ");
                specializare = scanner.nextLine();
            }


        for (Client u : utilizatori) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Acest email este deja folosit!");
                return;
            }
        }

        Doctor noud;
        Pacient noup;
        if (rol.equals("doctor")) {
            noud= new Doctor(nume, email, parola, specializare);

            utilizatori.add(noud);
            System.out.println("Utilizator inregistrat cu succes!");
        } else if (rol.equals("pacient")) {
            noup=new Pacient(nume, email, parola);
            //utilizatori.add(noup);
            System.out.println("Utilizator inregistrat cu succes!");
        } else {
            System.out.println("Rol invalid!");
            return;
        }

//        Doctor d=new Doctor("Ionescu", "ionescu@clinica.com","ionescuC","Cardiologie");
//        doctori.add(d);
//        System.out.println("Utilizator inregistrat cu succes!");
    }

    private static void login() {
        System.out.println("\n--- Autentificare ---");
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Parola: ");
        String parola = scanner.nextLine();

        for (Client u : utilizatori) {
            if (u.getEmail().equalsIgnoreCase(email) && u.verificaParola(parola)) {
                System.out.println("Autentificare reusita ca " + u.getRol() + "!");
                afiseazaMeniuUtilizator(u);
                return;
            }
        }

        System.out.println("Email sau parola gresita!");
    }

    private static void afiseazaMeniuUtilizator(Client u) {
        System.out.println("Bine ai venit, " + u.nume + " (" + u.getRol() + ")!");
            if(u.getRol().equalsIgnoreCase("doctor"))
                meniuDoctor(u);
            else if (u.getRol().equals("pacient")) {
                meniuPacient(u);
            }
    }

    private static void meniuDoctor(Client doctor) {
        while (true) {
            System.out.println("\n=== Meniu Doctor ===");
            System.out.println("1. Vezi programarile");
            System.out.println("2. Pune diagnostic");
            System.out.println("3. Prescrie tratament");
            System.out.println("4. Logout");
            System.out.print("Alege optiunea: ");
            String opt = scanner.nextLine();

            switch (opt) {
                case "1":
                    System.out.println("Afisare programari: ");
                    veziProgramarile(doctor.nume);
                    break;
                case "2":
                    System.out.println("Pune diagnostic: ");
                    puneDiagnostic();
                    break;
                case "3":
                    System.out.println("Prescrie tratament ");
                    prescrieTratament();
                    break;
                case "4":
                    System.out.println("Logout...");
                    return;
                default:
                    System.out.println("Optiune invalida!");
            }
        }
    }

    private static void veziProgramarile(String nume) {
        System.out.println("Lista programarilor tale:");
        afiseazaIstoricProgramari(nume);

    }

    private static void puneDiagnostic() {
        System.out.print("Introdu numele pacientului pentru care pui diagnostic: ");
        String numeProg = scanner.nextLine();

        System.out.print("Introdu diagnosticul: ");
        String diagnostic = scanner.nextLine();
        adaugaDiagnostic(diagnostic);

        System.out.println("Diagnostic salvat pentru pacientul " + numeProg + ": " + diagnostic);
    }

    private static void prescrieTratament() {
        System.out.print("Introdu ID-ul programarii pentru care prescrii tratament: ");
        String idProg = scanner.nextLine();

        System.out.print("Introdu tratamentul recomandat: ");
        String tratament = scanner.nextLine();
        adaugaTratament(tratament);
        System.out.println("Tratament salvat pentru programarea " + idProg + ": " + tratament);
    }

    private static void meniuPacient(Client pacient) {
        while (true) {
            System.out.println("\n=== Meniu Pacient ===");
            System.out.println("1. Solicita programare");
            System.out.println("2. Vezi istoricul programarilor");
            System.out.println("3. Logout");
            System.out.print("Alege optiunea: ");
            String opt = scanner.nextLine();

            switch (opt) {
                case "1":
                    System.out.println("Solicita programare: ");
                    realizeazaProgramare();
                    break;
                case "2":
                    System.out.println("Istoric programari ");
                    afiseazaIstoricProgramari(pacient.nume);
                    break;
                case "3":
                    System.out.println("Logout...");
                    return;
                default:
                    System.out.println("Optiune invalida!");
            }
        }
    }

    public static void realizeazaProgramare() {
        System.out.println("Alege specializarea:");
        String specializareAleasa=scanner.nextLine();

        // Filtram doctorii dupa specializare
        List<Doctor> doctoriFiltrati = new ArrayList<>();
        for (Doctor d : doctori) {
            if (d.specializare.equalsIgnoreCase(specializareAleasa)) {
                doctoriFiltrati.add(d);
            }
        }

        if (doctoriFiltrati.isEmpty()) {
            System.out.println("Nu exista doctori disponibili pentru aceasta specializare.");
            return;
        }

        System.out.println("Doctori disponibili:");
        for (int j = 0; j < doctoriFiltrati.size(); j++) {
            System.out.println((j + 1) + ". " + doctoriFiltrati.get(j));
        }
        System.out.print("Alege doctor (nr): ");
        int nrDoc = Integer.parseInt(scanner.nextLine());
        if (nrDoc < 1 || nrDoc > doctoriFiltrati.size()) {
            System.out.println("Doctor invalid!");
            return;
        }
        Doctor doctorAleas = doctoriFiltrati.get(nrDoc - 1);

        // Afisam orele disponibile pentru doctor
        List<String> ore = oreDisponibile.getOrDefault(doctorAleas.nume, new ArrayList<>());
        if (ore.isEmpty()) {
            System.out.println("Nu exista ore disponibile pentru acest doctor.");
            return;
        }

        System.out.println("Ore disponibile:");
        for (int k = 0; k < ore.size(); k++) {
            System.out.println((k + 1) + ". " + ore.get(k));
        }
        System.out.print("Alege ora (nr): ");
        int nrOra = Integer.parseInt(scanner.nextLine());
        if (nrOra < 1 || nrOra > ore.size()) {
            System.out.println("Ora invalida!");
            return;
        }
        String oraAleasa = ore.get(nrOra - 1);
        // Aici trimiti datele la server pentru a salva programarea (doctorAleas, oraAleasa, pacient)
        System.out.println("Programarea a fost realizata cu succes pentru " + oraAleasa + " la " + doctorAleas.nume);
    }


}