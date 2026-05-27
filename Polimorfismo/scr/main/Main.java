import java.util.Scanner;

public class Main {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar cliente");
            System.out.println("3 - Realizar empréstimo");
            System.out.println("4 - Finalizar empréstimo");
            System.out.println("5 - Sair");

            opcao = sc.nextInt();

            if(opcao == 1) {

                System.out.println("Veículo cadastrado");

            } else if(opcao == 2) {

                System.out.println("Cliente cadastrado");

            } else if(opcao == 3) {

                System.out.println("Empréstimo realizado");

            } else if(opcao == 4) {

                System.out.println("Empréstimo finalizado");

            }
        } while(opcao != 5);

        System.out.println("Sistema encerrado");
    }

}
