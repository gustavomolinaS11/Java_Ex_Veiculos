import java.util.Scanner;

public class veiculo2 {
    public static void main(String [] args){
        class Moto{
            String marca;
            String modelo;
            int ano;
            String placa;
            String cor;
            int velocidade;
            
            Moto(String marca, String modelo, int ano, String placa,String cor, int velocidade){
                this.marca = marca;
                this.modelo = modelo;
                this.ano = ano;
                this.placa = placa;
                this.cor = cor;
                this.velocidade = velocidade;
            }

            void acelerar(int incrementar){
                if(this.velocidade < 0){
                    System.out.println("Velocidade inválida!");
                    return;
                }
                this.velocidade += incrementar;
                System.out.println("A velocidade atual é: " + velocidade + "km/h");
            }

            void frear( int decrementar){
                this.velocidade -= decrementar;
                if(this.velocidade < 0){
                    System.out.println("Velocidade inválida!");
                    return;
                }
                System.out.println("A velocidade atual é de: " + velocidade + " km/h");
            }

            void status(){
                System.out.println("Marca: "+ marca);
                System.out.println("Nodelo: " + modelo);
                System.out.println("Ano:" + ano);
                System.out.println("Placa: " + placa);
                System.out.println("Cor: " + cor);
                System.out.println("Velocidade: " + velocidade);
            }
        }

    Moto Honda = new Moto("Honda", "CB500F", 2020, "ATC-342", "Preta", 0);
    Honda.status();
    Honda.acelerar(300);
    Honda.frear(100);
    Honda.status();

    Moto Yamaha = new Moto("Yamaha", "MT-07", 2021, "ABC-123", "Azul", 0);
    Yamaha.status();
    Yamaha.acelerar(250);
    Yamaha.frear(50);
    Yamaha.status();

    
    System.out.print("Puxar dados de qual moto Honda ou Yamaha? ");
    Scanner sc = new Scanner(System.in);
    String escolha = sc.nextLine();
    
    if(escolha.equalsIgnoreCase("Honda")){
        Honda.status();
    } else if(escolha.equalsIgnoreCase("Yamaha")){
        Yamaha.status();
    } else {
        System.out.print("Moto não encontrada.");
        }
    }
}