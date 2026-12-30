---
sessionId: session-261230-125704-91qc
---

# Syllabus

### Goal
Build practical, entry-level Java skills in four weeks at 10–20 hours per week. Prioritize generics and immutability, reinforce composition and polymorphism, and learn job-relevant tools; nested and anonymous classes are lower priority.

### Week 1: Core object-oriented design
- Review composition, polymorphism, interfaces and overriding through a small domain model.
- Learn mutability, immutability, defensive copying, and `equals`/`hashCode`.
- Practice: model an order with immutable value objects and interchangeable pricing strategies.
- Outcome: explain your design choices and demonstrate that clients cannot mutate immutable objects.

### Week 2: Collections, generics and exceptions
- Study generic classes and methods, type parameters, bounded types, and common wildcard usage.
- Practice `List`, `Set`, and `Map`, collection iteration, and choosing appropriate data structures.
- Learn exception handling, checked versus unchecked exceptions, and try-with-resources.
- Practice: extend the order model with typed collections, validation, and meaningful error handling.
- Outcome: explain a generic API and handle invalid input without hiding failures.

### Week 3: Practical Java and testing
- Practice streams and lambdas for filtering, mapping, grouping, and aggregation; distinguish streams from collections.
- Use Maven to build the project and JUnit to test behavior and edge cases.
- Review file I/O and basic debugging; use Git to track changes if unfamiliar.
- Practice: import and summarize order data, with tests for normal, empty, and invalid inputs.
- Outcome: run the build and tests and explain the resulting data transformations.

### Week 4: Job-oriented project
- Build a small inventory or order-management application using the preceding concepts.
- Learn basic SQL and connect a simple persistence layer using JDBC or, if time is limited, practice SQL separately and keep the app in memory.
- Document setup, usage, design choices, and tests in a README; practice explaining the project and core Java concepts aloud.
- Outcome: a runnable, tested portfolio project and a clear list of topics to improve next.

### Weekly rhythm
Aim for roughly 3–5 hours learning, 5–10 hours coding, and 2–5 hours testing, review, and explaining concepts. Adjust within the available 10–20 hours; spend less time reviewing topics already mastered. This is a foundation, not a guarantee of employment by February.

# Validation

### Progress checks
- At the end of each week, run the relevant Maven build and tests, demonstrate the exercise, and explain the main concepts without notes.
- Add tests for invalid input, empty collections, and mutation attempts where applicable.
- Review job postings after the four weeks to identify next priorities, such as Spring Boot, databases, and interview practice.

# Delivery Steps

### ✓ Step 1: Strengthen object-oriented design
An order model demonstrates composition, polymorphism, and immutability.
- Review interface-based design and overriding.
- Implement immutable value objects with defensive copies.
- Test mutation attempts and explain design choices.

### ✓ Step 2: Practice generics and collections
The order model uses typed collections and handles invalid input.
- Implement or use generic APIs with bounds and common wildcards.
- Apply lists, sets, and maps appropriately.
- Exercise exception handling and validation.

### ✓ Step 3: Apply streams and testing
The project can transform input data and verify results through automated tests.
- Use streams and lambdas for order summaries.
- Add JUnit coverage and run the Maven build.
- Practice file I/O, debugging, and Git as needed.

### ✓ Step 4: Complete a portfolio project
A documented, runnable inventory or order application demonstrates the skills learned.
- Integrate the prior weeks’ work into a coherent application.
- Practice basic SQL and add JDBC persistence if time permits.
- Document usage and practice explaining the project and Java fundamentals.