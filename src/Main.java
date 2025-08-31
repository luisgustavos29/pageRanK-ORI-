public class Main {
    public static void main(String[] args) {
        pageRank pr = new pageRank();

        // --- EXERCÍCIO DE EXECUÇÃO 1: Grafo Cíclico ---
        System.out.println("Exemplo de Execução 1: Grafo cíclico");
        pr.adicionarLink("A", "B");
        pr.adicionarLink("B", "C");
        pr.adicionarLink("C", "A");
        pr.calcularPageRank();
        // REMOVA: pr.exibirResultados();

        System.out.println("\n---");

        // --- EXERCÍCIO DE EXECUÇÃO 2: Grafo Mais Complexo ---
        System.out.println("Exemplo de Execução 2: Grafo com links bidirecionais e mais páginas");
        pr.reset(); // Usa o método reset() para limpar a instância
        pr.adicionarLink("Pagina1", "Pagina2");
        pr.adicionarLink("Pagina1", "Pagina3");
        pr.adicionarLink("Pagina2", "Pagina1");
        pr.adicionarLink("Pagina2", "Pagina3");
        pr.adicionarLink("Pagina3", "Pagina1");
        pr.adicionarLink("Pagina3", "Pagina4");
        pr.adicionarLink("Pagina4", "Pagina1");
        pr.calcularPageRank();
        // REMOVA: pr.exibirResultados();
    }
}