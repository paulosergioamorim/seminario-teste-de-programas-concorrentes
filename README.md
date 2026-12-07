# Seminário: Teste de Programas Concorrentes

Slides em Beamer (LaTeX) sobre o Capítulo 9, "Teste de Programas Concorrentes", seções 9.1 a 9.8.

## PDF pronto

A cada commit na `main`, o GitHub Actions compila os slides e publica o arquivo
`slides-programas-concorrentes.pdf` na página de [Releases](../../releases) do repositório.

## Compilar localmente (Debian/Ubuntu)

1. Instale o `latexmk` e os pacotes do TeX Live necessários:

   ```sh
   sudo apt update
   sudo apt install latexmk texlive-latex-recommended texlive-latex-extra \
     texlive-fonts-recommended texlive-lang-portuguese
   ```

2. Na raiz do repositório, compile:

   ```sh
   latexmk slides.tex
   ```

   O `.latexmkrc` envia toda a saída para `build/`, então o PDF fica em `build/slides.pdf`.

3. Para recompilar a cada alteração do `.tex`:

   ```sh
   latexmk -pvc slides.tex
   ```

4. Para limpar os arquivos auxiliares (mantém o PDF) ou tudo:

   ```sh
   latexmk -c
   latexmk -C
   ```

## Estrutura

| Caminho | Conteúdo |
| --- | --- |
| `slides.tex` | Fonte dos slides |
| `img/` | Figuras e brasão usados nos slides |
| `java/FactorySim.java` | Programa FactorySim (exemplo do capítulo), exibido no anexo |
| `.latexmkrc` | Configuração do `latexmk` (saída em `build/`) |
| `.github/workflows/release.yml` | Compila e publica o PDF a cada commit na `main` |

## Publicação automática

O workflow `.github/workflows/release.yml` roda em todo push na `main`:
compila com a action [`xu-cheng/latex-action`](https://github.com/xu-cheng/latex-action) (que usa `latexmk`), renomeia o resultado para
`slides-programas-concorrentes.pdf` e cria uma release `build-<número da execução>`
com **somente o PDF** como arquivo anexado (sem zip), usando [`softprops/action-gh-release`](https://github.com/softprops/action-gh-release). O workflow usa o `GITHUB_TOKEN`
padrão com a permissão `contents: write`, sem configuração adicional.
