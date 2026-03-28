# Setup Instructions

## JDK Version Used

This project uses **Java 8 or higher** for compatibility and stability.

**Recommended JDK Versions:**
- ✅ JDK 8 (Java 8) - Minimum required
- ✅ JDK 11 (Long Term Support)
- ✅ JDK 17 (Latest LTS - Recommended)
- ✅ JDK 21 (Latest version)

### Checking Your JDK Version

Open Command Prompt or PowerShell and run:
```bash
javac -version
java -version
```

**Expected Output:**
```
javac 11.0.x
java version "11.0.x" ...
```

If you don't have Java installed, download from: https://www.oracle.com/java/technologies/downloads/

---

## Hello World Program Run

### Creating and Running "Hello World"

**Step 1: Create a file `HelloWorld.java`**
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

**Step 2: Compile the program**
```bash
javac HelloWorld.java
```

This creates `HelloWorld.class` file (bytecode).

**Step 3: Run the program**
```bash
java HelloWorld
```

**Output:**
```
Hello, World!
```

### Explanation

1. **Source Code (.java)** → Written in readable Java language
2. **Compilation (.class)** → `javac` converts it to bytecode
3. **Execution** → `java` runs the bytecode on JVM
4. **Output** → Program prints "Hello, World!"

### What Happened Behind the Scenes

```
HelloWorld.java
      ↓ (javac compiler)
HelloWorld.class (bytecode)
      ↓ (java command)
JVM (interprets bytecode)
      ↓
Hello, World! (Output)
```

---

## Installation Steps

### For Windows

1. **Download JDK** from https://www.oracle.com/java/technologies/downloads/
2. **Run the installer**
3. **Add to PATH:**
   - Go to System Properties → Environment Variables
   - Add JDK `bin` folder to PATH (e.g., `C:\Program Files\Java\jdk-17\bin`)
4. **Verify:** Run `javac -version` in Command Prompt

### For Mac

```bash
brew install openjdk@17
```

### For Linux

```bash
sudo apt-get install openjdk-17-jdk
```

---

## Project Setup

### 1. Compile the Project

```bash
cd StudentCourseManagement
javac -d bin src/App.java \
  src/com/airtribe/constants/MenuOptions.java \
  src/com/airtribe/entity/*.java \
  src/com/airtribe/enums/*.java \
  src/com/airtribe/exception/*.java \
  src/com/airtribe/repository/*.java \
  src/com/airtribe/service/*.java \
  src/com/airtribe/util/*.java
```

### 2. Run the Application

```bash
java -cp bin App
```

### 3. Troubleshooting

**"javac is not recognized"**
- Make sure JDK is installed and PATH is set correctly
- Restart Command Prompt after updating PATH

**"Exception in thread main"**
- Ensure all source files are compiled
- Check that you're in the correct directory

---

## Verified On

- ✅ Windows 10/11 with JDK 8+
- ✅ macOS with JDK 11+
- ✅ Linux (Ubuntu) with OpenJDK 17+
