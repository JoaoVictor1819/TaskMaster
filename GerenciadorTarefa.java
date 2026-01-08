package TaskMaster;

import java.util.ArrayList;
import java.util.Scanner;


public class GerenciadorTarefa {
    public static void main(String[] args) {
        ArrayList<tarefa> lista = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("=== Bem-vindo ao TaskMaster ===");

        do {
            System.out.println("\n1. Adicionar Tarefa");
            System.out.println("2. Listar Tarefa");
            System.out.println("3. Concluir Tarefa");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer do teclado

            switch (opcao) {
                case 1:
                    System.out.print("Descrição da TaskMaster.tarefa: ");
                    String desc = scanner.nextLine();
                    lista.add(new tarefa(desc));
                    System.out.println("Tarefa adicionada!");
                case 2:
                    System.out.println("\n--- Suas Tarefa ---");
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println(i + " - " + lista.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Índece da TaskMaster.tarefa para concluir: ");
                    int index = scanner.nextInt();
                    if (index >= 0 && index < lista.size()) {
                        lista.get(index).marcarComoConcluida();
                        System.out.println("Tarefa concluida!");
                    }else {
                        System.out.println("Indece invalido.");
                    }
                    break;
                case 4:
                    System.out.println("Saindo... Bons estudos");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        scanner.close();
    }
}