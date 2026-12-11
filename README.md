# 🧪 Java Test Automation Framework — UI & API

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.java.com/)
[![Selenium](https://img.shields.io/badge/Selenium-4.28.0-blue.svg)](https://www.selenium.dev/)
[![REST Assured](https://img.shields.io/badge/REST%20Assured-5.5.0-green.svg)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-yellow.svg)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.27.0-000000.svg)](https://allurereport.org/)
[![Build](https://img.shields.io/badge/Build-Maven-C71A36.svg)](https://maven.apache.org/)
[![Code style](https://img.shields.io/badge/Code%20style-Checkstyle-success.svg)](https://checkstyle.org/)
[![GitHub Actions](https://github.com/kostyakopchan/javaAutomation/actions/workflows/test.yml/badge.svg)](https://github.com/kostyakopchan/javaAutomation/actions)

Автоматизированный фреймворк для тестирования веб-приложений в едином проекте: **UI-тесты** интернет-магазина SauceDemo и **API-тесты** REST-сервиса Reqres.in. Проект демонстрирует применение лучших практик автоматизации: Page Object Model, POJO-модели, Data-Driven подход, переключение окружений, статический анализ кода и интеграцию с детальной отчетностью.

## 🛠 Стек технологий

- **Язык**: Java 21
- **Сборка**: Maven
- **UI Автоматизация**: Selenium WebDriver 4.x + WebDriverManager
- **API Автоматизация**: REST Assured 5.x — BDD-синтаксис запросов и валидация ответов
- **Тестовый фреймворк**: TestNG — suites, data providers, параллельный запуск
- **Отчетность**: Allure Report
- **Тестовые данные**: OpenCSV (Data-Driven testing)
- **Логирование**: SLF4J + Log4j2 — единый лог в консоль и файл
- **Качество кода**: Checkstyle (gate сборки) + JavaDoc
- **CI/CD**: GitHub Actions — matrix-пайплайн UI и API

## 📂 Структура проекта

```
src/test/java/com/kostyakopchan/qa/
├── api/                          # API-слой (Reqres.in)
│   ├── base/                     # BaseApiTest: настройка REST Assured, baseRequest()
│   ├── data/                     # UserDataProvider: тестовые данные из CSV
│   ├── models/                   # POJO-модели: User, Support (Jackson-маппинг)
│   ├── tests/                    # CRUD и негативные API-тесты
│   └── utils/                    # ConfigReader: конфигурация окружений
├── base/                         # Базовый класс для инициализации и закрытия драйвера (BaseTest)
├── pages/                        # Page Object Model классы (LoginPage, InventoryPage, CartPage)
├── tests/                        # Тестовые классы (LoginTest, InventoryTest, CartTest)
└── utils/                        # Утилиты (CsvReader для чтения тестовых данных)

src/test/resources/
├── config/                       # dev.properties / stage.properties / prod.properties
├── testdata/                     # loginData.csv, users.csv
├── log4j2.xml                    # Console + File аппендеры
├── testng.xml                    # Полный suite: UI + API параллельно
├── testng-ui.xml                 # Только UI-тесты
└── testng-api.xml                # Только API-тесты

.github/workflows/test.yml        # Matrix CI: job'ы tests (ui) и tests (api)
checkstyle.xml                    # Правила code style (severity=error)
pom.xml
```

## 🏗 Архитектурные решения

- **Разделение UI и API по пакетам и suite-файлам.** Слои не смешиваются: тесты запускаются вместе (`testng.xml`, `parallel="tests"`) или по отдельности (`testng-ui.xml`, `testng-api.xml`).
- **Page Object Model + BaseTest (UI).** Локаторы и действия инкапсулированы в page-классах; базовый класс управляет жизненным циклом драйвера и headless-режимом, поэтому тесты работают в CI без дисплея.
- **BaseApiTest + POJO (API).** Общая настройка REST Assured и преднастроенный `baseRequest()` (логирование + JSON content type) устраняют дублирование. Тела запросов и ответов маппятся в типобезопасные POJO (`User`, `Support`) вместо `Map`: опечатки в полях ловятся компилятором, а `@JsonProperty` решает расхождение `snake_case` / `camelCase`.
- **ConfigReader + environment switching.** URL, endpoint'ы и тестовые данные вынесены в properties-файлы по окружениям; выбор через `-Denv=dev|stage|prod`. В коде нет хардкода окружения.
- **Data-driven testing.** Наборы данных живут в CSV и подаются через TestNG `@DataProvider`: новый сценарий не требует изменения кода теста.
- **Негативные сценарии.** Отдельный класс проверяет поведение API на несуществующих ресурсах (404/204), а не только happy path.
- **Логирование и отчетность.** SLF4J + Log4j2 пишут структурированный лог в консоль и файл; Allure фиксирует шаги и параметры каждого теста.
- **Качество кода как gate сборки.** Checkstyle (severity=error, включая test sources) выполняется на фазе `validate`: нарушение стиля останавливает сборку до запуска тестов. Ядро фреймворка покрыто JavaDoc.

```mermaid
flowchart LR
    subgraph CI[GitHub Actions matrix]
        UIjob[tests ui]
        APIjob[tests api]
    end
    UIjob --> UITests[UI tests] --> BaseTest --> Chrome[Headless Chrome] --> SauceDemo[SauceDemo]
    APIjob --> APITests[API tests] --> BaseApiTest --> RA[REST Assured] --> Reqres[Reqres.in]
    Config[ConfigReader + env properties] --> BaseApiTest
    CSV[CSV testdata] --> DP[DataProvider] --> APITests
    UITests --> Allure[Allure results]
    APITests --> Allure
```

## ⚙️ Как запустить тесты локально

1. Убедитесь, что у вас установлены **Java 21** и **Maven**.
2. Склонируйте репозиторий:
   ```bash
   git clone https://github.com/kostyakopchan/javaAutomation.git
   cd javaAutomation
   ```
3. Запустите тесты через терминал:
   ```bash
   mvn clean test                                                   # весь suite (UI + API параллельно)
   mvn clean test -DsuiteXmlFile=src/test/resources/testng-ui.xml    # только UI
   mvn clean test -DsuiteXmlFile=src/test/resources/testng-api.xml   # только API
   mvn clean test -Denv=stage                                       # другое окружение
   ```
4. Проверки качества и документация:
   ```bash
   mvn checkstyle:check     # code style
   mvn javadoc:javadoc      # генерация JavaDoc
   ```
5. Для генерации и просмотра красивого **Allure отчета** в браузере:
   ```bash
   mvn allure:serve
   ```

> **Об окружениях:** `dev` указывает на реальный публичный API Reqres.in; `stage` и `prod` приведены как пример структуры конфигурации — в реальном проекте сюда подставляются URL ваших окружений.

## 📊 Отчетность

Фреймворк интегрирован с **Allure Report**. Каждый шаг взаимодействия со страницей аннотирован `@Step`, а API-тесты размечены `@Feature`, `@Story` и `@Description`, что позволяет видеть детальную историю выполнения теста, включая сообщения об ошибках и параметры тестовых данных.

![Allure report](docs/images/allure-report.png)

Дополнительно каждый прогон пишет структурированный лог в `logs/test.log` (время, поток, уровень, класс, сообщение) — удобно при разборе параллельных и CI-прогонов.

## 🚀 CI/CD

Проект настроен на автоматический запуск тестов через **GitHub Actions** при push в `main` и на pull request'ы в `main`:

- **Matrix strategy:** параллельные job'ы `tests (ui)` и `tests (api)`; `fail-fast: false`, чтобы падение одного слоя не скрывало результаты другого.
- **Выбор suite:** каждый job передаёт свой `testng-<suite>.xml` через Maven-свойство `-DsuiteXmlFile`.
- **Артефакты:** результаты Allure сохраняются per-job (`allure-results-ui`, `allure-results-api`) даже при падении тестов (`if: always()`) для последующего анализа.
- **Кэш Maven:** зависимости кэшируются между прогонами (`cache: maven`), что ускоряет сборку и снижает зависимость от доступности Maven Central.
- **Code style gate:** Checkstyle выполняется до тестов в каждом job'е.

## 👤 Автор

**Константин Копчан**

- GitHub: [@kostyakopchan](https://github.com/kostyakopchan)
- LinkedIn: [Konstantin Kopchan](https://www.linkedin.com/in/konstantin-kopchan/)
- Telegram: @k_kopchan