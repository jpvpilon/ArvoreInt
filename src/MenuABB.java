import java.util.Scanner;

public class MenuABB {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ABBint abb = new ABBint();
        int opcao;
        do {
            System.out.println("0 - Sair");
            System.out.println("1 - Inserir valor");
            System.out.println("2 - Apresentar valores");
            System.out.println("Opcao: ");
            opcao = in.nextInt();
            switch (opcao) {
                case 0:
                    System.out.println("Fechando a execucao");
                    break;
                case 1:
                    System.out.println("Valor a ser inserido: ");
                    int valor = in.nextInt();
                    abb.root = abb.inserir(abb.root, valor);
                    break;
                case 2:
                    System.out.println("\t Apresentacao da ABB");
                    abb.show(abb.root);
                    System.out.println();
                    break;
                default:
                    System.out.println("opcao invalida");
            }
        } while (opcao != 0);

        in.close();

    }
}
