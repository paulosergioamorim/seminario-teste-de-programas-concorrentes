# Cap. 9, seção 9.3 — Tipos de erros em programas concorrentes

Dois pontos para definir critérios: (1) quais erros revelar; (2) como representar o programa (ver [cap09-teste-estrutural-gfcp](cap09-teste-estrutural-gfcp.md)).

## Krawczyk & Wiszniewski
Para um caminho p_x: D(p_x) = domínio de entrada; C(p_x) = computação (saídas).
- **Erro de observabilidade**: existem caminhos p_i, p_j com D(p_i) = D(p_j) mas C(p_i) ≠ C(p_j). Ligado ao ambiente de teste: a ordem de execução entre threads é imprevisível, então o erro pode ou não se manifestar. No FS: a condição de disputa em `myMaterial` só falha se o repositório for compartilhado **e** houver acesso concorrente simultâneo.
- **Erro de travamento (locking)**: para algum caminho existe um nó q_i e um elemento do domínio em que **todos os predicados avaliados a partir de q_i são falsos** (a execução trava).

## Tabela 9.1 — principais erros
- *Deadlock*: threads se bloqueiam mutuamente.
- *Livelock*: thread não termina nem entra em região crítica por excesso de trabalho/falta de velocidade.
- *Starvation*: thread nunca é escalonada.
- *Contagem incorreta de threads*: inicialização errada do nº de threads ou de permissões do semáforo.
- *Violação de atomicidade*; *código desprotegido* (região crítica sem proteção); *inconsistência de dados* (visões diferentes de uma variável).
- *Erro de sincronização* (sincronização inesperada); *erro de decomposição* (de dados/funções).
- *Erro em passagem de mensagem* (ex.: `receive` bloqueante em vez de não bloqueante); *mensagens perdidas*; *erro de comunicação* (mensagem errada ou destinatário errado).

Obs.: erros de programas sequenciais (taxonomia de Beizer) também continuam valendo.
