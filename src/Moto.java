//Subclasse moto
public class Moto extends Veiculo {

    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void acelerar() {
        System.out.println();
        System.out.println("A moto " + modelo + " está acelerando de forma agressiva!");
    }
}