public class ExemploClasseAbstrata {
    public static void main(String[] args) {

        //NAO PODE ser instaciada diretamente
        //Veiculo meuVeiculo = new Veiculo("Jeep", "Compass");

        Carro meuCarro = new Carro("volkswagen", "Nivus");
        Moto minhaMoto = new Moto("BMW","GS1250");

        meuCarro.exibirInformacoes(); //metodo concreto herdado
        meuCarro.acelerar(); //metodo abstrato implementado pelo Carro

        System.out.println();
        System.out.println("-------------------------------------------------");

        minhaMoto.exibirInformacoes(); //metodo concreto herdado
        minhaMoto.acelerar(); //metodo abstrato implementado pela Moto
    }
}
