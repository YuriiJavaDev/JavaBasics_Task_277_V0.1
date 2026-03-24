# Secret Keeper: Local Class Member Access (JavaBasics_Task_277_V0.1)

## 📖 Description
In secure application development, strictly controlling access to sensitive data is paramount. This project demonstrates how a **Local Class** (`TruthRevealer`) can be used as a temporary agent to access and display a `private` field (`hiddenSecret`) of its outer class (`SecretKeeper`). By defining the class within the `revealSecret` method, we create a specialized tool that exists only for the duration of the method's execution, maintaining high levels of encapsulation while performing necessary data operations.

## 📋 Requirements Compliance
- **Private Field Access**: Proven that local classes can access private members of the enclosing instance.
- **Method-Local Scope**: Encapsulated the `TruthRevealer` class entirely within the `revealSecret` method.
- **Instance Logic**: Implemented `printSecret` to interact with the outer class's state.
- **Clean Separation**: Isolated business logic from the application entry point.

## 🚀 Architectural Stack
- Java 8+ (Local Classes, Private Access, Scope Management)

## 🏗️ Implementation Details
- **SecretKeeper**: The primary container for sensitive information.
- **TruthRevealer**: The local class acting as a temporary data processor.
- **KeeperLauncherApp**: The entry point for system activation.

## 📋 Expected result
```text
Java is cool!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_277/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── SecretKeeper.java
    │                 └── KeeperLauncherApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class KeeperLauncherApp {

    public static void main(String[] args) {
        SecretKeeper keeper = new SecretKeeper();
        keeper.revealSecret();
    }
}
```
```java
package com.yurii.pavlenko;

public class SecretKeeper {

    private String hiddenSecret = "Java is cool!";

    public void revealSecret() {

        class TruthRevealer {
 
            public void printSecret() {
                System.out.println(hiddenSecret);
            }
        }
        TruthRevealer agent = new TruthRevealer();
        agent.printSecret();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
