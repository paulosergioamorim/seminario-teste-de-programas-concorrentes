# Cap. 9, seções 9.4.1–9.4.2 — Critérios estruturais e exemplo FactorySim

## Critérios baseados em fluxo de controle
- **Todos-Nós** (N), **Todas-Arestas** (E): cada GFC individual.
- **Todos-Nós-sync** (N_sync) e **Todas-Arestas-sync** (E_sync e E^p_sync): cobrem comunicação/sincronização.

## Critérios baseados em fluxo de dados
- **Todos-Usos**: c-uso, p-uso, m-uso, s-c-uso e s-p-uso.
- **Todos-m-Usos**; **Todos-s-Usos** (s-c-uso + s-p-uso); **Todos-intra-Usos**; **Todos-inter-Usos**.

## FactorySim aplicado
- GFCP (Fig. 9.2): p⁰ (client, t^0,0) e p¹ (factory, t^1,0 principal e t^1,1 worker). Arestas tracejadas = interthread/interprocesso (ex.: criação da thread worker n10→n0 de t^1,1; `join` n12→n21).
- Tabela 9.2/9.3: np=2; F = {Connection, Thread start/end, Block msg, Barrier, Semaphore}; D¹_shared inclui `products`, `material/matFactory/matWorker/myMaterial`.
- **Como o defeito é revelado**: os critérios **Todos-Usos** e **Todos-s-Usos** exigem a associação s-c-uso (n15^1,0, n6^1,1, d14) sobre o repositório de matéria-prima. Cobri-la exige um caso de teste com **quantidade < 500**, quando as duas threads de p¹ acessam o mesmo repositório concorrentemente → inconsistência.
- Observação: o texto fala em "threads do processo p⁰" nesse trecho, mas o código mostra que são as threads do processo factory (p¹) — possível erro/typo do original, vale checar na pág. 29.
- Requisitos não executáveis existem como no teste sequencial; cabe ao testador analisá-los. Como a execução é não determinística, o mesmo caso de teste pode percorrer caminhos diferentes → ver [cap09-teste-deterministico](cap09-teste-deterministico.md).
