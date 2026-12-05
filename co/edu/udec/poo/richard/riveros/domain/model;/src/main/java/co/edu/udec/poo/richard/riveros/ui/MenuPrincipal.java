package co.edu.udec.poo.richard.riveros.ui;

import co.edu.udec.poo.richard.riveros.service.ConsumoService;
import co.edu.udec.poo.richard.riveros.service.MenuService;
import co.edu.udec.poo.richard.riveros.service.NinoService;
import co.edu.udec.poo.richard.riveros.service.PersonaService;

public class MenuPrincipal {
    private final Consola c;
    private final PersonaService personas;
    private final NinoService ninos;
    private final MenuService menus;
    private final ConsumoService consumos;

    public MenuPrincipal(Consola consola, PersonaService personas, NinoService ninos,
                         MenuService menus, ConsumoService consumos) {
        this.c = consola;
        this.personas = personas;
        this.ninos = ninos;
        this.menus = menus;
        this.consumos = consumos;
    }

    public void ejecutar() {
        int opcion = -1;
        while (opcion != 0) {
            c.mostrar("\n=== COMEDOR INFANTIL ===");
            c.mostrar("1. Registrar   2. Consultar   3. Dar de baja a un nino");
            c.mostrar("4. Verificar quien recoge a un nino   5. Dias de un asesor en un area   0. Salir");
            opcion = c.leerEntero("Opcion");
            try {
                if (opcion == 1) {
                    registrar();
                } else if (opcion == 2) {
                    consultar();
                } else if (opcion == 3) {
                    ninos.darDeBaja(c.leerTexto("Matricula"), c.leerFecha("Fecha de baja"));
                    c.mostrar("Nino dado de baja.");
                } else if (opcion == 4) {
                    verificarRecogida();
                } else if (opcion == 5) {
                    c.mostrar("Dias: " + personas.diasEnArea(c.leerTexto("Codigo del asesor"), c.leerTexto("Area")));
                }
            } catch (RuntimeException e) {
                c.mostrar("ERROR: " + e.getMessage());
            }
        }
    }

    private void registrar() {
        c.mostrar("1 Pagador  2 Autorizada  3 Nino  4 Autorizar para nino  5 Ingrediente  6 Plato");
        c.mostrar("7 Menu  8 Alergia  9 Comida consumida  10 Asesor  11 Asignar asesor  12 Cambiar cuenta");
        int tipo = c.leerEntero("Que desea registrar");
        if (tipo == 1) {
            personas.registrarPagador(c.leerTexto("DNI"), c.leerTexto("Nombre"), c.leerTexto("Direccion"),
                    c.leerTexto("Telefono"), c.leerTexto("Cuenta bancaria"));
        } else if (tipo == 2) {
            personas.registrarAutorizada(c.leerTexto("DNI"), c.leerTexto("Nombre"), c.leerTexto("Direccion"),
                    c.leerTexto("Telefono"), c.leerTexto("Relacion con el nino"));
        } else if (tipo == 3) {
            ninos.registrar(c.leerTexto("Matricula"), c.leerTexto("Nombre"), c.leerFecha("Nacimiento"),
                    c.leerFecha("Ingreso"), c.leerTexto("DNI del pagador"));
        } else if (tipo == 4) {
            ninos.autorizar(c.leerTexto("Matricula"), c.leerTexto("DNI de la persona autorizada"));
        } else if (tipo == 5) {
            menus.crearIngrediente(c.leerTexto("Nombre del ingrediente"));
        } else if (tipo == 6) {
            menus.crearPlato(c.leerTexto("Nombre del plato"), c.leerLista("Ingredientes"));
        } else if (tipo == 7) {
            menus.crearMenu(c.leerTexto("Numero de menu"), c.leerLista("Platos (ya creados)"));
        } else if (tipo == 8) {
            ninos.registrarAlergia(c.leerTexto("Matricula"), c.leerTexto("Ingrediente prohibido"));
        } else if (tipo == 9) {
            consumos.registrar(c.leerTexto("Matricula"), c.leerTexto("Numero de menu"), c.leerFecha("Fecha"));
        } else if (tipo == 10) {
            personas.registrarAsesor(c.leerTexto("Codigo"), c.leerTexto("Nombre"), c.leerTexto("Direccion"),
                    c.leerTexto("Titulacion"));
        } else if (tipo == 11) {
            personas.asignarAsesor(c.leerTexto("Codigo del asesor"), c.leerTexto("Empresa"), c.leerTexto("Area"),
                    c.leerFecha("Fecha de inicio"));
        } else if (tipo == 12) {
            personas.cambiarCuenta(c.leerTexto("DNI del pagador"), c.leerTexto("Nueva cuenta"), c.leerFecha("Fecha"));
        } else {
            c.mostrar("Opcion no valida.");
            return;
        }
        c.mostrar("Listo.");
    }

    private void consultar() {
        c.mostrar("1 Ninos  2 Pagadores  3 Autorizadas  4 Ingredientes  5 Platos  6 Menus  7 Asesores  8 Comidas de un nino");
        int tipo = c.leerEntero("Que desea consultar");
        if (tipo == 1) {
            c.mostrarLista(ninos.listar());
        } else if (tipo == 2) {
            c.mostrarLista(personas.listarPagadores());
        } else if (tipo == 3) {
            c.mostrarLista(personas.listarAutorizadas());
        } else if (tipo == 4) {
            c.mostrarLista(menus.listarIngredientes());
        } else if (tipo == 5) {
            c.mostrarLista(menus.listarPlatos());
        } else if (tipo == 6) {
            c.mostrarLista(menus.listarMenus());
        } else if (tipo == 7) {
            c.mostrarLista(personas.listarAsesores());
        } else if (tipo == 8) {
            c.mostrarLista(consumos.listarDeNino(c.leerTexto("Matricula")));
        } else {
            c.mostrar("Opcion no valida.");
        }
    }

    private void verificarRecogida() {
        String matricula = c.leerTexto("Matricula");
        String dni = c.leerTexto("DNI de quien recoge");
        if (ninos.puedeRecoger(matricula, dni)) {
            c.mostrar("AUTORIZADO.");
        } else {
            c.mostrar("NO AUTORIZADO: no entregue al nino.");
        }
    }
}
