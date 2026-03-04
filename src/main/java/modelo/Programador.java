package modelo;

public class Programador extends Empleado {

    private String lenguajePrincipal;

    public Programador(String dni, String nombre, Salario salario, String lenguajePrincipal) {
        super(dni, nombre, salario);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Lenguaje principal: " + lenguajePrincipal;
    }
}
