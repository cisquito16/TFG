package org.example;

public class Reserva {

    private String agencia;

    private String destino;

    private int plazasContratadas;

    private double pagoReserva;

    public Reserva() { }

    public Reserva(String agencia, String destino, int plazasContratadas, double pagoReserva) {
        this.agencia = agencia;
        this.destino = destino;
        this.plazasContratadas = plazasContratadas;
        this.pagoReserva = pagoReserva;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getPlazasContratadas() {
        return plazasContratadas;
    }

    public void setPlazasContratadas(int plazasContratadas) {
        this.plazasContratadas = plazasContratadas;
    }

    public double getPagoReserva() {
        return pagoReserva;
    }

    public void setPagoReserva(double pagoReserva) {
        this.pagoReserva = pagoReserva;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "agencia='" + agencia + '\'' +
                ", destino='" + destino + '\'' +
                ", plazasContratadas=" + plazasContratadas +
                ", pagoReserva=" + pagoReserva +
                '}';
    }
}
