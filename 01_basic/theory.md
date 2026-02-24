# Java Basics - Theory Notes

## JVM, JRE, JDK, and JIT

### JVM (Java Virtual Machine)
It is the runtime environment in which Java bytecode is executed. JVM is platform-dependent and provides a layer of abstraction between Java code and the underlying hardware.

### JRE (Java Runtime Environment)
It includes the JVM and the standard libraries needed to run Java applications. It provides the environment to execute Java programs but does not include tools for development.

### JDK (Java Development Kit)
It is the full development kit for Java, including the JRE, development tools (e.g., compilers, debuggers), and libraries. It is used to develop, compile, and debug Java applications.

### JIT (Just-In-Time Compiler)
It is a component of the JVM that improves performance by converting bytecode into native machine code at runtime, enabling faster execution of Java programs.

---

## Types of Variables

### Local Variable
The variable that are defined within the methods of a body is called local variable.
- **Scope**: Inside the method body only
- No other function is aware of that variable
- **Note**: Can't add `static` keyword to a local variable

### Instance Variable
Variables declared inside a class but outside any method. Each instance of the class has its own copy.

```java
class Abc {
    int a;
    float b; // these are instance variables
}
```

### Static Variable
Variable that has common memory access to all the objects/instances of the class.

```java
class Abc {
    static int a; // this is static variable
    float b;      // this is instance variable
}
```

**Note**: Memory allocation for the static variable is done once when the class is loaded in memory.

---

## Source File Naming Rules

The name of a source file should exactly match the public class name with the extension of `.java`. The name of the file can be a different name if it does not have any public class.

**Examples:**
- `GFG.java` ✅ valid syntax (if public class is GFG)
- `gfg.java` ❌ invalid syntax (case mismatch)

---

## How to Execute a Java Program

**Step 1:** Create a `.java` file (can be of any name)

**Step 2:** Write a class (can be of any name if there is no public class)

**Step 3:** The `.java` file needs to be converted to bytecode so that JVM can execute it

**Step 4:** Compile the file (`.java` file) → it will generate `.class` files (which contains bytecode)
- These `.class` files are platform independent
- You can share these files on another system which has JVM and execute them

**Step 5:** Execute the class which has `main()` method like this: `java Abc`
- This tells the JVM to search for the `Abc` class and execute it
- In the `Abc` class, it will search for the `main` method as this is the entry point of the program
- If not found, it will give an error

---

## Naming Conventions

### Method Names
All method names should start with a lowercase letter (uppercase is also allowed but lowercase is recommended).
- If several words are used to form the name, then each first letter of the inner word should be in Uppercase
- Underscores are allowed but not recommended
- Digits and currency symbols are also allowed

**Examples:**
```java
public void employeeRecords() // ✅ valid syntax (recommended)
public void EmployeeRecords() // ✅ valid syntax, but discouraged
```

### Identifiers

**Legal identifiers:**
- `MinNumber`, `total`, `ak74`, `hello_world`, `$amount`, `_under_value`

**Illegal identifiers:**
- `74ak` (starts with digit)
- `-amount` (contains hyphen)

---

## Steps to Implement Java Program

Implementation of a Java application program involves the following steps:

1. **Creating the program** - Write the Java code
2. **Compiling the program** - Compiler converts the code into bytecode
3. **Running the program** - Interpreter runs the bytecode and gives output

---

## Character Type in Java

### Why char uses 2 bytes in Java and what is \u0000?
- `char` uses 2 bytes in Java because it uses the **Unicode system** rather than the ASCII system
- `\u0000` is the lowest range of the Unicode system

---

## Executing Java Files

### Common Way to Execute Java File

```bash
javac Main.java
java Main
```

### Or both commands in one:
```bash
java Main.java
```

---

## Frequently Asked Questions

### Q: What is `System` in `System.out.println()`?
**Answer:** `System` is a final class in `java.lang` package that provides access to system-level functionality like input, output, error streams, environment variables, etc.

### Q: Is `java.lang` imported by default?
**Answer:** Yes, correct. The `java.lang` package is automatically imported by Java for every source file. You don't need to explicitly import it to use classes like `System`, `String`, etc.
EOF