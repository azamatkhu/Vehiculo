//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    // Un constructor
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Un metodo de mostrar informacion sobre vehiculo
    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
    }

    public static void main(String[] args) {
        Vehiculo c = new Coche("BMW","X1",2007,5);
        c.mostrarInformacion();

        Vehiculo m = new Moto("Suzuki","Lebron",2015,300);
        m.mostrarInformacion();
    }
}