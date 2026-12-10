# Simulador de Alocação de Memória

Simulador em Java que implementa, executa e compara os algoritmos de alocação contígua de memória **First Fit**, **Next Fit**, **Best Fit** e **Worst Fit** num ambiente com chegada e saída dinâmica de processos.

- Java 8 ou superior, sem bibliotecas externas.
- Código no pacote `org.example`, em `src/main/java/org/example` (estrutura padrão do Maven; também dá para abrir direto no IntelliJ e rodar a classe `Main`).

## Como compilar e executar

Na raiz do projeto:

```bash
javac -encoding UTF-8 -d bin src/main/java/org/example/*.java
java -cp bin org.example.Main
```

Para rodar direto a comparação completa, sem menu:

```bash
java -cp bin org.example.Main --comparar
```

A comparação imprime as tabelas no console e grava `resumo.csv` e `execucoes.csv` na pasta onde o programa foi executado.

> No Windows, ao redirecionar a saída para um arquivo, use `java -Dstdout.encoding=UTF-8 -cp bin org.example.Main --comparar > saida_comparacao.txt` para que os acentos fiquem em UTF-8.

### Menu

| Opção | Descrição |
|---|---|
| 1 | Compara os quatro algoritmos (100 execuções de cada) e salva os CSVs |
| 2 | Acompanha uma simulação segundo a segundo: você escolhe o algoritmo e o número da execução; a cada segundo aparecem os eventos (alocações, descartes e remoções), a ocupação, a quantidade de blocos livres, o maior bloco livre e o mapa da memória, por exemplo `\|P1 0-22\|livre 22-1000\|` |
| 3 | Altera as configurações (tamanho da memória, faixa de tamanho dos processos, duração, processos por segundo, remoções por segundo, número de execuções, semente base e pausa do modo passo a passo), ou restaura os valores padrão |
| 0 | Sai |

Como a semente depende só do número da execução, a execução *n* vista no modo passo a passo é exatamente a mesma que aparece na linha *n* de `execucoes.csv`.

## Estrutura das classes

| Classe | Responsabilidade |
|---|---|
| `Processo` | ID único e tamanho do processo |
| `GeradorDeProcessos` | Cria processos com ID incremental e tamanho aleatório entre o mínimo e o máximo configurados |
| `Bloco` | Nó da lista encadeada: início, tamanho, processo (ou livre), anterior e próximo |
| `Memoria` | Lista duplamente encadeada própria de blocos. Aloca (dividindo o bloco quando sobra espaço), desaloca (unindo blocos livres vizinhos) e calcula as medidas de ocupação e fragmentação, além de desenhar o mapa |
| `AlgoritmoDeAlocacao` | Classe base abstrata. Conta as tentativas e os blocos examinados e define o fluxo comum de alocação (buscar, alocar, avisar a subclasse) |
| `FirstFit`, `NextFit`, `BestFit`, `WorstFit` | Cada uma implementa só a sua estratégia de busca (`buscarBloco`) |
| `TipoDeAlgoritmo` | Enum com o nome de cada algoritmo e uma fábrica que cria uma instância nova |
| `Simulacao` | Executa uma simulação de um algoritmo com uma semente, segundo a segundo |
| `ComparacaoDeAlgoritmos` | Roda as N execuções de cada algoritmo e devolve os resumos |
| `ResultadoDaExecucao` | Acumula as métricas de uma execução |
| `RegistroDeDescartes` | Guarda o estado da memória nos momentos de descarte (memória livre total e maior bloco livre), para medir a fragmentação externa |
| `Metrica` | Enum com as 7 métricas: título, como extrair o valor de um resultado e se "maior é melhor". As tabelas, o CSV e o destaque dos vencedores percorrem esse enum, sem repetir código |
| `ResumoDoAlgoritmo` | Média e desvio padrão de cada métrica nas execuções de um algoritmo |
| `Relatorio` | Imprime as tabelas (médias, desvios, vencedores e fragmentação) e grava os CSVs |
| `Configuracao` | Parâmetros da simulação, com os valores padrão em constantes fáceis de alterar |
| `AcompanhamentoDaSimulacao` | Modo passo a passo da opção 2 |
| `MenuDeConfiguracoes` | Tela da opção 3 |
| `Teclado` | Leitura segura de inteiros, que repete a pergunta quando a entrada é inválida |
| `Formatacao` | Formatação numérica em português (vírgula decimal) e alinhamento das tabelas |
| `Main` | Ponto de entrada, menu principal e argumento `--comparar` |

## Regras da simulação

- Memória de **1.000 unidades**, começando com um único bloco livre `0-1000`.
- Cada simulação dura **100 segundos**. Em cada segundo:
  1. **dois** processos novos são gerados (tamanho aleatório de 10 a 50) e submetidos ao algoritmo; quem não encontra bloco livre contíguo suficiente é **descartado**;
  2. sorteia-se **1 ou 2** remoções; essa quantidade é limitada pelo número de processos na memória, e os processos removidos são sorteados entre os que estão alocados;
  3. coleta-se uma amostra do estado da memória (ocupação, blocos livres e maior bloco livre).
- Cada algoritmo roda **100 vezes**, sempre começando com a memória vazia.
- **Comparação justa:** a execução *n* (de 1 a 100) usa a semente `42 + n` (de 43 a 142) no gerador de processos de **todos** os algoritmos, então os quatro recebem exatamente a mesma sequência de processos. As remoções usam um `Random` **separado**, com semente `42 + n + 1.000.003`, para que a quantidade de sorteios de remoção não altere a sequência de processos.

## Como cada métrica é calculada

Todas as métricas são calculadas por execução. Depois, `ResumoDoAlgoritmo` calcula a média e o desvio padrão **amostral** (divisor *n − 1*) das 100 execuções.

| Métrica | Cálculo em uma execução |
|---|---|
| Processos alocados | Número de processos que conseguiram um bloco |
| Processos descartados | Número de processos sem bloco contíguo suficiente |
| Taxa de sucesso (%) | `100 × alocados / (alocados + descartados)` |
| Ocupação média da memória (%) | Média das 100 amostras de `100 × memória ocupada / 1000` |
| Blocos livres (média) | Média das 100 amostras da quantidade de blocos livres |
| Maior bloco livre (média) | Média das 100 amostras do tamanho do maior bloco livre |
| Blocos examinados por tentativa | `total de nós visitados nas buscas / número de tentativas de alocação` |

A comparação também mostra uma tabela de **fragmentação externa nos descartes**. Em cada descarte são registrados o tamanho do processo, a memória livre total e o maior bloco livre. A tabela mostra as médias e o percentual de descartes em que a memória livre total seria suficiente para o processo, ou seja, havia espaço, mas não contíguo.

## Decisões de implementação

- **Lista encadeada própria.** `Bloco` tem `anterior` e `proximo`; não se usa `LinkedList`. Os métodos que mexem nos ponteiros têm visibilidade de pacote, então só `Memoria` altera a estrutura. O primeiro bloco nunca é trocado: a divisão mantém o bloco original na frente, e a união sempre absorve o bloco da direita.
- **Divisão e união.** Ao alocar num bloco maior que o processo, o bloco fica com o tamanho exato do processo e a sobra vira um novo bloco livre logo depois dele. Ao desalocar, o bloco é unido primeiro ao vizinho da direita e depois ao da esquerda, se estiverem livres. Com isso, nunca existem dois blocos livres vizinhos.
- **Next Fit.** Guarda o **endereço** onde a última alocação terminou, e não o nó, porque o nó pode desaparecer numa união. Na busca seguinte, começa no bloco que contém esse endereço (se o endereço for o fim da memória, começa do primeiro bloco) e dá a volta na lista até chegar de novo ao ponto de partida.
- **Empates.** Best Fit e Worst Fit só trocam de candidato quando o novo bloco é estritamente menor (ou maior), então ficam com o primeiro bloco encontrado.
- **Blocos examinados.** Todo nó visitado durante a busca, livre ou ocupado, passa por `examinarSeComporta` na classe base e é contado. Best Fit e Worst Fit percorrem sempre a lista inteira (definição clássica, sem parada antecipada). Localizar o bloco de partida do Next Fit a partir do endereço guardado **não** é contado, porque esse passo só existe por guardarmos um endereço em vez de um ponteiro; numa implementação com ponteiro ele não existiria.
- **Amostragem.** O estado da memória é medido uma vez por segundo, ao fim do segundo (depois das alocações e das remoções), e dá 100 amostras por execução.
- **CSV.** Separador `;`, vírgula decimal e codificação UTF-8 com BOM, para abrir direto no Excel em português.
- **Compatibilidade.** Não se usa nada posterior ao Java 8. O código também foi compilado com `javac --release 8`.
