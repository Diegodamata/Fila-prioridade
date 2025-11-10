import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Fila de prioridade

        Scanner sc = new Scanner(System.in);
        Fila fila = new Fila();

        menu();
        int opc = sc.nextInt();
        if (opc == 0){
            System.out.println("Volte sempre!");
            return;
        }

        while (opc != 0) {
            switch (opc){
                case 1:
                    System.out.print("Informe o valor: ");
                    int valor = sc.nextInt();
                    fila.enqueue(valor);
                    break;
                case 2:
                    fila.dequeue();
                    break;
                case 3:
                    System.out.println(fila);
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }

            menu();
            opc = sc.nextInt();
            if (opc == 0){
                System.out.println("Volte sempre!");
            }
        }

        sc.close();
    }

    public static void menu(){
        System.out.println("0 - SAIR");
        System.out.println("1 - INSERIR");
        System.out.println("2 - REMOVER");
        System.out.println("3 - IMPRIMIR");
    }
}