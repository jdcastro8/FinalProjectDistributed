# AI-Assisted Development

## Initial Project Instructions

ChatGPT was used to assist with designing and implementing the distributed application required for the final project.

The application must implement seven design patterns, communicate with an open public API, expose its own REST API, and use a message broker. Unit tests, acceptance tests, refactoring, UML diagrams, and documentation are also required.

## Prompt 1: Simplifying the Distributed Application

The developer requested that the second application remain smaller and less complicated than the monolithic application while still satisfying all assignment requirements.

ChatGPT proposed retaining the Weather Monitoring and Alert System while limiting the architecture to two independently running Java services and one RabbitMQ message broker.

Unnecessary features such as databases, authentication, graphical interfaces, and additional microservices were excluded.

## Prompt 2: Environment Setup

ChatGPT provided instructions for installing Docker Desktop, configuring Windows Subsystem for Linux, creating the IntelliJ project, and initializing the GitHub repository.

## Prompt 3: Distributed Architecture Configuration

ChatGPT provided Maven configurations for the Weather Service and Alert Service, a Docker Compose configuration for RabbitMQ, and application properties for connecting both services to the message broker.

The project uses Java 21, Spring Boot, Maven, RabbitMQ, Docker, and JUnit 5.

Both services will run independently and exchange weather information through asynchronous messaging.

## Prompt 4: Docker Troubleshooting

During setup, the Docker installer reported that the Windows Virtual Machine Platform feature was not enabled. ChatGPT provided instructions for installing WSL and enabling the necessary Windows features.

The IntelliJ terminal also initially failed to recognize the Docker command. ChatGPT provided troubleshooting instructions for resolving the Windows PATH issue and starting the RabbitMQ container.