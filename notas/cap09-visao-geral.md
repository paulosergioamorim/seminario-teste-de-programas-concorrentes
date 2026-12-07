# Cap. 9 — Teste de Programas Concorrentes: visão geral

Autores: S. R. S. de Souza, P. S. L. de Souza, S. Morita, R. A. Silva (ICMC/USP), S. R. Vergilio (UFPR). Fonte: `cap09.pdf` (39 págs.; referências a partir da pág. ~33).

## Tese do capítulo
Programas concorrentes são **não determinísticos** (mesma entrada, várias saídas corretas) por causa de comunicação, sincronização e paralelismo. O teste visa achar erros nessas três categorias, **reaproveitando critérios do teste sequencial com adaptações**, e lida com o não determinismo via teste determinístico / de alcançabilidade.

## Mapa das seções
- 9.2 Conceitos → [cap09-programas-concorrentes](cap09-programas-concorrentes.md)
- 9.3 Tipos de erros → [cap09-tipos-de-erros](cap09-tipos-de-erros.md)
- 9.4 Teste estrutural (modelo GFCP, associações) → [cap09-teste-estrutural-gfcp](cap09-teste-estrutural-gfcp.md)
- 9.4.1/9.4.2 Critérios e exemplo FactorySim → [cap09-criterios-e-factorysim](cap09-criterios-e-factorysim.md)
- 9.5 Determinístico vs. não determinístico → [cap09-teste-deterministico](cap09-teste-deterministico.md)
- 9.6 Mutação → [cap09-teste-de-mutacao](cap09-teste-de-mutacao.md)
- 9.7 Ferramentas e 9.8 Considerações finais → [cap09-ferramentas-e-conclusoes](cap09-ferramentas-e-conclusoes.md)

## Fio condutor sugerido para o seminário
1. Por que concorrência complica o teste (não determinismo).
2. O que pode dar errado (taxonomia).
3. Como representar o programa (GFCP) e o que cobrir (associações/critérios).
4. Como executar o que se quer cobrir (SYN-sequences, replay, alcançabilidade).
5. Como avaliar a qualidade dos testes (mutação).
6. O que existe na prática (ferramentas; maioria é prova de conceito).
