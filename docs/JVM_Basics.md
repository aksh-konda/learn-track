## JVM Basics

### What is JDK, JRE, JVM?

The JDK, or Java Development Kit, is the full toolkit used to build Java applications. It includes the compiler (`javac`), runtime tools, and standard libraries. The JRE, or Java Runtime Environment, is the part needed to run Java programs. Inside the JRE is the JVM, or Java Virtual Machine, which loads and executes Java bytecode on a specific operating system.

### What is Bytecode?

Bytecode is the intermediate instruction format generated when a `.java` file is compiled by `javac`. The compiled output is stored in `.class` files. This bytecode is not tied to one operating system or CPU architecture, which is why the JVM can execute the same compiled program on different platforms.

### Write Once, Run Anywhere

Java is known for the idea of "Write Once, Run Anywhere" because Java source code is compiled into platform-independent bytecode instead of directly into machine code for one system. As long as a compatible JVM is available, the same `.class` files can run on Windows, macOS, or Linux.

For example, a Java program can be compiled on one machine and then copied to another operating system without recompiling the source. The JVM on that target system handles the translation from bytecode into instructions the machine understands, which is what gives Java its portability.
