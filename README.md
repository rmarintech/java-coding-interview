# Java Coding Interview

![Java 21](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)

A collection of Java coding challenges focused on technical interview preparation and practical backend problem-solving.

The exercises simulate scenarios commonly encountered in backend applications: processing transaction logs, reconciling data across multiple sources, handling duplicate events, validating business rules and generating rankings.

The solutions are written in plain Java, with an emphasis on correctness, readability, appropriate data structures and algorithmic complexity rather than framework-specific features.

## Technologies

- Java 21
- Maven
- Java Collections Framework
- Java Time API
- Java Stream API and lambda expressions

## Coding challenges

| # | Challenge | Main concepts | Status |
|---|---|---|---|
| 01 | [Cross-Log Loan Analysis](src/main/java/challenges/loananalysis1/CrossLogLoanAnalysis.java) | Set intersection, grouping, distinct values | Completed |
| 02 | [Transaction Fraud Detection](src/main/java/challenges/frauddetection2/TransactionFraudDetection.java) | Deduplication, nested maps, aggregation | Completed |
| 03 | [User Session Analyzer](src/main/java/challenges/sessionanalyzer3/UserSessionAnalyzer.java) | Event ordering, session validation, date/time processing, ranking | Completed |
| 04 | [Order Payment Reconciliation](src/main/java/challenges/orderpaymentreconciliation4/OrderPaymentReconciliation.java) | Data reconciliation, payment aggregation, sorting | Completed |
| 05 | [Order Lifecycle Analyzer](src/main/java/challenges/orderlifecycleanalyzer5/OrderLifecycleAnalyzer.java) | Event-driven state transitions, order validation, customer ranking | Completed |

### 01. Cross-Log Loan Analysis

Identify users appearing in two independent loan logs who are associated with at least two distinct loan types across both logs.

- Find the intersection of users in both data sources.
- Group distinct loan types by user.
- Filter users according to the business rules.

### 02. Transaction Fraud Detection

Identify potentially suspicious users based on the number of unique transactions, the number of countries involved and the total transaction amount.

- Ignore duplicate transactions using their unique identifiers.
- Aggregate amounts by user and country.
- Identify users with at least three distinct transactions in at least two countries and a total amount greater than 1,000.

### 03. User Session Analyzer

Analyze unordered `LOGIN` and `LOGOUT` events to identify active users and rank them by total session duration.

- Remove duplicate events and sort events chronologically for each user.
- Validate login/logout sequences and ignore incomplete sessions.
- Identify users with at least two valid sessions and at least 60 minutes of accumulated session time.
- Sort by total session duration descending, then by user ID ascending.

### 04. Order Payment Reconciliation

Compare expected order amounts against the sum of their completed payments to identify financial inconsistencies.

- Deduplicate payments and aggregate completed payment amounts by order ID.
- Detect underpaid, overpaid and unpaid orders with mismatched totals.
- Exclude payments for unknown orders from the reconciliation result.
- Return inconsistent order IDs in ascending lexicographical order.

### 05. Order Lifecycle Analyzer

Analyze unordered order lifecycle events to identify customers with successfully shipped orders.

- Deduplicate events by event ID and process events in numerical sequence for each order.
- Validate state transitions: `CREATED → PAID → SHIPPED`, with cancellation permitted before shipment.
- Ignore invalid transitions and events following a terminal state (`SHIPPED` or `CANCELLED`).
- Retrieve the order amount exclusively from the `CREATED` event and count each shipped order only once.
- Identify customers with at least two valid shipped orders and a total shipped amount of at least 1,000.
- Rank customers by total shipped amount descending, then by user ID ascending.

Expected output for the sample input: `[user3, user1, user2, user7]`.

Time complexity: O(n log n); space complexity: O(n), where n is the number of events (assuming average-case hash map operations and bounded record sizes).

## Core Java concepts practiced

| Concept | Application |
|---|---|
| `HashMap` | Efficient lookup, grouping and aggregation |
| `HashSet` | Deduplication, membership checks and distinct values |
| `TreeMap` | Maintaining events in ascending numerical sequence |
| `ArrayList` and `List` | Collecting, processing and sorting records |
| `Map.computeIfAbsent()` | Initializing grouped collections |
| `Map.merge()` | Accumulating values by key |
| `Comparator` | Custom sorting and deterministic tie-breaking |
| `LocalDateTime` and `Duration` | Calculating session durations |
| `Math.addExact()` | Detecting arithmetic overflow during aggregation |
| Streams and lambdas | Filtering, sorting and collection processing |

## Project structure

```text
src/main/java/challenges/
├── loananalysis1/
│   └── CrossLogLoanAnalysis.java
├── frauddetection2/
│   └── TransactionFraudDetection.java
├── sessionanalyzer3/
│   └── UserSessionAnalyzer.java
├── orderpaymentreconciliation4/
│   └── OrderPaymentReconciliation.java
└── orderlifecycleanalyzer5/
    └── OrderLifecycleAnalyzer.java
```

Each completed challenge is self-contained and includes its problem statement, implementation and sample input in a `main()` method. No database or external service is required to run these challenges.

## Getting started

### Prerequisites

- JDK 21 or later
- Maven 3.x

### Clone and compile

```bash
git clone https://github.com/rmarintech/java-coding-interview.git
cd java-coding-interview
mvn clean compile
```

### Run a challenge

Run a challenge directly from your IDE or use its fully qualified class name from the terminal after compiling:

```bash
java -cp target/classes challenges.loananalysis1.CrossLogLoanAnalysis
java -cp target/classes challenges.frauddetection2.TransactionFraudDetection
java -cp target/classes challenges.sessionanalyzer3.UserSessionAnalyzer
java -cp target/classes challenges.orderpaymentreconciliation4.OrderPaymentReconciliation
java -cp target/classes challenges.orderlifecycleanalyzer5.OrderLifecycleAnalyzer
```

## Learning objectives

- Translate business requirements into clear and efficient algorithms.
- Select appropriate data structures based on the problem constraints.
- Handle duplicate records, unordered events and edge cases.
- Analyze time and space complexity.
- Improve code readability and problem-solving speed under interview conditions.
- Refactor existing solutions incrementally without losing correctness.

## Author

**Rubén Marín** — [GitHub](https://github.com/rmarintech)
