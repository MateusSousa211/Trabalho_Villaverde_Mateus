//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArvoreBinaria arvore = new ArvoreBinaria();

        int opcao;

        do {

            System.out.println("\nMENU");
            System.out.println("1. Inserir valor");
            System.out.println("2. Buscar valor");
            System.out.println("3. Mostrar Pré-ordem");
            System.out.println("4. Mostrar In-ordem");
            System.out.println("5. Mostrar Pós-ordem");
            System.out.println("6. Mostrar BFS");
            System.out.println("7. Mostrar DFS");
            System.out.println("8. Mostrar altura");
            System.out.println("9. Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Digite o valor: ");
                    int valor = sc.nextInt();

                    arvore.inserirValor(valor);

                    break;

                case 2:

                    System.out.print("Valor a buscar: ");
                    int busca = sc.nextInt();

                    if (arvore.buscar(arvore.raiz, busca))
                        System.out.println("Valor encontrado!");
                    else
                        System.out.println("Valor não encontrado!");

                    break;

                case 3:

                    arvore.preOrdem(arvore.raiz);

                    break;

                case 4:

                    arvore.inOrdem(arvore.raiz);

                    break;

                case 5:

                    arvore.posOrdem(arvore.raiz);

                    break;

                case 6:

                    arvore.bfs();

                    break;

                case 7:

                    arvore.dfs();

                    break;

                case 8:

                    System.out.println("Altura: " + arvore.altura());

                    break;
            }

        } while (opcao != 9);

        sc.close();
    }
}