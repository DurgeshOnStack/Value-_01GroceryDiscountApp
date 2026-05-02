# 🛒 Grocery Store Spring Core Application

A simple and clean **Spring Core (Annotation-based)** project that demonstrates Dependency Injection, Component Scanning, and basic business logic using a Grocery Store example.

---

## 📌 Project Overview

This project uses the **:contentReference[oaicite:0]{index=0}** to build a lightweight application where a grocery store's details are managed and discounts are calculated dynamically.

It highlights how Spring's IOC container handles object creation and dependency injection using annotations instead of XML configuration.

---

## 🚀 Features

- Annotation-based configuration (`@Configuration`, `@ComponentScan`)
- Bean management using `@Component`
- Dependency Injection using `@Value`
- Simple business logic implementation
- Clean and modular package structure

---

## 🏗️ Project Structure

com.nit

│
├── config

│ └── AppConfig.java

│
├── main

│ └── TestApp.java

│
└── sbeans

└── GroceryStore.java


---

## ⚙️ Technologies Used

- **:contentReference[oaicite:1]{index=1}**
- **:contentReference[oaicite:2]{index=2} (Core / IOC Container)**

---

## 📄 Code Explanation

### 🔹 Configuration Class

The configuration class enables component scanning so Spring can automatically detect and register beans.

```java
@Configuration
@ComponentScan(basePackages="com.nit.sbeans")
public class AppConfig {
}

🔹 Main Application

The main class loads the Spring container and retrieves the GroceryStore bean to execute business methods.

AnnotationConfigApplicationContext ctx =
    new AnnotationConfigApplicationContext(AppConfig.class);

GroceryStore groceryStore = ctx.getBean(GroceryStore.class);

groceryStore.showStoreDetails();
groceryStore.calculateDiscount(1500);

🔹 GroceryStore Bean

This class represents the business logic and uses Spring annotations for dependency injection.

@Component
public class GroceryStore {

    @Value("010")
    private int storeId;

    @Value("Balaji Shop")
    private String storeName;

    @Value("Delhi")
    private String location;

    @Value("12")
    private int discountPercentage;

    @Value("true")
    private boolean homeDeliveryAvailable;

}

🎯 Learning Outcomes
Understanding Spring IOC Container
Annotation-based configuration
Dependency Injection using @Value
Basic application structuring in Spring

📌 Future Enhancements
External configuration using .properties file
Upgrade to Spring Boot
Add REST APIs

🤝 Contributing

Contributions are welcome. Feel free to fork the repo and submit pull requests.

📜 License

This project is open-source and available under the MIT License.
Database integration (JDBC / JPA)
