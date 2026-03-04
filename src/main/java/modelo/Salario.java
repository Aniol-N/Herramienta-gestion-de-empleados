package modelo;

public class Salario {

    private double salarioBase;
    private double complementos;

    public Salario(double salarioBase, double complementos) {
        this.salarioBase = salarioBase;
        this.complementos = complementos;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getComplementos() {
        return complementos;
    }

    public void setComplementos(double complementos) {
        this.complementos = complementos;
    }

    public double calcularSalarioTotal() {
        return salarioBase + complementos;
    }

    @Override
    public String toString() {
        return "Salario Base: " + salarioBase
                + ", Complementos: " + complementos
                + ", Total: " + calcularSalarioTotal();
    }
}
