# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Nature of this repository

This is not a software project. It is a study workspace for preparing a **seminar** on Chapter 9, "Teste de Programas Concorrentes" (Simone R. S. de Souza, Paulo S. L. de Souza, Silvana Morita, Rodolfo A. Silva, Silvia R. Vergilio — ICMC/USP and DAInf/UFPR). There is no build, lint or test tooling, no git repository, and no source code. The only input is `cap09.pdf` (39 pages, in Portuguese).

The user's goal is to understand the chapter in depth, not just summarize it. Prefer explanations, worked examples and checks of understanding over bare summaries. Write in Brazilian Portuguese, matching the source.

## Working with the PDF

- The PDF is too large to read in one call. Use the Read tool with `pages` (maximum 20 pages per request), for example `pages: "5-12"`.
- The PDF contains yellow highlights made by the user. Treat them as the passages the user considers key, and give them priority when explaining or building seminar material.
- Cite page and section numbers (e.g. "Seção 9.4") when referring to the chapter. Do not invent content that is not on the pages you have read. If you have not read a section yet, read it first.

## Chapter structure (from the introduction, section 9.1)

- 9.2 Concurrent programs: concurrency vs. parallelism, processes vs. threads, explicit vs. implicit concurrency, fork/join, parbegin/parend, doall/forall. The chapter uses a sequential-vs-concurrent example throughout.
- 9.3 Common error types in concurrent programs (taxonomy, with reference to the Krawczyk & Wiszniewski classification and to Beizer's classification for sequential programs).
- 9.4 Structural testing for concurrent programs: the test model and the test criteria.
- 9.5 Deterministic vs. nondeterministic testing, and ways to manage nondeterminism.
- 9.6 Mutation testing for concurrent programs.
- 9.7 Tools that support the test criteria.
- 9.8 Final remarks.

## Core ideas to keep consistent across seminar material

- Sequential programs are deterministic: the same input always gives the same output. Concurrent programs are nondeterministic: the same input can produce different correct outputs, because of communication, synchronization and parallelism between processes/threads. This is why they are harder to test.
- Testing concurrent programs aims mainly at errors in **communication, parallelism and synchronization**. The other error classes for sequential programs still apply.
- Knowledge from sequential testing (criteria and tools) is reused with adaptations, and the chapter also discusses where those criteria fall short for concurrent programs.
- Terminology: "concurrent", "distributed" and "parallel" programming are treated as synonyms within the chapter, even though concurrent and parallel *processes* are defined as distinct (pseudo-parallelism on one processor vs. true parallelism on several).
- The chapter's scope is explicit generation of processes/threads using fork/join-style primitives (`fork`/`join` in C/Unix, `pthread_create`/`pthread_join`, `MPI_Comm_spawn`), on SISD and MIMD machines.

## Outputs

Any seminar material (outlines, slides, summaries, glossaries, exercises) should be created as new files in this directory and should reference the chapter's sections. Do not modify or overwrite `cap09.pdf`.
