public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected double peso; //

    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }


    public abstract String emitirSonido();
    public abstract double costoAlimentacionDiaria();


    public String dormir() {
        return nombre + " está durmiendo. Zzz...";
    }

    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
}