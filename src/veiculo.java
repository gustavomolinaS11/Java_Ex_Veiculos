
public class veiculo {
    public static void main(String [] args){
        class Carro{
            String marca;
            String modelo;
            int ano;
            String cor;
            String placa;
            int velocidade;

            Carro(String marca, String modelo, int ano, String cor, String placa){
                this.marca = marca;
                this.modelo = modelo;
                this.ano = ano;
                this.cor = cor;
                this.placa = placa;
                this.velocidade = 0;
            }

            void acelerar(int incrementar){

                if(this.velocidade < 0){
                    System.out.println("Velocidade inválida!");
                    return;
                }
                this. velocidade += incrementar;
                System.out.println("A velocidade atual é: " + velocidade + " km/h");

            }

            void frear(int decrementar){
                this. velocidade -= decrementar;
                if(this.velocidade < 0){
                    System.out.println("Velocidade inválida!");                    
                }
                System.out.println("A velocidade atual é de: " + velocidade + " km/h");
            }
            void status(){
                System.out.println("Marca: "+ marca);
                System.out.println("Modelo: "+ modelo);
                System.out.println("Ano: "+ ano);
                System.out.println("Cor: "+ cor);
                System.out.println("Placa: "+ placa);
                System.out.println("Velocidade: "+ velocidade);
                
            }
        }

        Carro meuCarro = new Carro("Chevrolet", "Vectra", 2004, "Prata", "ABC-1234");
        meuCarro.status();
        meuCarro.acelerar(90);
        meuCarro.frear(30);
        meuCarro.status();

    }
}
