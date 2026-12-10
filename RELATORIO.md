# Relatório: comparação de algoritmos de alocação de memória

## 1. Implementação do simulador

O simulador foi escrito em Java, compatível com Java 8 ou superior, sem bibliotecas externas. A memória tem 1.000 unidades e é representada por uma **lista duplamente encadeada própria** de blocos (`Bloco`). Cada nó guarda o início, o tamanho, o processo que o ocupa (ou nenhum, se estiver livre) e as referências ao bloco anterior e ao próximo. A memória começa com um único bloco livre `0-1000`.

- **Alocação:** quando o algoritmo escolhe um bloco maior que o processo, o bloco é dividido. A parte da frente recebe o processo e a sobra vira um novo bloco livre, inserido logo depois.
- **Desalocação:** o bloco do processo é liberado e unido aos vizinhos que estiverem livres. Por isso nunca há dois blocos livres adjacentes.
- **Algoritmos:** os quatro herdam de `AlgoritmoDeAlocacao`, que concentra o fluxo comum (buscar, alocar, contabilizar) e conta cada nó visitado na busca. Cada subclasse implementa só a sua estratégia.
- **Simulação:** cada execução dura 100 segundos. A cada segundo chegam 2 processos de 10 a 50 unidades; depois saem 1 ou 2 processos sorteados entre os que estão na memória. Processos que não encontram espaço contíguo são descartados.
- **Experimento:** cada algoritmo foi executado 100 vezes. A execução *n* usa a semente `42 + n` para gerar os processos, a mesma nos quatro algoritmos. As remoções usam um gerador aleatório separado. Assim, as diferenças observadas vêm do algoritmo, e não de sorte na sequência de processos.

A estrutura foi conferida por um teste automatizado temporário, com 3.200 simulações em quatro cenários diferentes e cerca de 1,27 milhão de verificações. Após cada operação, o teste conferiu que os blocos somam exatamente o tamanho da memória, são contíguos, têm os ponteiros corretos e não deixam dois blocos livres vizinhos. Também conferiu que cada algoritmo escolheu o bloco previsto pela sua estratégia e que, em todos os 432 mil descartes, realmente não havia bloco livre que servisse.

## 2. Os algoritmos

| Algoritmo | Estratégia | Custo da busca |
|---|---|---|
| **First Fit** | Percorre a lista desde o início e usa o **primeiro** bloco livre que comporta o processo | Para no primeiro bloco que serve |
| **Next Fit** | Igual ao First Fit, mas **retoma a busca de onde parou** na alocação anterior, dando a volta na lista se preciso | Para no primeiro bloco que serve a partir da posição atual |
| **Best Fit** | Percorre a lista inteira e usa o **menor** bloco livre que comporta o processo | Sempre a lista inteira |
| **Worst Fit** | Percorre a lista inteira e usa o **maior** bloco livre | Sempre a lista inteira |

Em empates, Best Fit e Worst Fit ficam com o primeiro bloco encontrado.

## 3. Resultados

Execução do `java -cp bin org.example.Main --comparar` (saída completa em `saida_comparacao.txt` e dados brutos em `execucoes.csv`), com 100 execuções por algoritmo, sementes de 43 a 142.

### 3.1 Médias

| Métrica | First Fit | Next Fit | Best Fit | Worst Fit |
|---|---:|---:|---:|---:|
| Processos alocados | 179,28 | 179,21 | **180,33** | 177,23 |
| Processos descartados | 20,72 | 20,79 | **19,67** | 22,77 |
| Taxa de sucesso (%) | 89,64 | 89,61 | **90,17** | 88,62 |
| Ocupação média da memória (%) | 59,27 | 58,53 | **60,52** | 55,33 |
| Blocos livres (média) | 9,93 | 10,28 | **9,78** | 10,26 |
| Maior bloco livre (média) | 276,33 | 187,81 | **278,08** | 168,05 |
| Blocos examinados por tentativa | 19,15 | **9,06** | 30,76 | 29,85 |

### 3.2 Desvios padrão (amostrais)

| Métrica | First Fit | Next Fit | Best Fit | Worst Fit |
|---|---:|---:|---:|---:|
| Processos alocados | 4,85 | 4,66 | 4,73 | 4,44 |
| Processos descartados | 4,85 | 4,66 | 4,73 | 4,44 |
| Taxa de sucesso (%) | 2,43 | 2,33 | 2,37 | 2,22 |
| Ocupação média da memória (%) | 3,77 | 3,48 | 3,90 | 3,30 |
| Blocos livres (média) | 0,78 | 0,86 | 0,76 | 0,73 |
| Maior bloco livre (média) | 38,82 | 25,28 | 39,06 | 18,50 |
| Blocos examinados por tentativa | 1,51 | 1,35 | 1,90 | 1,77 |

Os desvios de "alocados" e "descartados" são iguais porque cada execução submete exatamente 200 processos, então um é o complemento do outro.

### 3.3 Vencedor de cada métrica

| Métrica | Melhor |
|---|---|
| Processos alocados | Best Fit (180,33) |
| Processos descartados | Best Fit (19,67) |
| Taxa de sucesso | Best Fit (90,17%) |
| Ocupação média | Best Fit (60,52%) |
| Blocos livres | Best Fit (9,78) |
| Maior bloco livre | Best Fit (278,08) |
| Blocos examinados por tentativa | Next Fit (9,06) |

### 3.4 Comparação pareada (mesma semente)

Como as quatro versões recebem a mesma sequência de processos em cada execução, é possível comparar os algoritmos execução por execução. A tabela mostra quantas vezes, nas 100 execuções, o algoritmo da linha alocou mais processos que o da coluna, quantas vezes alocou menos e quantas empatou (vitórias / derrotas / empates):

| | Next Fit | Best Fit | Worst Fit |
|---|---|---|---|
| **First Fit** | 43 / 34 / 23 | 23 / 64 / 13 | 81 / 8 / 11 |
| **Next Fit** | | 18 / 65 / 17 | 77 / 8 / 15 |
| **Best Fit** | | | 89 / 7 / 4 |

## 4. Análise comparativa

**O regime da simulação.** Chegam 2 processos por segundo e saem 1,5 em média, cada um com cerca de 30 unidades, então a memória cresce em média uns 15 unidades por segundo. Ela só se aproxima da saturação na parte final dos 100 segundos, o que explica a ocupação média em torno de 55% a 60% (a média inclui a fase inicial, quase vazia) e uma taxa de sucesso alta (~90%) para todos. Como os descartes se concentram nessa fase de memória cheia, é nela que a qualidade do algoritmo aparece.

**Best Fit foi o melhor em quase tudo.** Ao escolher o menor bloco que serve, ele usa as "sobras" pequenas para processos pequenos e **preserva os blocos grandes** para os processos grandes. Isso aparece direto na métrica de maior bloco livre: 278 unidades em média, o maior valor. Com blocos grandes disponíveis, ele descarta menos (19,67) e mantém a memória mais ocupada (60,52%). A diferença para o First Fit é pequena em média (cerca de 1 processo, abaixo do desvio padrão de ~4,8), mas é **consistente**: na comparação pareada, o Best Fit aloca mais que o First Fit em 64 das 100 execuções e menos em apenas 23. O custo é a busca: como precisa olhar a lista inteira, examina 30,76 blocos por tentativa, o maior valor.

**First Fit ficou muito perto do Best Fit.** O First Fit sempre começa a busca pelo início da memória, então os buracos pequenos se acumulam nos endereços baixos e a parte final da memória continua com um grande bloco contíguo (maior bloco livre de 276, quase igual ao do Best Fit). O efeito prático é parecido com o do Best Fit, com uma busca 38% mais curta (19,15 blocos), já que ele para no primeiro bloco que serve.

**Next Fit é o mais rápido, mas espalha a fragmentação.** Ao continuar de onde parou, ele não revisita os buracos do início, por isso examina só 9,06 blocos por tentativa, menos da metade do First Fit. Em compensação, ele "anda" pela memória e vai quebrando também o grande bloco livre do final: o maior bloco livre médio cai para 188 (contra 276 no First Fit) e ele tem mais blocos livres (10,28). Na taxa de sucesso, porém, ficou praticamente empatado com o First Fit (89,61% contra 89,64%; 43 vitórias contra 34 derrotas), sinal de que, com processos pequenos em relação à memória, a perda do bloco grande ainda não chega a pesar muito.

**Worst Fit foi o pior em aproveitamento.** A ideia do Worst Fit é deixar sobras grandes, mas na prática ele **sempre corta o maior bloco disponível** e, por isso, destrói justamente os blocos de que os processos grandes precisariam. O maior bloco livre médio é o menor de todos (168), com desvio baixo (18,5), mostrando que a memória fica sistematicamente sem nenhum bloco realmente grande. Resultado: mais descartes (22,77), menor taxa de sucesso (88,62%) e menor ocupação (55,33%). Ele perde para o Best Fit em 89 das 100 execuções e para o First Fit em 81. Além disso, é quase tão caro quanto o Best Fit (29,85 blocos por tentativa), porque também percorre a lista inteira.

**Blocos examinados.** O custo reflete o tamanho da lista e a regra de parada. Best Fit e Worst Fit examinam todos os nós (livres e ocupados) em todas as tentativas, enquanto First Fit e Next Fit param cedo. A pequena diferença entre Best (30,76) e Worst (29,85) vem do tamanho médio da lista: o Best Fit mantém mais processos na memória e, portanto, mais nós.

## 5. Fragmentação externa

Para medir a fragmentação, cada descarte registrou a memória livre total e o maior bloco livre naquele instante:

| No momento do descarte | First Fit | Next Fit | Best Fit | Worst Fit |
|---|---:|---:|---:|---:|
| Total de descartes (100 execuções) | 2072 | 2079 | 1967 | 2277 |
| Tamanho médio do processo descartado | 41,55 | 41,84 | 41,36 | 42,40 |
| Memória livre total (média) | 167,71 | 184,27 | 141,95 | 247,23 |
| Maior bloco livre (média) | 31,86 | 32,68 | 31,70 | 33,56 |
| Descartes com memória livre total suficiente (%) | 100,00 | 100,00 | 99,95 | 100,00 |

Esta é a evidência mais clara de **fragmentação externa**. Em praticamente **100% dos descartes havia memória livre suficiente** para o processo (só 1 dos 1.967 descartes do Best Fit não tinha). Em média sobravam de 142 a 247 unidades livres, de 3 a 6 vezes o tamanho do processo recusado. O problema é que esse espaço estava dividido em pedaços: o maior bloco livre tinha só ~32 unidades, menor que o processo descartado (~42 unidades). Os processos descartados são justamente os maiores da faixa (média de ~42, contra ~30 dos processos em geral), porque são eles que não cabem nos fragmentos.

Os números também mostram a "qualidade" da fragmentação de cada algoritmo:

- **Worst Fit** descarta com **247 unidades livres** em média: a memória está longe de cheia, mas toda picotada em blocos médios. É o pior caso de fragmentação externa.
- **Next Fit** (184) e **First Fit** (168) ficam no meio.
- **Best Fit** só começa a descartar quando a memória está bem mais cheia (142 unidades livres). Ou seja, ele falha "mais tarde" e por falta real de espaço, o que mostra que fragmenta menos a memória útil.

Uma ressalva: o Best Fit tende a criar sobras muito pequenas (o pedaço que resta depois de um encaixe quase exato), que dificilmente serão usadas. Neste experimento isso não o prejudicou, porque a união de blocos vizinhos na desalocação acaba reabsorvendo essas sobras.

## 6. Vantagens, desvantagens e quando usar

| Algoritmo | Vantagens | Desvantagens | Mais adequado quando |
|---|---|---|---|
| **First Fit** | Simples; busca relativamente curta; preserva um grande bloco no fim da memória; aproveitamento quase igual ao do Best Fit | Acumula fragmentos pequenos no início da memória, que são revisitados em toda busca | Opção geral equilibrada: bom aproveitamento com custo moderado. É o padrão razoável na maioria dos casos |
| **Next Fit** | Busca mais rápida (menos da metade dos blocos do First Fit); distribui as alocações pela memória | Quebra os blocos grandes do fim da memória; mais blocos livres e maior bloco livre bem menor | Quando o tempo de alocação é crítico e os processos são pequenos em relação à memória |
| **Best Fit** | Maior taxa de sucesso e ocupação; preserva blocos grandes; descarta só quando a memória está realmente cheia | Busca mais cara (lista inteira); tende a gerar sobras minúsculas | Quando a memória é escassa e evitar descartes importa mais que o tempo de busca, ou quando os tamanhos variam muito e é preciso guardar espaço para os processos grandes |
| **Worst Fit** | Deixa sobras médias, que podem servir a processos pequenos | Destrói os blocos grandes; pior taxa de sucesso e ocupação; busca tão cara quanto a do Best Fit | Raramente: só quando quase todos os processos têm tamanho parecido e pequeno, de modo que sobras médias sejam sempre úteis |

## 7. Considerações finais

Os resultados confirmam o comportamento descrito na literatura. **Best Fit** teve o melhor aproveitamento da memória, **First Fit** chegou muito perto disso com uma busca bem mais barata, **Next Fit** trocou um pouco de qualidade da memória (blocos grandes) por buscas muito mais rápidas, e **Worst Fit** teve o pior desempenho, porque destrói justamente os blocos grandes.

As diferenças de taxa de sucesso entre os algoritmos são pequenas em valor absoluto (de 88,6% a 90,2%), menores que a variação natural entre execuções. Só ficaram claras porque o experimento usou as mesmas sementes para todos, o que permitiu a comparação pareada. Isso mostra a importância de um experimento controlado: sem a mesma sequência de processos, a sorte de cada execução esconderia as diferenças.

Por fim, a medição nos momentos de descarte mostrou que **todos os descartes foram causados por fragmentação externa, e não por falta de memória**: sempre havia espaço livre suficiente, mas não contíguo. Isso explica por que sistemas reais recorrem a técnicas como compactação, paginação ou segmentação: nenhum algoritmo de escolha de bloco, sozinho, elimina a fragmentação externa da alocação contígua.
