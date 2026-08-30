# Java Console Calculator

Простой консольный калькулятор на Java, поддерживающий базовые арифметические операции.

## Возможности

- Сложение (`+`)
- Вычитание (`-`)
- Умножение (`*`)
- Деление (`/`)
- Обработка деления на ноль
- Проверка корректности ввода
- Бесконечный цикл вычислений
- Выход по команде `exit`

## Технологии

- Java 17+
- Maven (опционально)

## Установка и запуск

### Клонирование репозитория
\`\`\`bash
git clone https://github.com/EvgenyKuznetsov-tech/calculator-app
cd calculator-java
\`\`\`

### Компиляция и запуск
\`\`\`bash
javac src/main/java/ru/kuznetsov/project/*.java
java -cp src/main/java ru.kuznetsov.project.CalculatorApp
\`\`\`

### Запуск с Maven
\`\`\`bash
mvn clean compile
mvn exec:java -Dexec.mainClass="ru.kuznetsov.project.CalculatorApp"
\`\`\`

## Использование

\`\`\`
Добро пожаловать в Калькулятор!
Введите математическое выражение (например: 10 + 5) или 'exit' для выхода.

>> 10 + 5
15.0

>> 10 / 0
Ошибка. Делить на ноль нельзя

>> exit
Выход из программы. Спасибо, что воспользовались калькулятором!
\`\`\`

## Структура проекта

\`\`\`
src/
└── main/java/ru/kuznetsov/project/
├── CalculatorApp.java        # Точка входа (main)
├── Calculator.java           # Логика вычислений
├── InputParser.java          # Парсинг строки
├── Validator.java            # Проверки ввода
└── ParsedExpression.java     # Модель данных
\`\`\`


## Автор

**Евгений Кузнецов**
- GitHub: [@EvgenyKuznetsov-tech](https://github.com/EvgenyKuznetsov-tech)

## Благодарности

Спасибо Фалалееву Вячеславу за то, что помогал в освоении Java и написании этого проекта.