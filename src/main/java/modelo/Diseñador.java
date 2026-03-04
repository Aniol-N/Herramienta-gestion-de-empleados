package modelo;

public class Diseñador extends Empleado {

    private String herramientaDiseno;

    public Diseñador(String dni, String nombre, Salario salario, String herramientaDiseno) {
        super(dni, nombre, salario);
        this.herramientaDiseno = herramientaDiseno;
    }

    public String getHerramientaDiseno() {
        return herramientaDiseno;
    }

    public void setHerramientaDiseno(String herramientaDiseno) {
        this.herramientaDiseno = herramientaDiseno;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Herramienta de diseno: " + herramientaDiseno;
    }
}
