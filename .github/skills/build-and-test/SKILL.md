---
name: build-and-test
description: Конфігурація збірки та юніт-тесту (Maven, JUnit), тест BasicAddition.
---

# Призначення
Другий змістовий крок оркестратора.

# Параметри
Каркас проєкту від `project-scaffold`.

# Створювані файли
- `pom.xml`: groupId `ua.lpnu.ki408`, artifactId `hello`, `maven.compiler.release = 17`, кодування UTF-8;
  залежність `org.junit.jupiter:junit-jupiter:5.10.2` (scope test); плагіни `maven-surefire-plugin` 3.2.5
  і `maven-jar-plugin` 3.3.0 з `<mainClass>ua.lpnu.ki408.hello.App</mainClass>`; `<finalName>hello</finalName>` –
  виконуваний `target/hello.jar`.
- `Calculator.add(int a, int b)`; у `CalculatorTest` метод `@Test void BasicAddition()` (`assertEquals(5, Calculator.add(2, 3))`)
  і тест від'ємних чисел.
- `ci.sh` (`set -euo pipefail`) і `ci.bat` (перевірка `%ERRORLEVEL%`): `mvn -B -ntp verify` → `java -jar target/hello.jar`.
- Скрипт перевірки `java scripts/Check.java`: нічого не змінює; FAIL, якщо бракує файлів проєкту/агента, рядків `target/`, `*.class` у `.gitignore`, однієї з трьох ОС у `ci.yml` або якщо `ci.yml` містить власні команди складання; друкує PASS/FAIL на кожен пункт; вивід примусово в UTF-8 (`System.setOut(new PrintStream(..., UTF_8))`), інакше в консолі Windows кирилиця виводиться як `?`.

# Контроль результату
1. `ci.sh` (Windows: `ci.bat`) завершується з кодом 0
2. є виконуваний файл: target/hello.jar (запуск: java -jar target/hello.jar)
3. тест `CalculatorTest.BasicAddition` – passed
4. `target/` ігнорується Git

# Приклад
Запуск скрипта збірки показує 1+ пройдених тестів і друкує Hello, World!.

# Сценарій помилки
Скрипт працює на Linux, але не на Windows (кінці рядків, права) – викликати через інтерпретатор, `.gitattributes`.
