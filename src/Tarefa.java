public class Tarefa {
    String titulo;
    boolean concluida;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        this.concluida = false;
    }
    public void marcarComoConcluida() {
        this.concluida = true;
    }

    @Override
    public String toString() {
        if (concluida) {
            return titulo + " [Concluída]";
        } else {
            return titulo + " [Pendente]";
        }
    }
}
