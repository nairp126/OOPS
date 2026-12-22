
![Java Version](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Active_Course-success?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT%20%2B%20NO%20CLAUDE-blue?style=for-the-badge)
![PRs Welcome](https://img.shields.io/badge/PRs-Welcome-ff69b4?style=for-the-badge)
![Code of Conduct](https://img.shields.io/badge/Contributor%20Covenant-2.1-4baaaa.svg?style=for-the-badge)

# ☕ Java & OOP Mastery: From Zero to Hero

```text
       _  _____      ___      
      | |/ _ \ \    / / |     
      | | |_| \ \  / /| |_    
  _   | |  _  |\ \/ / |  _|   
 | |__| | | | | \  /  | |__   
  \____/|_| |_|  \/   |____|  
  OBJECT ORIENTED PROGRAMMING
```

> **Stop memorizing syntax. Start thinking in Objects.**  
> This repository is not just a code dump. It is a structured, hands-on curriculum designed to take you from writing "Hello World" to architecting robust, scalable software using industry-standard Data Structures and Design Patterns.

---

## 🔧 Prerequisites

Before starting this curriculum, make sure you have:

- **Java 21 JDK** installed ([download here](https://adoptium.net/)). Virtual threads need 21 or newer, and the structured concurrency demo runs only on 21
- **A code editor** — VS Code (with the Java Extension Pack) or IntelliJ IDEA Community Edition
- **Basic computer literacy** — comfortable navigating files, running terminal commands, and installing software

No prior Java or programming experience required.

---

## 🏗️ What You Will Build

By completing this curriculum you will have built:

1. **ATM Simulator** — a console app modeling deposits, withdrawals, and balance checks using OOP
2. **Bank Account System** — multi-account management with inheritance, interfaces, and encapsulation
3. **RPG Character Engine** — polymorphic character classes with abilities, stats, and combat logic
4. **File-Based To-Do App** — a persistent task manager using File I/O and serialization
5. **Concurrent Download Manager** — a multi-threaded downloader using Executors and async tasks
6. **Data Processing Pipeline** — a functional-style pipeline using lambdas, streams, and collectors
7. **Design Pattern Showcase** — implementations of Singleton, Factory, Strategy, Observer, and Builder patterns

---

## 🎯 Learning Outcomes

After completing the full curriculum you will be able to:

1. Write clean, idiomatic Java following industry naming and style conventions
2. Design object-oriented systems using inheritance, interfaces, and the four OOP pillars
3. Select the correct data structure (List, Set, Map, Queue) for a given performance requirement
4. Handle errors gracefully using checked/unchecked exceptions and custom exception hierarchies
5. Write unit and integration tests with JUnit 5 and Mockito
6. Apply common design patterns (Singleton, Factory, Strategy, Observer, Builder) to real problems
7. Use functional programming features — lambdas, streams, and method references — to write concise data-processing code
8. Build and package a Java application with Maven and deploy it as a Docker container

---

## 🗺️ The Learning Path

```mermaid
graph TD
    A[Start Here] --> B(01 Basics)
    B --> C{02 OOP Fundamentals}
    C --> D[03 Advanced Concepts]
    C --> E[04 Data Structures]
    D & E --> F[05 Exception Handling]
    F --> G[06 Modern Java Features]
    G --> H[07 Testing & Quality]
    H --> I[08 Concurrency]
    I --> J[09 Design Patterns]
    J --> K[10 Build & Deploy]
    K --> M[11 Functional Programming]
    M --> N[12 Collections Framework]
    N --> L((Mastery Achieved))

    style A fill:#f9f,stroke:#333,stroke-width:2px
    style C fill:#bbf,stroke:#333,stroke-width:4px
    style L fill:#bfb,stroke:#333,stroke-width:4px
```

---

## 🎓 Syllabus

Designed to be consumed in order. Each folder contains a detailed **Lesson Plan (README)**, **Refactored Examples**, and a **Challenge**.

| Icon | Module | Key Concepts Covered | Difficulty | Est. Time |
| :---: | :--- | :--- | :---: | :---: |
| ☕ | **[01-Basics](./01-Basics)** | Syntax, Variables, Loops, Control Flow, `Scanner` | 🟢 Beginner | ~2 hrs |
| 🧩 | **[02-OOP-Fundamentals](./02-OOP-Fundamentals)** | Classes, Inheritance, Polymorphism, Encapsulation, Interfaces, SOLID, Enums | 🟡 Intermediate | ~3 hrs |
| 🚀 | **[03-Advanced-Concepts](./03-Advanced-Concepts)** | Packages, File I/O, Serialization, Swing GUI | 🟠 Advanced | ~3 hrs |
| 📚 | **[04-Data-Structures](./04-Data-Structures)** | Arrays, LinkedList, Stack, Queue, HashMap, Big O | 🟠 Advanced | ~4 hrs |
| 🛡️ | **[05-Exception-Handling](./05-Exception-Handling)** | Try-Catch-Finally, Custom Exceptions, Best Practices | 🔴 Expert | ~2 hrs |
| 🔮 | **[06-Modern-Java-Features](./06-Modern-Java-Features)** | Records, Switch Expressions, Text Blocks, Sealed Classes, Streams | 🟣 Expert | ~3 hrs |
| 🧪 | **[07-Testing-And-Quality](./07-Testing-And-Quality)** | JUnit 5, Mockito, SLF4J Mocking | 🔴 Professional | ~3 hrs |
| ⚡ | **[08-Concurrency-Performance](./08-Concurrency-Performance)** | Threads, Executors, Async, Virtual Threads (Java 21) | 🔴 Professional | ~4 hrs |
| 🏗️ | **[09-Design-Patterns](./09-Design-Patterns)** | Singleton, Factory, Strategy, Adapter, Observer, Builder | ⚫ Architect | ~4 hrs |
| 🚢 | **[10-Build-And-Deploy](./10-Build-And-Deploy)** | Maven, Docker, JAR Manifests | ⚫ Architect | ~3 hrs |
| λ | **[11-Functional-Programming](./11-Functional-Programming)** | Lambdas, Functional Interfaces, Method References, Stream API | ⚫ Architect | ~4 hrs |
| 🗂️ | **[12-Collections-Framework](./12-Collections-Framework)** | List/Set/Map/Queue implementations, Collections hierarchy, performance trade-offs | ⚫ Architect | ~4 hrs |

---

## ✨ Features

* **Real-World Scenarios**: No more "Foo Bar". We build **ATMs**, **Bank Systems**, **RPGs**, and **MP3 Players**.
* **Industry Standards**: All code is refactored to clean code standards (CamelCase, meaningful comments).
* **Interview Prep**: Each module includes common interview questions used by top tech companies.
* **Interactive Challenges**: tough "Homework" assignments in every folder to test your skills (with Acceptance Criteria).

---

## 🚀 How to Use

1. **Clone the Repo**:

    ```bash
    git clone https://github.com/nairp126/OOPS.git
    ```

2. **Navigate to a Module**:
    Start with `01-Basics`. Read the `README.md` inside that folder.
3. **Run the Examples**:
    Open the file in VS Code or IntelliJ. Run the `.java` file to see how it works.
4. **Complete the Challenge**:
    Open `Challenge.md` in the folder. Write your own solution to the prompt.

---

## 🤝 Contribution

Found a bug? Want to add a new Design Pattern?  
We welcome contributions! Please see our **[Contribution Guidelines](CONTRIBUTING.md)** for detailed instructions.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

---

## ⚖️ Code of Conduct

Please note that this project is released with a [Contributor Code of Conduct](CODE_OF_CONDUCT.md). By participating in this project you agree to abide by its terms.

*Made with ❤️ by your Fellow Learner.*

## License

[MIT + NO CLAUDE (MITNC-1.0)](LICENSE). It excludes Anthropic, PBC, so it is not an OSI-approved open source license.
