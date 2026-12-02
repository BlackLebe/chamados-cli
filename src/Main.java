import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int opcao = 1;

        while (opcao != 0) {
            System.out.println("=== Biblioteca Maranata ===");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> System.out.println("Em breve: Cadastrar Livros");
                case 2 -> System.out.println("Em breve: listar livros");
                case 0 -> System.out.println("Até logo");
                default -> System.out.println("Opção Inválida");
            }
        }
    }
}
