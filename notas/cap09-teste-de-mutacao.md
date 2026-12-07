# Cap. 9, seção 9.6 — Teste de mutação em programas concorrentes

## Problema central
Comparar mutante e original é difícil: como P tem vários resultados corretos, comportamento diferente **não implica** mutante morto. Seria preciso comparar o **conjunto de todos os resultados possíveis** de M com o de P para a entrada t, mas em geral esse conjunto é desconhecido.

## Soluções/abordagens
- **DEMT** (Carver): 1) gera SYN-sequences aleatórias rodando P; 2) gera mutantes; 3) executa cada mutante deterministicamente com (X, S). Morto se não executa S ou dá saída diferente. Problema: S pode ser executável no mutante mas não em P. Solução: incluir no dado de teste a expectativa de executabilidade, a condição de término e a saída: tuplas (fea|inf, nt|at) — *feasible/infeasible*, término *normal/anormal*.
- **Offutt et al.** (Ada: operadores sobre `accept`, `entry`, `select`): aproxima o conjunto Ω de saídas rodando P(t) várias vezes; M é distinguido se M(t) ∉ Ω.
- **Silva-Barradas** (Ada): análise de mutantes **comportamental** — mesma entrada e mesma sequência s ⇒ mesma saída; M morto se M(t,s) ≠ P(t,s) ou M não reproduz s.
- **Delamaro et al.** (Java): operadores de baixo custo; **Delamaro** (record and playback via instrumentação). **Giacometti et al.** (PVM). **Bradbury et al.** (Java J2SE 5.0): 5 grupos (parâmetros, chamadas, palavras-chave, regiões críticas...). **Silva et al.** [54] (MPI): operadores em coletivas, ponto a ponto e gerais.
- Execução de mutantes em MPI (Silva et al.): DET + alcançabilidade ([53]); depois procedimento inspirado em Offutt [55]: alcançabilidade gera todas as SYN-sequences de X, o mutante roda **não deterministicamente** e morre se sua saída ∉ conjunto de saídas de P. Problema restante: mutante vivo por a parte mutada não ter executado → (a) alcançabilidade no mutante para obter todas as saídas, ou (b) aplicar **MET** nos sobreviventes para obter outras sequências.
