# Cap. 9, seções 9.7–9.8 — Ferramentas e considerações finais

## Tabela 9.5 (técnica × paradigma; MC = memória compartilhada, PM = passagem de mensagens)
- **Estrutural**: MC: New JLint, ValiPthread, DellaPasta, Pet; PM: ValiPVM, ValiMPI, Steps, CATS; MC/PM: ValiJava. Família **ValiPar** instanciada por paradigma. MonitoringTool: critério k-tuplas de comandos de concorrência (C).
- **Mutação**: MutMut (execução eficiente multithread), ConMan (operadores de Bradbury, Java), CCmutator (PThreads; mutação de ordem superior), Comutation (mutação seletiva), ValiMut (MPI, usa MET).
- **Baseada em modelos (model checking)**: Inspect (C), Magic (LTL, deadlock), SPIN, MPISpin, Bandera, CHESS (interleavings até limite de preempção), TSG (Ada).
- **Detecção de deadlock/disputa**: MultiRace, Carisma (amostragem), RaceZ (PMU), MPIRace-Check, Gadara/Marmot/UPC-Check (inserem delays), Javapathfinder (NASA, bytecode + model checking + observador).
- **Determinístico/replay**: Dejavu, Dthreads, SPY Layer, BugNet.
- **Execução simbólica**: MultiOtter, LCT e Jcute (*concolic testing*; Jcute + model checking).

## Maturidade
Maioria é **prova de conceito** acadêmica (revisões [37, 1]); ferramentas industriais com suporte e evolução são raras e caras. Transferência academia→indústria é um desafio.

## Desafios listados (9.8)
Análise estática; detectar erros de sincronização/comunicação/fluxo de dados/deadlock; reproduzir execução e forçar caminho com não determinismo; representação do programa; aplicar critérios sequenciais; reprojetar critérios de fluxo de dados (mensagens + compartilhadas); **reduzir custo** (elementos crescem exponencialmente com processos/threads); gerar dados de teste automaticamente; explorar eficientemente o espaço de *interleavings*.

Conclusão dos autores: é factível usar critérios sequenciais adaptados; execução determinística é cara, mas os resultados são promissores. Ver índice em [cap09-visao-geral](cap09-visao-geral.md).
