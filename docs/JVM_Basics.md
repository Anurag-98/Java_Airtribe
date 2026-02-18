## What is JDK, JRE, JVM?

### JVM (Java Virtual Machine)

The JVM is the engine that actually runs Java programs.
It executes **bytecode** and manages memory, garbage collection, and threads.

Think of JVM as:

👉 The *runtime engine*.

---

### JRE (Java Runtime Environment)

JRE = JVM + core libraries.

It allows you to **run** Java programs, but not create them.

---

### JDK (Java Development Kit)

JDK = JRE + development tools (javac, debugger, etc).

It allows you to **write, compile, and run** Java programs.

Most developers install JDK.

---

## What is Bytecode?

When you compile Java:

```bash
javac HelloWorld.java
```

Java produces:

```
HelloWorld.class
```

This `.class` file contains **bytecode**.

Bytecode is an intermediate format that is understood by the JVM, not by your operating system directly.

Every JVM (Windows, Linux, Mac) understands the same bytecode.

---

## What does “Write Once, Run Anywhere” mean?

Java source code is compiled into bytecode, not machine-specific
instructions. This bytecode can run on any system that has a JVM.

So you:

* Write code once
* Compile once
* Run on any OS with JVM

This is why Java applications are portable across platforms.

In short: Java programs don’t depend on the operating system — they depend on the JVM.