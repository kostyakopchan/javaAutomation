# 🛒 SauceDemo UI Automation Framework

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.java.com/)
[![Selenium](https://img.shields.io/badge/Selenium-4.28.0-blue.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-yellow.svg)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.27.0-000000.svg)](https://allurereport.org/)
[![GitHub Actions](https://github.com/kostyakopchan/javaAutomation/actions/workflows/test.yml/badge.svg)](https://github.com/kostyakopchan/javaAutomation/actions)

Автоматизированный UI-фреймворк для тестирования интернет-магазина [SauceDemo](https://www.saucedemo.com/). Проект демонстрирует применение лучших практик автоматизации: Page Object Model, Data-Driven подход и интеграцию с детальной отчетностью.

## 🛠 Стек технологий
- **Язык**: Java 21
- **Сборка**: Maven
- **UI Автоматизация**: Selenium WebDriver 4.x + WebDriverManager
- **Тестовый фреймворк**: TestNG
- **Отчетность**: Allure Report
- **Тестовые данные**: OpenCSV (Data-Driven testing)
- **CI/CD**: GitHub Actions

## 📂 Структура проекта
src/test/java/com/kostyakopchan/qa/
├── base/          # Базовый класс для инициализации и закрытия драйвера (BaseTest)
├── pages/         # Page Object Model классы (LoginPage, InventoryPage, CartPage)
├── tests/         # Тестовые классы (LoginTest, InventoryTest, CartTest)
└── utils/         # Утилиты (CsvReader для чтения тестовых данных)

## ⚙️ Как запустить тесты локально
1. Убедитесь, что у вас установлены **Java 21** и **Maven**.
2. Склонируйте репозиторий:
   git clone https://github.com/kostyakopchan/javaAutomation.git
   cd javaAutomation
3. Запустите тесты через терминал:
   mvn clean test
4. Для генерации и просмотра красивого **Allure отчета** в браузере:
   mvn allure:serve

## 📊 Отчетность
Фреймворк интегрирован с **Allure Report**. Каждый шаг взаимодействия со страницей аннотирован @Step, что позволяет видеть детальную историю выполнения теста, включая сообщения об ошибках и параметры тестовых данных.

## 🚀 CI/CD
Проект настроен на автоматический запуск тестов при каждом push и pull request через **GitHub Actions**. Артефакты с результатами Allure (allure-results) автоматически сохраняются для последующего анализа.

## 👤 Автор
**Костя Копчан**
- GitHub: [@kostyakopchan](https://github.com/kostyakopchan)
- LinkedIn: [Konstantin Kopchan](https://www.linkedin.com/in/konstantin-kopchan/)
- Telegram: @k_kopchan