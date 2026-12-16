package unidad03.ejercicios.repasoExamen2;

import java.time.LocalDate;

public class Conductor {
    private String codCliente;
    private String nombre;
    private Boolean clienteFrecuente;
    private LocalDate fechaCarnet;

    public Conductor(String codCliente, String nombre, Boolean clienteFrecuente, LocalDate fechaCarnet) {
        this.codCliente = codCliente;
        this.nombre = nombre;
        this.clienteFrecuente = clienteFrecuente;
        this.fechaCarnet = fechaCarnet;
    }

    public String getCodCliente() {
        return codCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public Boolean getClienteFrecuente() {
        return clienteFrecuente;
    }

    public LocalDate getFechaCarnet() {
        return fechaCarnet;
    }

    @Override
    public String toString() {
        return nombre + " (" + codCliente + ")";
    }
}
