# AI-Assisted Development

## Initial Project Instructions

ChatGPT was used to assist with designing and implementing
the distributed application required for the final project.

The application must implement seven design patterns,
communicate with an open public API, expose its own REST API,
and use a message broker. Unit tests, acceptance tests,
refactoring, UML diagrams, and documentation are also required.

## Prompt 1: Simplifying the Distributed Application

The developer requested that the second application remain
smaller and less complicated than the monolithic application
while still satisfying all assignment requirements.

ChatGPT proposed retaining the Weather Monitoring and Alert
System while limiting the architecture to two independently
running Java services and one RabbitMQ message broker.

Unnecessary features such as databases, authentication,
graphical interfaces, and additional microservices were excluded.

## Prompt 2: Environment Setup

ChatGPT provided instructions for installing Docker Desktop,
configuring Windows Subsystem for Linux, creating the IntelliJ
project, and initializing the GitHub repository.

## Prompt 3: Distributed Architecture Configuration

ChatGPT provided Maven configurations for the Weather Service
and Alert Service, a Docker Compose configuration for RabbitMQ,
and application properties for connecting both services to
the message broker.

The project uses Java 21, Spring Boot, Maven, RabbitMQ,
Docker, and JUnit 5.

Both services run independently and exchange weather
information through asynchronous messaging.

## Prompt 4: Docker Troubleshooting

During setup, the Docker installer reported that the Windows
Virtual Machine Platform feature was not enabled.

ChatGPT provided instructions for installing WSL and enabling
the necessary Windows features.

The IntelliJ terminal also initially failed to recognize
the Docker command. ChatGPT provided troubleshooting
instructions for resolving the Windows PATH issue and
starting the RabbitMQ container.

## Prompt 5: Weather Service Implementation

ChatGPT provided a compact implementation of the Weather
Service using six Java source files.

The implementation included the Builder, Adapter, and
Facade design patterns, an Open-Meteo public API integration,
a REST controller, and RabbitMQ publishing.

The Builder was implemented as a nested class to reduce
the number of separate source files.

Seven unit tests were provided to verify weather event
construction, external API response adaptation, and
message publishing behavior.

Mockito was used to isolate external dependencies during
unit testing.

## Prompt 6: RabbitMQ Message Verification

The developer asked how to verify that a weather message
was successfully published through RabbitMQ.

ChatGPT explained the Ready, Unacked, and Total message
counts and how to inspect a queued message without
permanently removing it.

The RabbitMQ dashboard displayed one ready message,
confirming that the weather event was waiting to be consumed
by the Alert Service.

## Prompt 7: Development Workflow

The developer requested complete replacement contents
whenever an existing source code or documentation file
needs to be modified.

This approach reduces confusion and helps maintain
consistency throughout the development process.

## Prompt 8: Alert Service Implementation

The developer requested to continue with Step 12.

ChatGPT provided the Alert Service implementation using
five Java source files and two unit test classes.

The remaining four design patterns were implemented:
Strategy, Chain of Responsibility, Template Method,
and Observer.

Nested classes were used to reduce the number of
separate Java files while maintaining identifiable
design pattern implementations.

The Alert Service consumes JSON messages from RabbitMQ
and evaluates weather conditions using code-level
alert strategies.

Twelve additional unit tests were provided to verify
alert conditions, multiple alerts, threshold boundaries,
and observer notification behavior.

A simulated extreme weather event was provided to test
multiple alerts through the actual RabbitMQ message broker.

The weather thresholds are simplified demonstration
criteria rather than official emergency warning standards.

## Prompt 9: Integration and Acceptance Testing

The developer requested to continue with Step 13.

ChatGPT provided two additional test classes containing
six automated service-level acceptance tests.

Spring MockMvc was used to verify REST API behavior
without starting an actual web server.

The Alert Service acceptance tests verified incoming
JSON message processing and observer notifications.

The automated test suite contains 25 tests before
refactoring, consisting of 19 unit tests and
6 acceptance tests.

Manual integration testing was also performed using
the actual RabbitMQ broker and Open-Meteo public API.

ChatGPT provided testing documentation and instructions
for establishing a Git baseline before refactoring.

## Prompt 10: Refactoring and Final Testing

The developer requested to continue with Step 14.

ChatGPT identified opportunities to improve separation
of concerns within WeatherFacade and WeatherConsumer.

A dedicated WeatherPublisher class was introduced to
handle JSON serialization and RabbitMQ publishing.

A dedicated WeatherMessageParser class was introduced
to handle incoming JSON parsing and validation.

Existing tests were updated to reflect the refactored
constructors and responsibilities.

Six additional automated tests were introduced to
verify publishing, serialization failures, message
parsing, and incomplete message rejection.

The final implementation contains 13 Java source
files and 31 automated tests.

All seven original design patterns were preserved.

ChatGPT provided instructions for repeating the
distributed integration tests and documenting the
before-and-after refactoring improvements.