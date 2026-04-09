import java.util.ArrayList;
import java.util.Scanner;
import model.Carro;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Carro> lista = new ArrayList<>();

        int op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar carro");
            System.out.println("2 - Listar carros");
            System.out.println("3 - Aplicar desconto");
            System.out.println("0 - Sair");

            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Modelo: ");
                String modelo = sc.nextLine();

                System.out.print("Cor: ");
                String cor = sc.nextLine();

                System.out.print("Ano: ");
                int ano = sc.nextInt();

                System.out.print("Preço: ");
                double preco = sc.nextDouble();

                Carro c = new Carro(modelo, cor, ano, preco);
                lista.add(c);

                System.out.println("Cadastrado!");
            }

            if (op == 2) {
                for (int i = 0; i < lista.size(); i++) {
                    System.out.println("\nCarro " + (i + 1));
                    System.out.println(lista.get(i));
                }
            }

            if (op == 3) {
                System.out.print("Escolha o carro: ");
                int i = sc.nextInt() - 1;

                System.out.print("Valor do desconto: ");
                double valor = sc.nextDouble();

                lista.get(i).aplicarDesconto(valor);

                System.out.println("Desconto aplicado!");
            }

        } while (op != 0);

        sc.close();
    }
}