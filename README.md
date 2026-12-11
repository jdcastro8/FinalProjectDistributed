# Weather Monitoring and Alert System

CS Final Project - Part 2: Distributed Application

Developer: Julian De Castro

## Project Overview

The Weather Monitoring and Alert System is a distributed
Java application that retrieves current weather information
and generates alerts when potentially dangerous weather
conditions are detected.

The application consists of two independently running
Spring Boot services that communicate asynchronously
through RabbitMQ.

The Weather Service retrieves current weather information
from the Open-Meteo public API. The Alert Service receives
weather events and evaluates them using multiple design
patterns.

## Functional Requirements

1. Accept weather requests containing latitude and longitude.
2. Retrieve current weather from an open public API.
3. Return weather information through a REST API.
4. Publish weather events through RabbitMQ.
5. Consume weather events in an independent Alert Service.
6. Detect extreme heat, freezing temperatures, high winds,
   and thunderstorms.
7. Notify registered observers when alerts are generated.
8. Reject invalid coordinates and malformed weather messages.

## Nonfunctional Requirements

- Maintain independent service boundaries.
- Use asynchronous communication between services.
- Maintain readable and modular source code.
- Support automated unit and acceptance testing.
- Handle invalid input without generating incorrect alerts.
- Preserve functionality during refactoring.

## Technologies

- Java 21
- Spring Boot
- Maven
- RabbitMQ
- Docker Desktop
- Open-Meteo API
- Jackson
- JUnit 5
- Mockito
- Spring MockMvc
- PlantUML
- Git and GitHub

## System Architecture

![Architecture Diagram](docs/diagrams/Architecture.png)

### Weather Service

The Weather Service runs on port 8080.

It is responsible for receiving HTTP requests, validating
coordinates, retrieving current weather information,
constructing weather events, and publishing JSON messages.

### Alert Service

The Alert Service runs independently as a non-web
Spring Boot application.

It consumes messages from RabbitMQ, validates weather data,
evaluates alert conditions, and notifies registered observers.

### RabbitMQ

RabbitMQ provides asynchronous communication between the
two services using a durable queue named weather.events.

The Weather Service does not directly call the Alert Service.

### Data Responsibilities

The Weather Service owns the WeatherEvent representation
and handles communication with Open-Meteo.

The Alert Service owns its WeatherData representation
and handles alert evaluation.

The services exchange JSON messages rather than sharing
Java classes or accessing each other's internal data.

No database is required because the application processes
current weather events rather than storing historical data.

## Use Cases

### Use Case 1: Request Current Weather

Actor: User

The user submits latitude and longitude through the REST API.
The Weather Service retrieves current weather information,
publishes a weather event, and returns a JSON response.

### Use Case 2: Evaluate Weather Conditions

Actor: Alert Service

The Alert Service receives a weather event from RabbitMQ
and evaluates it against the available alert strategies.

### Use Case 3: Generate Weather Alerts

Actor: Alert Service

When one or more dangerous conditions are detected,
registered observers are notified and alerts are displayed
in the console.

### Use Case 4: Reject Invalid Input

Actor: User or message producer

Invalid coordinates are rejected by the REST controller.
Malformed or incomplete messages are rejected by the
Alert Service before alert evaluation.

## Design Patterns

![Class Diagram](docs/diagrams/ClassDiagram.png)

### 1. Builder

Location: WeatherEvent.java

The nested Builder class constructs WeatherEvent objects
through a series of readable method calls.

This pattern was selected to simplify object construction
and maintain immutable weather event fields.

### 2. Adapter

Location: OpenMeteoAdapter.java

The adapter converts the external Open-Meteo JSON response
into the application's internal WeatherEvent format.

This pattern separates the external API representation
from the application's internal data model.

### 3. Facade

Location: WeatherFacade.java

The facade provides a single monitorWeather method that
coordinates weather retrieval and message publishing.

This pattern simplifies the interface used by the
REST controller.

### 4. Strategy

Location: AlertEngine.java

The AlertStrategy interface defines interchangeable
weather evaluation algorithms.

HeatStrategy, ColdStrategy, WindStrategy, and StormStrategy
provide separate implementations.

This pattern makes individual alert rules easier to
maintain, test, and extend.

### 5. Chain of Responsibility

Location: AlertEngine.java

AlertHandler and StrategyHandler form a chain of weather
evaluation handlers.

Each handler evaluates its assigned condition and passes
the weather data to the next handler.

This allows multiple alerts to be generated without
placing every condition inside one large conditional block.

### 6. Template Method

Location: AlertEngine.java

The abstract AlertHandler class defines the final handle
method, which establishes the standard evaluation procedure.

Subclasses implement shouldAlert and createMessage to
provide the specific behavior.

This pattern maintains a consistent evaluation process
while allowing individual conditions to vary.

### 7. Observer

Location: AlertNotifier.java

AlertNotifier maintains a collection of AlertObserver
implementations and notifies them when alerts are generated.

ConsoleObserver displays alerts in the console.

This pattern separates alert generation from notification
and allows additional observers to be introduced later.

## Request and Message Flow

![Sequence Diagram](docs/diagrams/WeatherSequence.png)

1. The user submits an HTTP GET request.
2. WeatherController validates the coordinates.
3. WeatherFacade coordinates weather retrieval.
4. OpenMeteoAdapter requests current weather information.
5. WeatherEvent.Builder constructs a weather event.
6. WeatherPublisher serializes and publishes the event.
7. The Weather Service returns a JSON response.
8. RabbitMQ delivers the event to the Alert Service.
9. WeatherMessageParser parses and validates the message.
10. AlertEngine evaluates the weather conditions.
11. AlertNotifier notifies observers when alerts are generated.
12. ConsoleObserver displays the alerts.

Message processing occurs asynchronously and does not
require the Weather Service to wait for alert evaluation.

The HTTP response and message consumption can occur
independently after the event is published.

## Weather Alert Conditions

| Condition | Threshold |
|---|---|
| Extreme heat | Temperature >= 35 degrees Celsius |
| Freezing temperature | Temperature <= 0 degrees Celsius |
| High wind | Wind speed >= 50 km/h |
| Thunderstorm | Weather code 95, 96, or 99 |

These thresholds are simplified educational demonstration
criteria and are not official emergency weather warnings.

## Setup Instructions

### Requirements

- Java 21
- IntelliJ IDEA or another Java IDE
- Maven
- Docker Desktop
- Internet connection

### Step 1: Clone the Repository

```bash
git clone https://github.com/jdcastro8/FinalProjectDistributed.git
cd FinalProjectDistributed
```

### Step 2: Open the Project

Open FinalProjectDistributed in IntelliJ IDEA.

Load the parent Maven project and allow all dependencies
to finish downloading.

### Step 3: Start RabbitMQ

Start Docker Desktop.

Run the following command from the project root:

```bash
docker compose up -d
```

Verify that RabbitMQ is running:

```bash
docker compose ps
```

RabbitMQ Management Dashboard:

http://localhost:15672

Username: weather

Password: weather123

These credentials are intended only for the local
demonstration environment.

### Step 4: Start Weather Service

Run WeatherApplication.java from the weather-service module.

The application starts on port 8080.

### Step 5: Start Alert Service

Run AlertApplication.java from the alert-service module.

Both Java applications should remain running independently.

### Step 6: Request Weather Information

Open the following URL in a browser:

http://localhost:8080/api/weather?latitude=34.10&longitude=-117.81

The browser displays the current weather information.

The Alert Service console displays the received event
and any generated weather alerts.

## REST API

Endpoint:

GET /api/weather

Parameters:

- latitude: Required numeric latitude.
- longitude: Required numeric longitude.

Example response:

```json
{
    "latitude": 34.10,
    "longitude": -117.81,
    "temperature": 25.0,
    "windSpeed": 15.0,
    "weatherCode": 0
}
```

The response above is illustrative. Actual values depend
on current weather conditions.

Invalid coordinates return HTTP 400.

## Simulated Alert Demonstration

Open the RabbitMQ Management Dashboard.

Navigate to Queues and Streams, select weather.events,
and expand Publish message.

Publish the following JSON payload:

```json
{
    "latitude": 34.10,
    "longitude": -117.81,
    "temperature": 42.0,
    "windSpeed": 75.0,
    "weatherCode": 95
}
```

Expected Alert Service output:

```text
ALERT: Extreme heat alert
ALERT: High wind alert
ALERT: Thunderstorm alert
```

This simulated event demonstrates multiple alerts without
depending on actual dangerous weather conditions.

## Testing

The final application contains:

- 24 unit tests.
- 7 automated service-level acceptance tests.
- 31 total automated tests.
- 6 documented manual integration test scenarios.

To run automated tests in IntelliJ, open the Maven panel
and execute clean followed by test from the parent
project lifecycle.

Alternatively, if Maven is installed and available
through the terminal:

```bash
mvn clean test
```

Additional testing information:

[Testing Documentation](TESTING.md)

## Refactoring

The initial implementation contained 11 Java source
files and 25 automated tests.

The refactored implementation contains 13 Java source
files and 31 automated tests.

The main improvements were:

- Extracting RabbitMQ publishing into WeatherPublisher.
- Extracting JSON parsing into WeatherMessageParser.
- Improving incoming weather message validation.
- Improving separation of concerns and testability.

All seven design patterns were preserved.

Git comparison tags:

- part2-before-refactoring
- part2-after-refactoring

Additional information:

[Refactoring Summary](REFACTORING.md)

## AI-Assisted Development

ChatGPT was used to assist with application planning,
architecture, implementation, testing, troubleshooting,
refactoring, and documentation.

[AI Development Prompts](AI_PROMPTS.md)

## Project Structure

```text
FinalProjectDistributed/
    weather-service/
        src/main/java/
        src/main/resources/
        src/test/java/
        pom.xml
    alert-service/
        src/main/java/
        src/main/resources/
        src/test/java/
        pom.xml
    docs/
        diagrams/
    AI_PROMPTS.md
    TESTING.md
    REFACTORING.md
    README.md
    compose.yaml
    pom.xml
    .gitignore
```

## Design Decisions

Two services were selected to demonstrate distributed
communication without introducing unnecessary complexity.

REST was selected for communication with the user.
RabbitMQ was selected for asynchronous communication
between the services.

JSON was selected as the message format to maintain
independence between the two Java applications.

Nested classes were used for several design patterns
to reduce the number of separate source files.

The application intentionally excludes databases,
authentication, graphical interfaces, and historical
weather storage because they are unnecessary for the
core project requirements.

## Limitations

Weather monitoring occurs when the REST endpoint is
requested rather than through continuous polling.

The application uses simplified alert thresholds.

Malformed messages are logged and discarded.

The application is intended for local educational
demonstration rather than production weather monitoring.

## Conclusion

The Weather Monitoring and Alert System demonstrates
distributed application architecture, REST communication,
public API integration, asynchronous messaging, seven
design patterns, automated testing, and refactoring
within a compact Java application.