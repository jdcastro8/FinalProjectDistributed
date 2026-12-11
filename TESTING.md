# Testing Documentation

## Testing Overview

The Weather Monitoring and Alert System uses JUnit 5,
Mockito, and Spring MockMvc to verify its functionality.

The final implementation contains 24 unit tests and
7 automated service-level acceptance tests.

## Weather Service Unit Tests

WeatherEventTest (2 tests)

- Weather event construction.
- Independent objects created by the Builder.

OpenMeteoAdapterTest (3 tests)

- External JSON response adaptation.
- Rejection of missing current weather data.
- Rejection of missing weather fields.

WeatherFacadeTest (2 tests)

- Weather retrieval and publishing coordination.
- Failed API requests do not publish messages.

WeatherPublisherTest (2 tests)

- JSON serialization and RabbitMQ publishing.
- Serialization failure handling.

## Alert Service Unit Tests

AlertEngineTest (8 tests)

- Normal weather conditions.
- Extreme heat.
- Freezing temperatures.
- High winds.
- Thunderstorms.
- Multiple simultaneous alerts.
- Heat threshold boundaries.
- Wind threshold boundaries.

AlertNotifierTest (4 tests)

- Observer notification.
- Multiple observers.
- Observer removal.
- Duplicate observer registration.

WeatherMessageParserTest (3 tests)

- Valid weather message parsing.
- Rejection of missing weather fields.
- Rejection of invalid weather values.

## Automated Acceptance Tests

WeatherAcceptanceTest (3 tests)

- Successful REST request and event publishing.
- Rejection of invalid coordinates.
- Rejection of missing coordinates.

AlertAcceptanceTest (4 tests)

- Normal weather message processing.
- Dangerous weather message processing.
- Malformed message handling.
- Incomplete message rejection.

## Manual Distributed Integration Tests

Test 1: Public API Integration

Request current weather through the Weather Service
REST API and verify the returned Open-Meteo data.

Test 2: RabbitMQ Publishing

Run the Weather Service without the Alert Service.
Submit a weather request and verify that a message
appears in the weather.events queue.

Test 3: Distributed Communication

Start both services and submit a weather request.
Verify that the Alert Service receives the weather
message through RabbitMQ.

Test 4: Multiple Weather Alerts

Publish a simulated weather event containing a
temperature of 42 degrees Celsius, a wind speed of
75 kilometers per hour, and a weather code of 95.

Verify that three alerts are generated.

Test 5: Invalid REST Request

Submit a request containing an invalid latitude.
Verify that the REST API returns HTTP 400.

Test 6: Incomplete Weather Message

Publish a JSON message containing only latitude
and longitude.

Verify that the message is rejected and no alerts
are generated.

## Running Automated Tests

Open the project in IntelliJ IDEA.

Use the Maven panel to run clean and test from the
parent project lifecycle.

The automated tests use controlled inputs and mocked
external dependencies where appropriate.

Manual integration tests verify communication with
the actual Open-Meteo API and RabbitMQ broker.

## Before Refactoring

Weather Service: 10 automated tests.

Alert Service: 15 automated tests.

Total: 25 automated tests.

## After Refactoring

Weather Service: 12 automated tests.

Alert Service: 19 automated tests.

Total: 31 automated tests.

Unit tests: 24.

Automated acceptance tests: 7.

The final tests cover the original functionality
and the additional validation and publishing
responsibilities introduced during refactoring.