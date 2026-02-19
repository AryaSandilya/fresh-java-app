# Fresh Java App

A simple, clean Java project with proper Maven structure.

## Project Structure

```
fresh-java-app/
├── src/
│   ├── main/java/com/example/
│   │   ├── Application.java
│   │   ├── Calculator.java
│   │   └── Greeting.java
│   └── test/java/
├── pom.xml
└── README.md
```

## Build & Run

### Compile
```bash
mvn clean compile
```

### Run
```bash
mvn exec:java -Dexec.mainClass="com.example.Application"
```

### Package
```bash
mvn clean package
java -jar target/fresh-java-app-1.0.0.jar
```

## Features

- ✅ Proper Maven directory structure
- ✅ Clean, error-free code
- ✅ Multiple classes working together
- ✅ Ready to compile and run
