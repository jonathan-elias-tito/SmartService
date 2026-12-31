
# SmartService

API back-end em Java para receber, triar e encaminhar mensagens de atendimento ao cliente para os setores corretos, com classificação por IA.

## Visão geral

O SmartService classifica as mensagens recebidas por setor, acompanha o status de cada uma e permite revisão manual e reprocessamento de classificações que falharam. O projeto é pensado em torno de casos de uso de negócio, não de um CRUD genérico.

## Tecnologias

- Java
- Spring Boot
- Spring Data JPA
- Maven
- MySQL
- JUnit 5 e Mockito (em andamento)

## Arquitetura

O código fica na pasta `api`, no pacote `com.SmartService.SmartService_api`:

- `Entities/`: entidade `Message` e os enums `MessageStatus` e `MessageSector`
- `Repository/`: interfaces Spring Data JPA (`MessageRepository`)
- `Service/`: regras de negócio e lógica de triagem (`MessageService`)

## Fluxo da mensagem

1. A mensagem é salva com status `NAOLIDA_IA`.
2. A IA classifica a mensagem por setor.
3. Se der certo, o status vira `DEFINIDA`. Se a classificação falhar, vira `ERRO_IA`.

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/jonathan-elias-tito/SmartService.git
   cd SmartService/api
   ```
2. Configure a conexão com o banco MySQL em `src/main/resources/application.properties`.
3. Suba a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```

## Checklist de desenvolvimento

**Concluído**
- [x] Setup do projeto
- [x] Modelagem da entidade e dos enums
- [x] Fluxo de receber e classificar mensagens
- [x] Consulta por status

**Pendente**
- [ ] Busca de mensagem por ID
- [ ] Encaminhamento manual
- [ ] Reprocessamento de mensagens com `ERRO_IA`
- [ ] Testes unitários
- [ ] Endpoints REST na `MessageController`