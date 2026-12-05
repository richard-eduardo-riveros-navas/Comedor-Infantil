package co.edu.udec.poo.richard.riveros.domain.model;

import java.time.LocalDate;

public class Pagador extends Persona {
    private final String telefono;
    private String cuenta;
    private LocalDate fechaCambioCuenta;

    public Pagador(String dni, String nombre, String direccion, String telefono, String cuenta) {
        super(dni, nombre, direccion);
        this.telefono = telefono;
        this.cuenta = cuenta;
    }

    public void cambiarCuenta(String nuevaCuenta, LocalDate fecha) {
        this.cuenta = nuevaCuenta;
        this.fechaCambioCuenta = fecha;
    }

    public String resumen() {
        String texto = datos() + " - Tel: " + telefono + " - Cuenta: " + cuenta;
        if (fechaCambioCuenta != null) {
            texto = texto + " (cambiada el " + fechaCambioCuenta + ")";
        }
        return texto;
    }
}
