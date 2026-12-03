# InfraAsset

Projeto de controle de equipamentos em Java, com menu no terminal e relatórios CSV e HTML. Usa somente a biblioteca padrão, sem Maven ou outras dependências.

## Organização

- `src/edu/ifsp/infraasset/Main.java`: cria o inventário e inicia o menu.
- `model`: equipamentos, status e laboratório.
- `service`: inventário, validações, busca, remoção e filtros.
- `report`: interface de relatório e formatadores CSV e HTML.
- `ui`: menu, leitura pelo teclado e impressão dos resultados.

## Compilar e executar no PowerShell

É necessário um JDK com `javac` e `java` no PATH. Execute na pasta raiz do projeto:

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$fontes = (Get-ChildItem -Recurse src -Filter *.java).FullName
javac -encoding UTF-8 -d bin $fontes
java -cp bin edu.ifsp.infraasset.Main
```

Em Linux ou Git Bash:

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name '*.java')
java -cp bin edu.ifsp.infraasset.Main
```

## Relatórios e apresentação

1. Cadastre um laboratório na opção 1.
2. Cadastre um computador e um projetor na opção 3. Digite valores decimais com ponto, por exemplo `3500.00`. O status inicial é sempre `OPERACIONAL`.
3. Busque pelo código na opção 4 e altere um status na opção 6.
4. Na opção 7, escolha todos os equipamentos, uma categoria ou um status; depois escolha CSV ou HTML.
5. Confira a remoção na opção 5 e finalize com 0.

Como solicitado no enunciado, o relatório é uma String impressa no terminal. Para visualizar o HTML no navegador, copie o texto de `<!DOCTYPE html>` até `</html>` para um arquivo `.html`. O programa não salva arquivos. Os cadastros ficam na memória durante a execução.

`FormatadorRelatorio` define o método `formatar`. Cada implementação percorre a lista e monta o texto com `StringBuilder`. O menu escolhe a implementação e chama o mesmo método. Os formatadores usam os métodos de `Equipamento` para obter a categoria e a depreciação.

O limite de laboratórios está somente em `Inventario.MAX_LABORATORIOS`. Entradas numéricas são assumidas válidas, conforme o enunciado; não há tratamento de exceções. Não foram implementados os itens opcionais.

Especificação: “Projeto Final — InfraAsset”, Marcelo Criscuolo (IFSP), distribuída sob CC BY-NC-SA 4.0.
