import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LogicaDeProgramacao {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<String> listaProduto = new ArrayList<>();
        List<Double> listaPreco = new ArrayList<>();

        int sessao;
        int cadastro;
        do {
            System.out.println("-----------------------------");
            System.out.println("Cadastrar Produto Digite 1.");
            System.out.println("Listar Produtos Digite 2.");
            System.out.println("Para Sair Digite 3.");
            System.out.println("-----------------------------");
            sessao = scanner.nextInt();

            if (sessao == 1) {
                do {
                    String teclaEnter = scanner.nextLine();//consome o espaco apos apertar enter, quando seleciona a opcao 1
                    System.out.println("Qual o Nome do Produto que Deseja Cadastrar: ");
                    String nomeProduto = scanner.nextLine();
                    listaProduto.add(nomeProduto);

                    System.out.println("Qual o Preco do Produto: "
                            + nomeProduto);

                    double valorPreco = scanner.nextDouble();
                    listaPreco.add(valorPreco);

                    System.out.println("Deseja Continuar Cadastrando? Digite: 1(sim), 2(nao).");
                    cadastro = scanner.nextInt();
                }while (cadastro != 2);


            } else if (sessao == 2) {
                System.out.println("Estas sao as Listas dos Produtos Cadastrados.");
                System.out.println(" ");

                for (int posicao = 0; posicao < listaProduto.size(); posicao++) {
                    System.out.println(listaProduto.get(posicao)
                            + ". Preco de $" + listaPreco.get(posicao));
                }

            } else if (sessao == 3) {
                System.out.println("Saindo da Sessao.");
            } else {
                System.out.println("Opcao Invalida.");
            }

        }while (sessao != 3);
    }
}