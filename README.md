# AOP

Hands-on lab project completed during the **NTI Enterprise Java Developer** training program, exploring **Aspect-Oriented Programming (AOP)**, **Spring AOP**, **JDK Dynamic Proxies**, and **CGLIB** proxy mechanisms.

## Overview

This repository demonstrates how cross-cutting concerns—such as logging, performance timing, caching, and security—can be cleanly separated from core business logic, while also illustrating how Java proxy-based interception works under the hood.

## Project Structure (`src/main/java/study`)

* **`aop/`** — Programmatic and traditional Spring AOP advice/interceptor implementations applied to `InventoryService` (`InventoryServiceImpl`):
  * `LoggingBeforeAdvice` — Executes logging before target method invocation.
  * `LoggingAfterReturningAdvice` — Executes logging after successful method execution.
  * `LoggingThrowsAdvice` — Handles exception logging when target methods throw exceptions.
  * `TimingInterceptor` — Measures and logs method execution duration (`MethodInterceptor`).
* **`aopAnnotation/`** — Declarative, annotation-driven AOP examples applied across `AccService` (`AccServiceImpl1`, `AccServiceImpl2`) and `OrderService`:
  * **`annotations/@Cacheable`** — Custom annotation used to mark methods eligible for caching.
  * **`aspects/`** — Modular aspect classes (`CachingAspect`, `LoggingAspect`, `SecurityAspect`) encapsulating cross-cutting behaviors.
* **`d_jdk/`** — Core proxy pattern experiments demonstrating dynamic proxy creation and invocation handling (JDK Dynamic Proxy & CGLIB).
* **`AppConfig` & `Main`** — Spring Java configuration (`@Configuration`) and application entry point for running and testing the lab scenarios.

## Key Concepts Covered

* **AOP Fundamentals:** Separation of concerns, aspects, join points, pointcuts, advice types (`@Before`, `@AfterReturning`, `@AfterThrowing`, `@Around`), and weaving.
* **Proxy Design Pattern & Runtime Proxies:**
  * **JDK Dynamic Proxy:** Interface-based proxy generation using `java.lang.reflect.Proxy` and `InvocationHandler`.
  * **CGLIB Proxy:** Subclass-based proxy generation for classes without interfaces.
* **Custom Annotations with AOP:** Building custom annotations (`@Cacheable`) and binding them to aspect advice for clean, reusable business services.

## Getting Started

### Prerequisites
* **Java Development Kit (JDK):** JDK 17+ (or compatible version configured in your project)
* **Build Tool:** Maven or Gradle

### Running the Project
1. Clone the repository:
   ```bash
   git clone https://github.com/kareempogba0/AOP.git
   cd AOP
   ```
2. Open the project in your IDE (e.g., IntelliJ IDEA) or build via Maven:
   ```bash
   mvn clean compile
   ```
3. Run `study.Main` to execute the proxy and Spring AOP demonstrations.