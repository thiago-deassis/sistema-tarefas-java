import java.util.ArrayList;
import java.util.Scanner;
public class PrincipalTarefa {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Tarefa> tarefas = new ArrayList<>();
        int opcao;

        do {
            System.out.println("==MENU==");
            System.out.println("1 - Cadastrar tarefa");
            System.out.println("2 - Listar tarefa");
            System.out.println("3 - Marcar tarefa como concluída");
            System.out.println("4 - Sair");
            System.out.println("Escolha: ");
            opcao = s.nextInt();
            s.nextLine();

            if (opcao == 1) {
                System.out.println("Digite o título da tarefa: ");
                String titulo = s.nextLine();
                tarefas.add(new Tarefa(titulo));
            }
            if (opcao == 2) {
                System.out.println("==LISTA DE TAREFAS==");
                for (int i = 0; i<tarefas.size();i++) {
                    System.out.println((i + 1) + " - " + tarefas.get(i));
                }
            }
            if (opcao == 3) {
                if (tarefas.isEmpty()) {
                    System.out.println("Não há tarefas para concluir!");
                }
                else {
                    System.out.println("Digite o número da tarefa que deseja concluir: ");
                    int numero = s.nextInt();
                    s.nextLine();

                    if (numero > 0 && numero <= tarefas.size()) {
                        tarefas.get(numero - 1).MarcarComoConcluida();
                        System.out.println("Tarefa concluída com sucesso.");
                    }
                    else {
                        System.out.println("Número inválido");
                    }
                }

            }

        }
        while(opcao !=4);
            System.out.println("Saindo...");








        s.close();
    }
}
