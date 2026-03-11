package org.example;
    import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

    public class Programare {
        private String doctor;
        private LocalDateTime dataOra;

        public Programare(String doctor, LocalDateTime dataOra) {
            this.doctor = doctor;
            this.dataOra = dataOra;
        }

        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            return "Programare la Dr. " + doctor + " pe " + dataOra.format(formatter);
    }
}
