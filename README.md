# 🧪 DemoBlaze Automation Testing Framework

## 📌 Project Overview

This project is a **Selenium Automation Testing Framework** developed to automate the core functionalities of the DemoBlaze e-commerce website. The framework is built using **Java, Selenium WebDriver, Cucumber (BDD), and Maven**, following the **Page Object Model (POM)** design pattern to ensure maintainability, scalability, and reusable code.

The framework automates common user workflows such as **user registration, login, product selection, cart management, and order placement**.

**Application Under Test:**
https://www.demoblaze.com

---

# 🚀 Tech Stack

| Technology         | Purpose                     |
| ------------------ | --------------------------- |
| Java               | Programming language        |
| Selenium WebDriver | Browser automation          |
| Cucumber BDD       | Behavior Driven Development |
| Maven              | Dependency management       |
| Page Object Model  | Framework design pattern    |
| Apache POI         | Excel data handling         |
| JUnit/TestNG       | Test execution              |
| Gherkin            | Writing feature files       |

---

# 🧩 Framework Design

The framework follows **Page Object Model (POM)** architecture to separate:

* Test logic
* Page actions
* Test data
* Configuration

This approach improves **code reusability, readability, and maintenance**.

---

# 📁 Project Structure

```
DemoBlazeAutomation
│
├── src
│   │
│   ├── main
│   │   ├── java
│   │   └── resources
│   │
│   └── test
│       ├── java
│       │
│       │   ├── pages
│       │   │   ├── CartPage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── PlaceOrderPage.java
│       │   │   └── RegisterPage.java
│       │   │
│       │   ├── stepdefinitions
│       │   │   ├── Hooks.java
│       │   │   └── DemoBlazeSteps.java
│       │   │
│       │   ├── testrunners
│       │   │   └── TestRunner.java
│       │   │
│       │   └── utilities
│       │       ├── ConfigReader.java
│       │       ├── ExcelReader.java
│       │       └── ScreenshotUtil.java
│       │
│       └── resources
│           ├── Features
│           │   └── Operations.feature
│           │
│           └── TestData
│               ├── demoblaze.xlsx
│               └── config.properties
│
├── screenshots
├── target
├── pom.xml
└── README.md
```

---

# 🔁 Cucumber Hooks

The framework uses **Cucumber Hooks** to manage test setup and teardown.

### Before Hook

Executed before every scenario to:

* Launch the browser
* Initialize WebDriver
* Navigate to the application

### After Hook

Executed after every scenario to:

* Capture failure screenshots
* Close the browser

Example:

```java
@Before
public void setup() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.demoblaze.com");
}

@After
public void tearDown() {
    driver.quit();
}
```

---

# 📊 Data Driven Testing

Test data is maintained in an **Excel file**:

```
demoblaze.xlsx
```

The **ExcelReader utility** reads test data and supplies it to the test scenarios, enabling **data-driven testing**.

---

# 🧪 Automated Test Scenarios

The automation framework covers the following scenarios:

* User Registration
* User Login
* Product Selection
* Add Product to Cart
* Remove Product from Cart
* Place Order
* Product Category Navigation

---

# 📝 Sample BDD Feature

```
Feature: DemoBlaze Operations

Scenario: Login and place order
Given User launches the browser
When User logs into the application
Then User should place an order successfully
```

---

# ⚙️ How to Run the Project

### 1️⃣ Clone the Repository

```
git clone https://github.com/jathinvasukula/DemoBlazeAutomation.git
```

### 2️⃣ Open in IDE

Import the project into:

* IntelliJ IDEA
* Eclipse
* VS Code

### 3️⃣ Install Dependencies

Maven will automatically download required dependencies from **pom.xml**.

### 4️⃣ Execute Tests

Run the **TestRunner.java** file.

---

# 📸 Screenshots on Failure

If a test scenario fails, the framework automatically captures a screenshot and stores it in the **screenshots** folder.

---

# 📊 Test Reports

Test reports are generated in the:

```
target/
```

or

```
test-output/
```

directory after execution.

---

# ⭐ Key Features

✔ Selenium WebDriver automation
✔ Cucumber BDD framework
✔ Page Object Model architecture
✔ Excel data-driven testing
✔ Config file management
✔ Screenshot capture on failure
✔ Maven dependency management

---

# 👨‍💻 Author

**Jathin VJ**

Automation Testing Engineer
Selenium | Java | Cucumber | Maven | BDD

---

# 📚 Learning Purpose

This project was created to demonstrate:

* Automation framework design
* Selenium WebDriver implementation
* BDD testing with Cucumber
* Data-driven automation
* Real-world test automation practices
