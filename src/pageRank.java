import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class pageRank {

    // Constante para o fator de amortecimento (d)
    private static final double FATOR_AMORTECIMENTO = 0.85;

    // Constante para o número máximo de iterações do algoritmo
    private static final int NUMERO_MAXIMO_ITERACOES = 100;

    // Constante para a tolerância de convergência
    private static final double TOLERANCIA_CONVERGENCIA = 0.0001;

    // Mapa para representar o grafo. A chave é o nome da página e o valor é uma lista de páginas que ela aponta.
    private Map<String, List<String>> grafo = new HashMap<>();

    // Mapa para armazenar o PageRank de cada página.
    private Map<String, Double> pageRankValor = new HashMap<>();

    // Mapa para armazenar o número de links de saída de cada página.
    private Map<String, Integer> linksSaida = new HashMap<>();

    // Método para adicionar uma aresta (link) ao grafo
    public void adicionarLink(String origem, String destino) {
        // Adiciona a página de origem e destino, se ainda não existirem
        grafo.putIfAbsent(origem, new ArrayList<>());
        grafo.putIfAbsent(destino, new ArrayList<>());

        // Adiciona o link
        grafo.get(origem).add(destino);

        // Atualiza a contagem de links de saída da origem
        linksSaida.put(origem, linksSaida.getOrDefault(origem, 0) + 1);

        // Garante que a página destino também existe no mapa de links de saída
        linksSaida.putIfAbsent(destino, 0);
    }

    // Método para resetar todos os dados
    public void reset() {
        grafo.clear();
        pageRankValor.clear();
        linksSaida.clear();
    }

    // Método para verificar convergência
    private boolean convergiu(Map<String, Double> novoPageRank, Map<String, Double> pageRankAtual) {
        for (String pagina : grafo.keySet()) {
            double diferenca = Math.abs(novoPageRank.get(pagina) - pageRankAtual.get(pagina));
            if (diferenca > TOLERANCIA_CONVERGENCIA) {
                return false;
            }
        }
        return true;
    }

    // Método principal para calcular o PageRank com early stop
    public void calcularPageRank() {
        int totalPaginas = grafo.keySet().size();
        double pageRankInicial = 1.0 / totalPaginas;

        // Inicializa o PageRank de todas as páginas e garante que todas existem no mapa de links
        for (String pagina : grafo.keySet()) {
            linksSaida.putIfAbsent(pagina, 0);
            pageRankValor.put(pagina, pageRankInicial);
        }

        // Imprime o estado inicial
        System.out.println("--- Início do Cálculo (Iteração 0) ---");
        exibirResultados();

        // Loop principal
        for (int iteracao = 0; iteracao < NUMERO_MAXIMO_ITERACOES; iteracao++) {
            Map<String, Double> novoPageRank = new HashMap<>();
            double somaRankPaginasSemLinks = 0.0;

            // Calcula a soma do PageRank de todas as páginas sem links de saída (dangling nodes)
            for (String pagina : grafo.keySet()) {
                if (linksSaida.get(pagina) == 0) {
                    somaRankPaginasSemLinks += pageRankValor.get(pagina);
                }
            }

            // Calcula o novo PageRank para cada página
            for (String paginaAtual : grafo.keySet()) {
                double rankContribuicao = 0.0;

                // Encontra todas as páginas que linkam para a página atual
                for (String paginaOrigem : grafo.keySet()) {
                    if (grafo.get(paginaOrigem).contains(paginaAtual)) {
                        double rankOrigem = pageRankValor.get(paginaOrigem);
                        int numLinksSaida = linksSaida.get(paginaOrigem);

                        if (numLinksSaida > 0) {
                            rankContribuicao += rankOrigem / numLinksSaida;
                        }
                    }
                }

                // Adiciona a contribuição das páginas sem links (distribuída igualmente)
                rankContribuicao += somaRankPaginasSemLinks / totalPaginas;

                // Aplica a fórmula do PageRank
                double novoValor = (1.0 - FATOR_AMORTECIMENTO) / totalPaginas
                        + FATOR_AMORTECIMENTO * rankContribuicao;
                novoPageRank.put(paginaAtual, novoValor);
            }

            // 1. Verifica convergência ANTES de atualizar os valores.
            if (convergiu(novoPageRank, pageRankValor)) {
                pageRankValor = novoPageRank; // Apenas atualiza e imprime os resultados finais
                System.out.println("\n✅ Convergência atingida na iteração " + (iteracao + 1));
                exibirResultados(); // Imprime o resultado final da iteração que convergiu
                return; // Encerra o método, pois o cálculo está completo
            }

            // 2. Se não convergiu, atualiza os valores e imprime o progresso.
            pageRankValor = novoPageRank;
            System.out.println("\n--- Iteração " + (iteracao + 1) + " ---");
            exibirResultados();

            // Mensagem para o caso de atingir o número máximo de iterações
            if (iteracao == NUMERO_MAXIMO_ITERACOES - 1) {
                System.out.println("\n⚠️  Número máximo de iterações atingido");
            }
        }
    }

    // Método para exibir o PageRank calculado
    public void exibirResultados() {
        System.out.println("--- Resultados do PageRank ---");
        for (Map.Entry<String, Double> entry : pageRankValor.entrySet()) {
            System.out.printf("Página %s: %.6f\n", entry.getKey(), entry.getValue());
        }
    }
}