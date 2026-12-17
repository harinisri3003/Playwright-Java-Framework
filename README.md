
<div align="center">

# Playwright Java Framework

**Web Test Automation | Java + Playwright**

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)
![Playwright](https://img.shields.io/badge/Playwright-1.65.1-2EAD33?logo=playwright&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-red)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven&logoColor=white)

<img src="https://skillicons.dev/icons?i=java,maven,idea,git,github" />

</div>

---

## Tech Stack

<div align="center">

| <img src="https://img.icons8.com/color/96/java-coffee-cup-logo.png" width="55"/> | <img src="https://img.icons8.com/color/96/test-tube.png" width="55"/> | <img src="https://img.icons8.com/color/96/code.png" width="55"/> | <img src="https://img.icons8.com/color/96/data-configuration.png" width="55"/> |
|:---:|:---:|:---:|:---:|
| **Java** | **TestNG** | **Playwright** | **JSON** |

</div>

## Framework Architecture

<div align="center">

<img src="assets/framework-architecture.svg" width="100%" alt="Framework Architecture"/>

</div>

## Framework Features

<div align="center">

| <img src="https://img.icons8.com/color/96/structure.png" width="48"/> | <img src="https://img.icons8.com/color/96/database.png" width="48"/> |
|:---:|:---:|
| **Page Object Model** | **Data-Driven Testing** |
| Reusable page classes | JSON + TestNG DataProvider |

| <img src="https://img.icons8.com/color/96/web.png" width="48"/> | <img src="https://img.icons8.com/color/96/settings.png" width="48"/> |
|:---:|:---:|
| **Browser Automation** | **Configuration Management** |
| Playwright Java | Environment & browser settings |

</div>

## Project Structure

```text
Playwright-Java-Framework/
├── src/test/java/
│   ├── tests/
│   ├── pages/
│   └── utils/
├── src/test/resources/
│   ├── config.properties
│   └── eventBookingData.json
├── assets/
│   └── framework-architecture.svg
├── pom.xml
└── README.md
```

## Execution

**Clone the repository**

```bash
git clone https://github.com/harinisri3003/Playwright-Java-Framework.git
cd Playwright-Java-Framework
```

**Run tests**

```bash
mvn test -Pframework -Dbrowser=chrome -Denv=dev
```

<div align="center">

![Browser](https://img.shields.io/badge/Browser-Chrome-yellow?logo=googlechrome)
![Environment](https://img.shields.io/badge/Environment-Dev-blue)

</div>

## Application Under Test

**EventHub** — Web application used for practicing end-to-end browser automation.

---

<div align="center">

**Developed by Harini Sri**

[GitHub Profile](https://github.com/harinisri3003)

</div>
