# Maven Installation and Quickstart Guide

This guide walks you through:

* Installing Maven manually (without using system package managers)
* Creating a Maven project
* Compiling, packaging, and running your Java application

It’s designed for developers who want fine-grained control over their Maven setup and prefer understanding how things work under the hood.

---

## **1. Requirements**

Before starting, ensure you have:

* **Java 17+** installed and available in your `$PATH`
* A Unix-like environment (Linux, macOS, WSL)
* Basic familiarity with terminal commands

---

## **2. Installing Maven Manually**

Instead of relying on system packages, you’ll install Maven in your user directory.

### **Step 1 — Create an installation directory**

```bash
mkdir -p ~/opt
```

We use `~/opt` to keep local developer tools isolated from system packages.

---

### **Step 2 — Extract Maven into the opt directory**

Download the Maven binary archive, then extract it:

```bash
tar -xzvf apache-maven-4.0.0-rc-5-bin.tar.gz -C ~/opt
```

This creates:

```
~/opt/apache-maven-4.0.0-rc-5/
```

---

### **Step 3 — Create a clean symlink**

```bash
ln -s ~/opt/apache-maven-4.0.0-rc-5 ~/opt/maven
```

Using a symlink lets you upgrade Maven later without changing your PATH.

---

### **Step 4 — Set environment variables**

Add Maven to your shell environment:

```bash
export M2_HOME="$HOME/opt/maven"
export PATH="$M2_HOME/bin:$PATH"
```

These variables:

* Point Maven tools to their installation directory
* Ensure `mvn` is available globally

---

### **Step 5 — Reload your shell**

```bash
source ~/.zshrc
```

---

## **3. Creating a Maven Project**

Use the **quickstart archetype** to scaffold a minimal Java project.

### **Step 6 — Generate the project**

```bash
mvn archetype:generate \
  -DgroupId=com.psy \
  -DartifactId=my-app \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.4 \
  -DinteractiveMode=false
```

What these fields mean:

* **groupId** — reversed domain (your organization or namespace)
* **artifactId** — the project name
* **archetype** — a template defining the project structure
* **interactiveMode=false** — skip prompts, generate immediately

This creates:

```
my-app/
  ├── src/
  │   ├── main/java/com/psy/App.java
  │   └── test/java/com/psy/AppTest.java
  ├── pom.xml
```

---

## **4. Building and Running the Project**

### **Compile the source**

```bash
mvn compile
```

---

### **Clean previous builds**

```bash
mvn clean
```

---

### **Package the application**

```bash
mvn package
```

This creates a JAR under:

```
target/my-app-1.0-SNAPSHOT.jar
```

---

### **Run the application with Maven**

If you are using the exec plugin:

```bash
mvn -q exec:java -Dexec.mainClass=com.psy.App
```

`-q` reduces log noise and prints mostly the application output.

---

### **Run the packaged JAR manually**

```bash
java -cp target/*.jar com.psy.App
```

This directly executes your application using the compiled JAR and its dependencies.
