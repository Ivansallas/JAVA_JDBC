## JAVA_JDBC — CRUD simples com JDBC e MySQL

Projeto didático em Java para acessar um banco MySQL via JDBC com um menu de console. Permite:
 Atualizar produto por ID
- Deletar produto por ID

- `src/controller/AtualizarProdutos.java`: atualizar (retorna boolean)
- `bin/`: saída de compilação

## Pré-requisitos

- Java JDK 17+ (JDK 21 funciona)
- MySQL 8+
- VS Code (opcional) com extensão Java

## Banco de dados (MySQL)

1) Crie o banco e a tabela (ajuste conforme necessário):
	descricao TEXT,

```sql
CREATE DATABASE IF NOT EXISTS ecommercejdbc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecommercejdbc;

CREATE TABLE IF NOT EXISTS Produtos (
	id INT AUTO_INCREMENT PRIMARY KEY,
	nome VARCHAR(255) NOT NULL,
	preco DECIMAL(10,2) NOT NULL,
	estoque INT NOT NULL
);
```

2) Ajuste credenciais em `src/dao/ConnectionFactory.java`:
	src\dao\ProdutoDAO.java `

```java
String url = "jdbc:mysql://localhost:3306/ecommercejdbc";
String user = "root";     // <-- seu usuário
String password = "1234"; // <-- sua senha
```

Se necessário, acrescente parâmetros de timezone/SSL à URL, por exemplo:

```
jdbc:mysql://localhost:3306/ecommercejdbc?useSSL=false&serverTimezone=UTC
```

## Compilar (Windows PowerShell)

Na raiz do projeto:

4. Atualizar produto
```powershell
cd "C:\Users\kiss_\Documents\PROGRAMACAO NO DES DE SISTEMAS\Nova pasta\JAVA_JDBC"

# Compilar fontes para a pasta bin, usando o driver do MySQL presente em lib/
	src\controller\DeletarProdutos.java `
	src\controller\ListarProdutos.java `
```

Observação: se preferir compilar todos os `.java` recursivamente, você pode gerar um arquivo de fontes:
javac -d bin -cp "lib\*;src" @sources.txt
```
java -cp "bin;lib\*" model.Menu
```

Você verá o menu:

```
Menu de acesso banco de dados!
1. Listar produtos
2. Inserir novo produto
3. Deletar produto
4. Sair
```

## Uso e dicas

- Inserção pede: nome (texto), preço (decimal), estoque (inteiro).
- Dependendo do seu locale, o `Scanner` pode esperar vírgula (10,50) ou ponto (10.50). Se der erro ao digitar decimais, tente o outro formato. Podemos padronizar o locale no código se desejar.
- Para deletar, informe o ID existente na tabela.

## Problemas comuns (troubleshooting)

- Access denied / senha errada:
	- Ajuste `user`/`password` em `ConnectionFactory.java`.
- Unknown database `ecommercejdbc`:
	- Crie o banco e a tabela conforme a seção Banco de dados.
- Tabela/coluna inexistente:
	- Confirme o nome da tabela `Produtos` e colunas `id, nome, preco, estoque`.
- Driver JDBC não encontrado:
	- Confirme que o jar existe em `lib/` e que o `-cp "lib\*;bin"` está correto ao executar.
- Preço com vírgula/ponto causa erro:
	- Tente o outro separador decimal. Se quiser, ajusto o código para aceitar um padrão específico (ex.: `Locale.US`).

## Notas de implementação

- O `Scanner` não é fechado dentro dos controllers para não fechar `System.in` e permitir que o menu continue funcionando. Isso é intencional.
- Após ler a opção do menu com `nextInt()`, consumimos a quebra de linha com `nextLine()` para evitar `String` vazia na próxima leitura.

## Próximos passos (opcional)

- Validar entradas do usuário com mensagens mais amigáveis.
- Centralizar um único `Scanner` no `Menu` e passá-lo aos controllers.
- Adicionar atualização de produtos (UPDATE) e busca por nome/ID.
- Criar testes automatizados.
