# FSAD Skill-4: Spring Dependency Injection (Constructor & Setter Injection)

## 📌 Objective

To demonstrate Dependency Injection (DI) in Spring using Constructor Injection and Setter Injection with both XML and Annotation-based configurations.

---

## 🛠️ Technologies Used

* Java
* Spring Core Framework
* Maven

---

## 📂 Project Description

This project manages student information using Spring IoC container.
Values are injected into the Student object using:

* Constructor Injection
* Setter Injection

---

## 📁 Components

* `Student.java` → POJO class with fields (id, name, course, year)
* `applicationContext.xml` → XML configuration
* `AppConfig.java` → Java-based configuration
* `MainApp.java` → XML execution
* `AnnotationApp.java` → Annotation execution

---

## ⚙️ Features

* Demonstrates IoC (Inversion of Control)
* Uses Constructor Injection
* Uses Setter Injection
* Supports XML and Annotation configurations

---

## ▶️ How to Run

1. Import project into STS/Eclipse
2. Run `MainApp.java` (XML)
3. Run `AnnotationApp.java` (Annotation)

---

## ✅ Sample Output

101 Dhanush Java 3

---

## 📌 Conclusion

Spring DI simplifies object creation and dependency management using IoC container.
