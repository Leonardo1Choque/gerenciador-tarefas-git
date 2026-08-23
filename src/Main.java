public class Main {

    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        System.out.println("Estado inicial do sistema:");
        gerenciador.listarTarefas();



        gerenciador.removerTarefa("Estudar Git");
        System.out.println("\nEstado final do sistema:");
        gerenciador.listarTarefas();
    }
}
