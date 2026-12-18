# SmartService API

API back-end desenvolvida em Java com Spring Boot para recepção, triagem inteligente e roteamento de mensagens de atendimento por setor.

O projeto foi estruturado com foco em regras de negócio orientadas a casos de uso (em vez de um CRUD genérico), garantindo rastreabilidade das mensagens, tratamento de falhas na classificação automática e suporte a revisão manual e reprocessamento.

## Arquitetura e Fluxo de Negócio

A aplicação segue uma arquitetura em camadas (`Entity`, `Repository`, `Service`, `Controller`), concentrando as regras de triagem na camada de serviço (`MessageService`):

- **Recepção e Classificação Inicial (`saveMessage` / `fakeIA`)**
  - Valida o conteúdo da mensagem recebida.
  - Persiste a mensagem com status inicial `NAOLIDA_IA` e `retryCount = 0` antes de tentar classificar, evitando perda de dados.
  - Executa a classificação por palavras-chave/IA, direcionando para o setor correspondente (`MessageSector`) e alterando o status para `DEFINIDA`.
  - Em caso de falha na classificação, incrementa o contador de tentativas (`retryCount`), registra o erro (`lastError`) e marca o status como `ERRO_IA`.
- **Consulta por Status (`findByStatusMessage`)**
  - Filtra mensagens diretamente no banco via Spring Data JPA (`MessageRepository`) por `MessageStatus` (`NAOLIDA_IA`, `DEFINIDA`, `ERRO_IA`), permitindo listar filas de atendimento ou itens com erro para revisão.

## Próximas Etapas Planejadas

- `findById`: consulta detalhada de uma mensagem com tratamento de recurso não encontrado.
- `routeManually`: roteamento manual por um atendente para um `MessageSector` específico.
- `retryPendingMessages`: reprocessamento automático de mensagens com status `ERRO_IA`, respeitando um limite máximo de tentativas.
- Testes unitários com JUnit 5 e Mockito cobrindo regras de negócio e exceções.
- Camada REST (`MessageController`) para integração com o front-end.

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Maven
- JUnit 5 & Mockito *(em andamento)*

## Estrutura do Projeto

```text
src/main/java/com/SmartService/SmartService_api/
├── Entities/        # Entidade Message e enums (MessageStatus, MessageSector)
├── Repository/      # Interfaces Spring Data JPA (MessageRepository)
└── Service/         # Regras de negócio e triagem (MessageService)
