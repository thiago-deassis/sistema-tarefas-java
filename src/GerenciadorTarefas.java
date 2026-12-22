import java.util.ArrayList;


public class GerenciadorTarefas {
    private ArrayList<Tarefa> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();

    }

    public void cadastrarTarefa(String titulo) {
        tarefas.add(new Tarefa(titulo));
    }

    public void concluirTarefa(int numero) {
        if (tarefas.isEmpty()) {
            System.out.println("Não há tarefas para concluir");
        } else if (numero > 0 && numero <= tarefas.size()) {
            tarefas.get(numero -1).marcarComoConcluida();
        } else {
            System.out.println("Número inválido");
        }
    }

    public void excluirTarefa(int numero) {
        if (tarefas.isEmpty()) {
            System.out.println("Não existem tarefas para excluir");
        } else {
            for (int i =0; i<tarefas.size(); i++) {
                System.out.println((i+1) + " - " + tarefas.get(i));
            }
            if (numero > 0 && numero <= tarefas.size()) {
                tarefas.remove(numero -1);
                System.out.println("Tarefa excluída");
            } else {
                System.out.println("Número inválido");
            }
        }
    }

    public void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("A lista de tarefas está vazia");
        } else {
            for (int i =0; i< tarefas.size(); i++) {
                System.out.println((i+1) + " - " + tarefas.get(i));
            }
        }
    }

    public void editarTarefa(int numero, String novoTitulo) {
        if (tarefas.isEmpty()) {
            System.out.println("Não existem tarefas para editar");
        }
        else {
            for (int i =0; i< tarefas.size(); i++) {
                System.out.println((i+1) + " - " + tarefas.get(i));
            }
            if (numero > 0 && numero <= tarefas.size()) {
                tarefas.get(numero-1).setTitulo(novoTitulo);
                System.out.println("Tarefa renomeada");
            } else {
                System.out.println("Número inválido");
            }
        }
    }
}
