package modelo;

public class Empleado {

    private String dni;
    private String nombre;
    private Salario salario;

    public Empleado(String dni, String nombre, Salario salario) {
        this.dni = dni;
        this.nombre = nombre;
        this.salario = salario;
    }

    public Empleado(String dni) {
        this.dni = dni;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Salario getSalario() {
        return salario;
    }

    public void setSalario(Salario salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "DNI: " + dni
                + ", Nombre: " + nombre
                + ", " + salario.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Empleado)) {
            return false;
        }

        Empleado other = (Empleado) obj;
        return this.dni != null && this.dni.equalsIgnoreCase(other.dni);
    }
}
