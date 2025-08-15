//Classe abstrata veiculo
public abstract class Veiculo {
    //atributos comuns a todos os veiculos
    protected String marca;
    protected String modelo;

    //Construtor
    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    //Metodo concreto (com implementação)
    public void exibirInformacoes() {
        System.out.println("\nMarca: " + marca + "\nModelo: " + modelo);
    }

    //Metodo abstrato (sem implementação)
    //A implementação é obrigatória nas subclasses
    public abstract void acelerar();
}