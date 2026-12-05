package co.edu.udec.poo.richard.riveros.ui;

import co.edu.udec.poo.richard.riveros.domain.model.Registro;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Consola {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrar(String texto) {
        System.out.println(texto);
    }

    public void mostrarLista(List<? extends Registro> elementos) {
        if (elementos.isEmpty()) {
            mostrar("   (sin registros)");
        }
        for (Registro r : elementos) {
            mostrar("   " + r.resumen());
        }
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                mostrar("Escriba un numero.");
            }
        }
    }

    public LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                return LocalDate.parse(leerTexto(mensaje + " (aaaa-mm-dd)"));
            } catch (DateTimeParseException e) {
                mostrar("Fecha no valida. Ejemplo: 2026-11-30");
            }
        }
    }

    public List<String> leerLista(String mensaje) {
        List<String> resultado = new ArrayList<>();
        for (String parte : leerTexto(mensaje + " (separados por coma)").split(",")) {
            if (!parte.trim().isEmpty()) {
                resultado.add(parte.trim());
            }
        }
        return resultado;
    }
}
