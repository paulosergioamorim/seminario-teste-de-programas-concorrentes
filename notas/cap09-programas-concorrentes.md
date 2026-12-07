# Cap. 9, seção 9.2 — Programas concorrentes (conceitos)

## Definições
- **Processo**: abstração de programa em execução (código, dados, pilha, PC/SP/PSW, registradores, arquivos abertos). **Threads** de um processo compartilham espaço de endereçamento e descritores de arquivos, mas não pilha/registradores.
- **Concorrentes**: iniciaram a execução e ainda não terminaram. **Paralelos**: executam no mesmo instante (mais de um processador). Em monoprocessador há *pseudoparalelismo* (troca de contexto na ordem de ms). Paralelo é um caso particular de concorrente (Fig. 9.1).
- No capítulo, "concorrente", "distribuído" e "paralelo" (programação) são sinônimos. Máquinas: SISD e MIMD.
- Três funcionalidades mínimas: representar tarefas concorrentes; criar/finalizar processos/threads; coordenar a interação.

## Representação da concorrência
- Implícita (compiladores paralelizadores, linguagens funcionais) vs. explícita.
- Explícita com geração implícita de processos: `forall/doall`, OpenMP. Explícita com geração explícita: `fork/join` (C/Unix), `pthread_create/join`, `MPI_Comm_spawn`. **O capítulo trata geração explícita** (notação fork/join).

## Interação = comunicação + sincronização
- **Memória compartilhada**: comunicação implícita (variáveis compartilhadas); sincronização explícita para (1) controle de sequência e (2) **exclusão mútua** em regiões críticas. Mecanismos: TSL, semáforos, monitores. **O capítulo usa semáforos** (Pthreads: mutex/cond; Java: lock/unlock).
- **Passagem de mensagens** (espaços distintos): comunicação e sincronização são inseparáveis. Primitivas `send/receive` (ou `write/read` com canal prévio, ex. sockets TCP). Coletivas MPI: `MPI_Bcast`, `MPI_Barrier`, `MPI_Gather`. Receber de qualquer origem (`*`/-1) torna o recebimento **não determinístico**.
- **Síncrona vs. assíncrona**: síncrona espera o par executar (ack); assíncrona usa buffers do SO.
- **Bloqueante vs. não bloqueante**: `send` bloqueante garante só que o buffer pode ser reutilizado; `receive` bloqueante espera a mensagem. Não bloqueante retorna antes; duas semânticas: (1) retorno indica fim da primitiva mesmo sem completar a comunicação (sockets Java); (2) continua em background e o programador verifica (`MPI_Test`/`MPI_Wait`).
- Os dois paradigmas coexistem (clusters de multicore; servidores com threads).

## Ferramentas para construir programas concorrentes
Paralelização automática; linguagens concorrentes (CSP, Ada, Java); extensões de linguagens sequenciais (MPI, PThreads, OpenMP).

## Exemplo FactorySim (FS)
Java, 2 processos: `client` (1 thread) e `factory` (thread principal + worker). Mensagens via TCP, memória compartilhada entre as threads da fábrica, barreira (`CyclicBarrier`) e semáforo (`ReentrantLock`) para o repositório de produtos. **Defeito intencional**: acesso ao repositório de matéria-prima (`myMaterial`, linha 37 do Prog. 9.2 / linha 14 do 9.3) sem proteção. Se `amount < 500` as duas threads compartilham um único repositório (condição de disputa); senão há dois repositórios e o erro não aparece. Detalhes em [cap09-criterios-e-factorysim](cap09-criterios-e-factorysim.md).
