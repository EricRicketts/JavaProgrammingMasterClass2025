# AI Training Java Lessons

I assume you will critique my solutions when asked?

figma-desktop-mcp failed

Yes. When asked, I can critique your solutions for correctness, clarity, design, and possible improvements, while explaining the trade-offs.


I have not looked in detail at the tests for classes, in the JavaProgrammingMasterClass some of the more advanced instruction was on Input/Output and File Operations, Concurrency and Multithreading, Database Connectivity and Usage and Network Programming, I am assuming that is too much to cover in one month?

figma-desktop-mcp failed

Yes—covering all four topics **in depth**, alongside learning to test classes, would be ambitious in one month. An introduction is realistic, depending on your available hours and prior experience.

A practical order might be:

1. **Week 1:** Learn JUnit basics using `OrderBookTest`: setup, assertions, and testing edge cases.
2. **Week 2:** Practice file I/O with a small example.
3. **Week 3:** Explore database basics and JDBC.
4. **Week 4:** Survey concurrency and networking; choose one for a small exercise.

It’s fine to spend longer on testing and leave some advanced topics for later. How many hours per week do you expect to study?


this looks good 10 - 20 hours a week

figma-desktop-mcp failed

At **10–20 hours per week**, that plan is realistic for building a foundation over the month. At the lower end, focus on testing and file I/O; at the higher end, you’ll have more room for JDBC and introductory concurrency or networking.

Aim for hands-on practice rather than mastering every topic. When you’re ready, we can work through `OrderBookTest` together and critique your own tests.


do I build and run first before adding my own tests to already existing test files?

figma-desktop-mcp failed

Yes. Start by running the existing tests to establish a **baseline**. From the project root, run:

```
mvn test
```

This builds what the tests need and runs them. If any fail, investigate before adding your own, so you know which failures are new.

Then add one test to an existing test class and run the tests again. You don’t need to run the application first, though doing so can help you understand its behavior.


so how do I run the application from the command line?

Worked for 4s

From a terminal, run:

```
cd /Users/ericvernonricketts/Documents/LearningJava/JavaProgrammingMasterClass2025/OrderManagement
mvn package
java -cp target/classes org.example.order.OrderApplication examples/orders.tsv
```

`mvn package` builds the application and runs its tests. The `java` command runs it using the sample orders file. You should see two orders and total revenue of `41.25`.

You’ll need **JDK 25 or later** and Maven installed.


ok so what I can do is modify orders.tsv and see the results?

figma-desktop-mcp failed

Yes! Try changing the first quantity from `2` to `3`, save `examples/orders.tsv`, then run:

```
java -cp target/classes org.example.order.OrderApplication examples/orders.tsv
```

The total revenue should increase from `41.25` to `53.75`. You don’t need to rebuild when you only change the data file.

Keep the fields separated by **tabs**, and use a positive integer for the quantity.


yes the total revenue increased from 41.25 to 53.75

figma-desktop-mcp failed

Great! The extra book adds `12.50`, so `53.75` is exactly right.

As a next exercise, try changing another quantity, predict the total first, and then run the application to check your answer.


I am going to start studying the classes and running the tests, I will save this conversation.

figma-desktop-mcp failed

Sounds like a good plan! Run `mvn test` to establish a baseline, then explore the classes and tests at your own pace. When you’re ready, I can explain anything or critique tests you write.


how do I save this chat?

Worked for 7s

For a separate copy, the simplest option is to **select and copy the conversation**, then paste it into a document or notes app and save it.

Junie CLI also saves session history automatically and lets you reopen it with `/history`. I can’t confirm the exact history controls in your IDE chat; they may differ.


is there a quick way to select the entire conversation rather than manually doing so?

Worked for 10s

Try clicking in the conversation (not the message input), then pressing **⌘A** and **⌘C**. If it selects the whole conversation, paste it into a document and save it.

I can’t confirm whether your IDE’s chat supports selecting the entire conversation this way; it may select only part of it.