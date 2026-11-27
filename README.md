# Sistema de Farmácia de Manipulação

Sistema desktop para gerenciar uma farmácia de manipulação: clientes, pedidos com receitas, manipulação de fórmulas, estoque de insumos, compras e auditoria.

## Conceitos Utilizados

- **MVC**: separação em `model`, `view` e `controller`, com acesso ao banco pela camada `dao`.
- **RAD**: desenvolvimento rápido em ciclos curtos, com protótipos de tela e refatorações incrementais.

### Padrões de Projeto

| Tipo | Padrão | Onde |
|---|---|---|
| Criação | Factory | `ControllerFactory` |
| Criação | Singleton | `Conexao` e DAOs |
| Estrutural | Adapter | `BalancaAdapter`|
| Estrutural | Composite | `ItemMenu`, `OpcaoMenu` e `GrupoMenu`|
| Comportamental | Strategy | `AuditoriaStrategy`|
| Comportamental | Observer | `Subject` / `Observer`|

## Tecnologias

Java, Swing, Maven, PostgreSQL

## Como Baixar e Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/Joao-V-Dias/Sistema_Farmacia.git
   ```
2. No PostgreSQL, crie o banco `db_farmacia` e execute o arquivo `script_banco_farmacia.sql`.
3. Se necessário, ajuste usuário e senha do banco em `src/main/java/com/joao/sistemafarmacia/util/Conexao.java`.
4. Abra o projeto no NetBeans e execute (`F6`).
5. Acesse com:
   - **E-mail:** `admin@farmacia.com`
   - **Senha:** `admin`
