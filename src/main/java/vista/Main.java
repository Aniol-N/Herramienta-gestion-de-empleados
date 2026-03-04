package vista;

import static controlador.ControladorEmpleados.*;
import static util.DataIn.*;

public class Main {

    public static void main(String[] args) {
        boolean exit = false;
        int userAction;

        try {
            do {
                System.out.println("\nMENU EMPLEADOS");
                System.out.println("1 Obtener un empleado por su DNI");
                System.out.println("2 Dar de alta empleado");
                System.out.println("3 Listar empleados");
                System.out.println("4 Modificar empleado");
                System.out.println("5 Borrar empleado");
                System.out.println("6 Listar empleados ordenados alfabeticamente por su nombre");
                System.out.println("7 Salir");

                userAction = enteroPositivo(1, 7, "\n Elige una opcion valida.");

                switch (userAction) {
                    case 1 -> obtenerEmpleadoPorDNI();
                    case 2 -> crearEmpleado();
                    case 3 -> listarEmpleados();
                    case 4 -> modificarEmpleado();
                    case 5 -> borrarEmpleado();
                    case 6 -> listarOrdenadosPorNombre();
                    case 7 -> exit = true;
                }
            } while (!exit);
        } catch (Exception e) {
            System.out.println("Error en la vista.");
        }
    }
}
