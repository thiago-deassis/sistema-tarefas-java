import java.util.ArrayList;
import java.util.Scanner;


public class PrincipalTarefa {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        int opcao;


        do {
            mostrarMenu();
            opcao = s.nextInt();
            s.nextLine();

            if (opcao == 1) {
                System.out.println("Digite o título da tarefa");
                String titulo = s.nextLine();
                gerenciador.cadastrarTarefa(titulo);
            }
            if (opcao == 2) {
               gerenciador.listarTarefas();
            }

            if (opcao == 3) {
                System.out.println("Digite o número da tarefa que deseja concluir");
                int numero = s.nextInt();
                s.nextLine();
                gerenciador.concluirTarefa(numero);
            }
            if (opcao == 4) {
               System.out.println("Digite o número da tarefa a ser excluída");
               int numero = s.nextInt();
               s.nextLine();
               gerenciador.excluirTarefa(numero);
            }
            if (opcao == 5) {
                System.out.println("Digite o número da tarefa a ser editada");
                int numero = s.nextInt();
                s.nextLine();
                System.out.println("Digite o novo título da tarefa");
                String novoTitulo = s.nextLine();
                gerenciador.editarTarefa(numero, novoTitulo);
            }
        }
            while (opcao != 6) ;
            System.out.println("Saindo...");

            s.close();

    }
    public static void mostrarMenu() {
        System.out.println("==MENU==");
        System.out.println("1 - Cadastrar tarefa");
        System.out.println("2 - Listar tarefa");
        System.out.println("3 - Marcar tarefa como concluída");
        System.out.println("4 - Excluir tarefa");
        System.out.println("5 - Sair");
        System.out.println("Escolha: ");
    }


    public static void listarTarefas(ArrayList<Tarefa>tarefas) {
        if (tarefas.isEmpty()) {
            System.out.println("A lista está vazia");
        } else {
            System.out.println("==LISTA DE TAREFAS==");
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + " - " + tarefas.get(i));
            }
        }
    }
    public static void cadastrarTarefa(ArrayList<Tarefa>tarefas, Scanner s) {
        System.out.println("Digite o título da tarefa: ");
        String titulo = s.nextLine();
        tarefas.add(new Tarefa(titulo));
    }
    public static void concluirTarefa(ArrayList<Tarefa>tarefas, Scanner s) {
        if (tarefas.isEmpty()) {
            System.out.println("Não há tarefas para concluir!");
        } else {
            System.out.println("Digite o número da tarefa que deseja concluir: ");
            int numero = s.nextInt();
            s.nextLine();

            if (numero > 0 && numero <= tarefas.size()) {
                tarefas.get(numero - 1).marcarComoConcluida();
                System.out.println("Tarefa concluída com sucesso.");
            } else {
                System.out.println("Número inválido");
            }
        }

    }
    public static void excluirTarefa(ArrayList<Tarefa>tarefas, Scanner s) {
            if (tarefas.isEmpty()) {
                System.out.println("Não existem tarefas para excluir");
            } else {
                for (int i = 0; i < tarefas.size(); i++) {
                    System.out.println((i + 1) + " - " + tarefas.get(i));
                }
                System.out.println("Digite o número da tarefa que deseja excluir");
                int numero = s.nextInt();
                s.nextLine();
                if (numero > 0 && numero <= tarefas.size()) {
                    tarefas.remove(numero - 1);
                } else {
                    System.out.println("Número inválido");
                }

            }
        }
    }


