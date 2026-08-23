import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    private final List<String> tarefas = new ArrayList<>();

    public GerenciadorTarefas() {
        tarefas.add("Estudar Git");
        tarefas.add("Fazer exercício de branches");
    }

    public void listarTarefas() {
        System.out.println("=== TAREFAS ===");

        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, tarefas.get(i));
        }
    }


    public boolean removerTarefa(String tarefa){
	return tarefas.remove(tarefa);
   }

}
