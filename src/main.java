import java.util.Scanner;

public class main {
    public static void main(String [] args){
        System.out.println("Sistema de Pesquisa de Veiculos");
        System.out.println("1 - Moto\n2 - Carro\n3 - Sair\n");
        Scanner sc = new Scanner(System.in);
        int escolha = sc.nextInt();

        if(escolha == 1){
            veiculo2.main(args);
        } else if(escolha == 2){
            veiculo.main(args);
        } else if(escolha == 3){
            System.out.println("Saindo do sistema...");
        } else {
            System.out.println("Opção inválida!");
        }
    }
}
