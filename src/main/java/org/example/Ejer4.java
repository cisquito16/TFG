package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Ejer4 {
    public static void main(String[] args) {

        List<Reserva> reservas = new ArrayList<>();
        reservas.add(new Reserva("SolVijaes","Roma",20, 1250.50));
        reservas.add(new Reserva("MundoTours","Paris", 15, 980.00));
        reservas.add(new Reserva("AventuraPlus", "Londres",10, 750.25));

        String archivoCSV = "reservas.csv";

        try (FileWriter writer = new FileWriter(archivoCSV)) {

            for (Reserva rsv : reservas) {
                writer.append(rsv.getAgencia()).append(";");
                writer.append(rsv.getDestino()).append(";");
                writer.append(String.valueOf(rsv.getPlazasContratadas())).append(";");
                writer.append(String.valueOf(rsv.getPagoReserva())).append("\n");
            }

            System.out.println("CSV correctamente creado");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
