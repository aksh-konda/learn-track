## Setup Instructions

This project was developed and verified with `JDK 17`.

### Directory Structure

- `src/com/airtribe/learntrack`: Java source code
- `docs`: supporting documentation
- `bin`: compiled class files after running `javac`

### Compile

```bash
javac -d bin $(find src -name "*.java")
```

### Run

```bash
java -cp bin com.airtribe.learntrack.Main
```

### Hello World Proof

Java setup was first verified with a basic Hello World program. The source file contained:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

It was compiled with `javac HelloWorld.java` and run with `java HelloWorld`, which printed `Hello, World!` in the terminal. After that, the same JDK setup was used to compile and run the LearnTrack project.

### IDE Notes

If you use IntelliJ IDEA, import the project folder directly and set the Project SDK to JDK 17. Mark `src` as the source root if the IDE does not detect it automatically.
