# Testing Documentation

## Testing Overview

The Weather Monitoring and Alert System uses JUnit 5,
Mockito, and Spring MockMvc to verify its functionality.

The initial implementation contains 19 unit tests and
6 automated service-level acceptance tests.

## Weather Service Unit Tests

WeatherEventTest (2 tests)

- Verifies weather event construction.
- Verifies independent objects created by the Builder.

OpenMeteoAdapterTest (3 tests)

- Verifies external JSON response adaptation.
- Verifies rejection of missing current weather data.
- Verifies rejection of missing weather fields.

WeatherFacadeTest (2 tests)

- Verifies weather retrieval and message publishing.
- Verifies that failed API requests do not publish messages.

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

## Automated Acceptance Tests

WeatherAcceptanceTest (3 tests)

- Successful REST request and event publishing.
- Rejection of invalid coordinates.
- Rejection of missing coordinates.

AlertAcceptanceTest (3 tests)

- Normal weather message processing.
- Dangerous weather message processing.
- Malformed message handling.

## Manual Distributed Integration Tests

Test 1: Public API Integration

Request current weather through the Weather Service REST API.
Verify that weather information is returned from Open-Meteo.

Test 2: RabbitMQ Publishing

Run the Weather Service without the Alert Service.
Submit a weather request and verify that a message appears
in the weather.events queue.

Test 3: Distributed Communication

Start both services and submit a weather request.
Verify that the Alert Service receives and processes
the weather message through RabbitMQ.

Test 4: Multiple Weather Alerts

Publish a simulated weather event containing a temperature
of 42 degrees Celsius, a wind speed of 75 kilometers per
hour, and a weather code of 95.

Verify that the Alert Service generates extreme heat,
high wind, and thunderstorm alerts.

Test 5: Invalid REST Request

Submit a request containing an invalid latitude.
Verify that the REST API returns HTTP 400.

## Running Automated Tests

Open the project in IntelliJ IDEA.

Use the Maven panel to run clean and test from the
parent project lifecycle.

The automated tests use controlled inputs and mocked
external dependencies where appropriate.

The manual integration tests verify communication
with the actual public API and RabbitMQ broker.

## Pre-Refactoring Test Baseline

Weather Service: 10 automated tests.

Alert Service: 15 automated tests.

Total: 25 automated tests.

The same functionality will be verified again after
refactoring to ensure that the changes do not introduce
regressions.