# Cap. 9, seção 9.4 — Teste estrutural: modelo de teste (GFCP)

## Evolução dos modelos (histórico)
- Taylor et al.: Grafo de Concorrência (estados) — sofre de **explosão de estados**.
- Yang & Chung: Grafo de Sincronização (comportamento em execução, c-rotas) + Grafo de Processo (visão estática, c-caminhos).
- Yang et al.: GFC por processo + Grafo de Fluxo de Controle Paralelo com arestas de sincronização (Ada, variáveis compartilhadas).
- Souza et al.: extensão para **passagem de mensagens** (ponto a ponto, coletiva, bloqueante/não) com fluxo de dados.
- Sarmanho et al.: **PCFGSM** para memória compartilhada (pthreads); associações dinâmicas via *timestamps* (Lei & Carver).
- Souza et al. [60]: modelo genérico para programas com **processos e threads** (ambos os paradigmas) — o adotado no capítulo.

## Modelo [60]
Prog = p⁰…p^(np-1), np fixo e conhecido; cada processo com seu espaço de memória e nt^i threads fixas. Cada thread tem seu GFC^(p,t) (nós = comandos sequenciais).
- Arestas: **intrathread** E^(p,t); **interthread** E^p_sync (comunicação entre threads do mesmo processo); **intraprocesso** E^p; **interprocesso** E_sync.
- N_sync = nós com primitivas de comunicação/sincronização, cada um como tripla (nó, f_g, b_u): F = grupos de primitivas (ex.: Connection, Thread start/end, Block msg, Barrier, Semaphore); B = {BS, NS, BR, NR, BSR, NSR} (send/receive/send-receive bloqueante ou não). Criação/término de thread e conexão TCP são tratados como *send/receive virtual*.
- Caminhos: intrathread, interthread e interprocesso (incluem pares de sincronização executados).

## Definições e usos de variáveis
- Nova forma de definição: execução de primitiva de comunicação (ex. `receive`). D^p = variáveis do processo; D^p_shared ⊆ D^p = compartilhadas.
- Alocação dinâmica: abordagem **conservadora** (todo objeto apontado pertence a D^p) → mais elementos não executáveis, mas garante cobertura.
- **d-def** (definição definitiva) vs. **i-def** (definição potencial) (Orso et al.).
- Usos: **c-uso** (computacional), **p-uso** (predicativo, em aresta intrathread), **m-uso** (comunicacional, em arestas interthread/interprocesso).
- Caminho livre de definição **não é aplicado a variáveis compartilhadas** (dependem da ordem das threads, natureza dinâmica).

## Associações requeridas
- Sequenciais (intrathread): **c-uso**, **p-uso**.
- Comunicação por variável compartilhada: **s-c-uso**, **s-p-uso** (d ∈ D^p_shared, definição e uso em threads diferentes).
- Troca de mensagens: **intra-m-uso** (entre threads do mesmo processo) e **inter-m-uso** (entre processos).

Critérios e exemplo: [cap09-criterios-e-factorysim](cap09-criterios-e-factorysim.md).
