public class AvaliacaoFisica {

    private double peso;
    private double altura;

    public AvaliacaoFisica(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }
}