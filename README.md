# Design Patterns com Java Puro — Sistema de Pedidos

Projeto educacional desenvolvido para um desafio de padrões de projeto. Simula a finalização de pedidos de uma loja, aplicando quatro padrões GoF sem frameworks ou dependências externas.

## Funcionalidades

- Cadastro de pedidos por código, com cliente, itens, quantidades e preços.
- Validação encadeada de cliente, itens e preços.
- Escolha entre Pix (10% de desconto), cartão (sem desconto) e boleto (5% de desconto).
- Emissão de recibos e armazenamento em memória.
- Uso de `BigDecimal` para os valores monetários.

Os descontos são regras fictícias deste exemplo. Não há integração bancária, cobrança real, banco de dados ou API HTTP.

## Padrões aplicados

| Padrão | Implementação | Objetivo |
| --- | --- | --- |
| Strategy | `Pagamento`, `PagamentoPix`, `PagamentoCartao`, `PagamentoBoleto` | Permitir trocar a regra de cálculo sem alterar o fluxo de finalização. |
| Chain of Responsibility | `ValidadorPedido`, `ValidarCliente`, `ValidarItens`, `ValidarPrecos` | Encadear validações independentes, interrompendo o fluxo ao encontrar erro. |
| Singleton | `RepositorioPedidos` | Compartilhar uma instância do repositório em memória. |
| Facade | `PedidoFacade` | Simplificar o acesso à validação, cálculo e registro do pedido. |

```mermaid
flowchart TD
    A[Main] --> B[PedidoFacade]
    B --> C[ValidarCliente]
    C --> D[ValidarItens]
    D --> E[ValidarPrecos]
    B --> F[Pagamento]
    F --> G[Pix / Cartão / Boleto]
    B --> H[RepositorioPedidos]
    H --> I[Recibo]
```

O diagrama apresenta as dependências e a cadeia de validações. O fluxo real valida o pedido antes de calcular o pagamento e registrar o recibo.

## Pré-requisitos

- JDK 17 ou superior, com `java` e `javac` disponíveis no terminal.
- Não é necessário Maven, Gradle ou Spring.

## Como executar

Abra o terminal na pasta raiz do projeto. Os comandos abaixo funcionam no Windows (PowerShell ou CMD), Linux e macOS:

```sh
javac --release 17 -encoding UTF-8 -d out "@sources.txt"
java -cp out br.com.pedidos.Main
```

Exemplo de saída:

```text
=== Sistema de pedidos (simulação) ===
Pedido 1 | Maria | PIX | Original: R$ 200,00 | Final: R$ 180,00
Pedido 2 | Maria | Cartão | Original: R$ 200,00 | Final: R$ 200,00
Pedido 3 | Maria | Boleto | Original: R$ 200,00 | Final: R$ 190,00
Pedido recusado: O pedido precisa de pelo menos um item.
```

## Testes

Depois de compilar, execute:

```sh
java -cp out br.com.pedidos.TestePedidos
```

O programa verifica 11 cenários, incluindo a instância Singleton, os três pagamentos, validação e ausência de registros inválidos. Os testes usam apenas Java e lançam `AssertionError` em caso de falha.

## Estrutura

```text
src/main/java/br/com/pedidos/   # Código-fonte e classe Main
src/test/java/br/com/pedidos/   # Testes automatizados
sources.txt                    # Lista de arquivos para o compilador
README.md                      # Documentação
.gitignore                     # Arquivos que não devem ir ao Git
```

## Conceitos de SOLID

O projeto separa as responsabilidades das classes (SRP), usa uma interface para as estratégias de pagamento (ISP) e permite adicionar novas estratégias sem modificar a fachada (OCP). A fachada recebe uma abstração de pagamento, mas o repositório Singleton e a cadeia são criados internamente para simplificar o exemplo. Em uma aplicação maior, a injeção de dependências e um repositório persistente seriam alternativas úteis.

## Próximos passos

Possíveis evoluções: interface interativa de console, API REST com Spring Boot, persistência em banco de dados e testes com JUnit. A versão atual demonstra os padrões em um fluxo pequeno e executável.
