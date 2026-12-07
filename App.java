import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // Lista polimórfica armazenando objetos do tipo ItemEmprestado
        ArrayList<ItemEmprestado> listaEmprestimos = new ArrayList<>();

        // 1. CREATE: Cadastrar pelo menos 2 equipamentos
        System.out.println("=== 1. CADASTRANDO EQUIPAMENTOS ===");
        EquipamentoEmprestado eq1 = new EquipamentoEmprestado(101, "Notebook Dell", "Emprestado", "Sala 04");
        EquipamentoEmprestado eq2 = new EquipamentoEmprestado(102, "Projetor Epson", "Emprestado", "Auditório");
        EquipamentoEmprestado eq3 = new EquipamentoEmprestado(103, "Cabo HDMI 5m", "Emprestado", "Laboratório 01");

        listaEmprestimos.add(eq1);
        listaEmprestimos.add(eq2);
        listaEmprestimos.add(eq3);
        System.out.println("Equipamentos cadastrados com sucesso!\n");

        // 2. READ: Listar os equipamentos cadastrados
        System.out.println("=== 2. LISTAGEM INICIAL ===");
        listarItens(listaEmprestimos);

        // 3. UPDATE: Alterar o status de um item e renovar outro
        System.out.println("\n=== 3. ATUALIZANDO E RENOVANDO ===");
        // Alterando status diretamente (ex: eq2 foi devolvido)
        eq2.setStatus("Devolvido");
        System.out.println("Status do item " + eq2.getCodigo() + " alterado para Devolvido.");

        // Marcando pelo menos 1 item como renovado (usando o método da interface)
        eq1.renovarEmprestimo();
        System.out.println("Empréstimo do item " + eq1.getCodigo() + " renovado.");

        System.out.println("\n=== LISTAGEM APÓS ATUALIZAÇÕES ===");
        listarItens(listaEmprestimos);

        // 4. DELETE: Remover um equipamento da lista
        System.out.println("\n=== 4. REMOVENDO UM EQUIPAMENTO ===");
        listaEmprestimos.remove(eq3);
        System.out.println("Item " + eq3.getCodigo() + " (" + eq3.getNome() + ") removido da lista.");

        System.out.println("\n=== LISTAGEM FINAL ===");
        listarItens(listaEmprestimos);
    }

    // Método auxiliar para percorrer e imprimir a lista
    public static void listarItens(ArrayList<ItemEmprestado> lista) {
        for (ItemEmprestado item : lista) {
            System.out.println(item.toString());
        }
    }
}
