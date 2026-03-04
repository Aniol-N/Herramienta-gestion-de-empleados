package controlador;

import excepciones.ExcepcionEmpleado;
import java.util.ArrayList;
import java.util.Comparator;
import modelo.Diseñador;
import modelo.Empleado;
import modelo.Programador;
import modelo.Salario;
import static util.DataIn.*;

public class ControladorEmpleados {

    private static ArrayList<Empleado> empleados = new ArrayList<>();

    public static Empleado obtenerEmpleadoPorDNI() {
        String dni = textoNoVacio("DNI a buscar: ");
        Empleado e = new Empleado(dni);
        int posicion = empleados.indexOf(e);
        if (posicion != -1) {
            return empleados.get(posicion);
        } else {
            System.out.println("Empleado no encontrado.");
            return null;
        }
    }

    public static void crearEmpleado() {
        int action = enteroPositivo(1, 2, "Selecciona el role del empleado. \n"
                + "1 Programador \n"
                + "2 Disenador \n");

        String dni = textoNoVacio("DNI: ");
        String nombre = textoNoVacio("Nombre: ");

        double salarioBase = doublePositivo("Salario: ");
        double complementos = doublePositivo("Complementos: ");
        Salario salario = new Salario(salarioBase, complementos);

        Empleado e = null;

        switch (action) {
            case 1 -> {
                String lenguajePrincipal = textoNoVacio("Lenguaje Principal: ");
                e = new Programador(dni, nombre, salario, lenguajePrincipal);
            }
            case 2 -> {
                String herramientaDiseño = textoNoVacio("Herramienta de diseno: ");
                e = new Diseñador(dni, nombre, salario, herramientaDiseño);
            }
        }
        System.out.println("Empleado " + e.getNombre() + " agregado correctamente! \n" + e);
        empleados.add(e);
    }

    public static void listarEmpleados() {
        if (!empleados.isEmpty()) {
            System.out.println(empleados);
        } else {
            System.out.println("No hay empleados registrados.");
        }
    }

    public static Empleado modificarEmpleado() {
        Empleado eOld = obtenerEmpleadoPorDNI();
        if (eOld != null) {
            int index = empleados.indexOf(eOld);
            System.out.println("Empleado encontrado: " + eOld);

            int action = enteroPositivo(1, 2, "Selecciona el nuevo role del empleado. \n"
                    + "1 Programador \n"
                    + "2 Disenador \n");

            String dni = textoNoVacio("Nuevo DNI: ");
            String nombre = textoNoVacio("Nuevo nombre: ");

            double salarioBase = doublePositivo("Nuevo salario: ");
            double complementos = doublePositivo("Nuevos complementos: ");
            Salario salario = new Salario(salarioBase, complementos);

            Empleado eNew = null;

            switch (action) {
                case 1 -> {
                    String lenguajePrincipal = textoNoVacio("Nuevo lenguaje principal: ");
                    eNew = new Programador(dni, nombre, salario, lenguajePrincipal);
                }
                case 2 -> {
                    String herramientaDiseño = textoNoVacio("Nueva herramienta de diseno: ");
                    eNew = new Diseñador(dni, nombre, salario, herramientaDiseño);
                }
            }
            empleados.set(index, eNew);
            System.out.println("Empleado " + eNew.getNombre() + " modificado correctamente! \n" + eNew);
            return eNew;
        }
        return null;
    }

    public static void borrarEmpleado() {
        Empleado e = obtenerEmpleadoPorDNI();
        if (e != null) {
            System.out.println("Empleado encontrado: " + e);
            empleados.remove(e);
            System.out.println("Empleado eliminado correctamente.");
        }
    }

    public static void listarOrdenadosPorNombre() {
        ArrayList<Empleado> lista = empleados;
        if (!empleados.isEmpty()) {
            empleados.sort(new Comparator<Empleado>() {
                @Override
                public int compare(Empleado e1, Empleado e2) {
                    return e1.getNombre().compareToIgnoreCase(e2.getNombre());
                }
            });
            ArrayList<Empleado> listaOrdenada = lista;
            System.out.println(listaOrdenada);
        } else {
            System.out.println("No hay empleados registrados.");
        }
    }
}
