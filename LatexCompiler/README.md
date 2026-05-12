# LatexCompiler Service

This service compiles LaTeX sources into PDF using TeX Live.

## Example

```bash
docker build -t latexconverter-saas-compiler .
docker run --rm -v $(pwd)/templates:/workspace -v $(pwd)/out:/output latexconverter-saas-compiler templates/sample-main.tex /output
```
